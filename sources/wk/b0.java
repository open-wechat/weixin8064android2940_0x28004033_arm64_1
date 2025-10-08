package wk;

import android.os.HandlerThread;
import android.os.Process;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.Arrays;
import java.util.concurrent.Future;

/* loaded from: classes13.dex */
public final class b0 implements de5.h {

    /* renamed from: d */
    public volatile c0 f392554d;

    /* renamed from: e */
    public final /* synthetic */ d0 f392555e;

    public b0(d0 d0Var) {
        this.f392555e = d0Var;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "RecordModeAsyncRead_record";
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException, SecurityException, IllegalArgumentException {
        d0 d0Var;
        int i16;
        int i17;
        m2.j("MicroMsg.RecordModeAsyncRead", "RecordThread started. frameSize:%d", Integer.valueOf(this.f392555e.f392557e));
        if (-123456789 != this.f392555e.f392573b) {
            m2.j("MicroMsg.RecordModeAsyncRead", "set priority to " + this.f392555e.f392573b, null);
            Process.setThreadPriority(this.f392555e.f392573b);
        }
        synchronized (this.f392555e.f392569q) {
            m2.j("MicroMsg.RecordModeAsyncRead", "RecordRunnable#run lock[%s] mStatusLock[%s]", Long.valueOf(Thread.currentThread().getId()), this.f392555e.f392569q);
            d0 d0Var2 = this.f392555e;
            if (1 != d0Var2.f392558f) {
                m2.e("MicroMsg.RecordModeAsyncRead", "status is not inited, now status: " + this.f392555e.f392558f, null);
                return;
            }
            d0Var2.f392558f = 2;
            byte[] bArr = new byte[d0Var2.f392557e];
            while (true) {
                d0 d0Var3 = this.f392555e;
                if (2 != d0Var3.f392558f) {
                    break;
                }
                synchronized (d0Var3.f392568p) {
                    this.f392555e.getClass();
                }
                d0 d0Var4 = this.f392555e;
                if (d0Var4.f392563k == null) {
                    m2.j("MicroMsg.RecordModeAsyncRead", "mAudioRecord is null, so stop record.", null);
                    synchronized (this.f392555e.f392569q) {
                        this.f392555e.f392558f = 3;
                    }
                    break;
                }
                if (d0Var4.f392556d) {
                    bArr = new byte[d0Var4.f392557e];
                }
                d0Var4.f392574c++;
                new eo.j();
                d0 d0Var5 = this.f392555e;
                int length = d0Var5.f392563k.read(bArr, 0, d0Var5.f392557e);
                d0 d0Var6 = this.f392555e;
                if (2 != d0Var6.f392558f) {
                    m2.j("MicroMsg.RecordModeAsyncRead", "record mode has not been running and break", null);
                    break;
                }
                e0 e0Var = d0Var6.f392572a;
                if (e0Var != null) {
                    ((u) e0Var).a(length, bArr);
                }
                if (this.f392555e.f392557e != length) {
                    m2.j("MicroMsg.RecordModeAsyncRead", "read len " + length, null);
                }
                if (length < this.f392555e.f392557e) {
                    m2.j("MicroMsg.RecordModeAsyncRead", "read too fast? sleep 10 ms", null);
                    try {
                        Thread.sleep(10L);
                    } catch (InterruptedException unused) {
                    }
                }
                d0 d0Var7 = this.f392555e;
                c cVar = d0Var7.f392566n;
                if (cVar != null && length > 0) {
                    if (length > bArr.length) {
                        length = bArr.length;
                    }
                    if (d0Var7.f392565m != null) {
                        if (d0Var7.f392560h) {
                            Arrays.fill(bArr, 0, length, (byte) 0);
                        }
                        sn.b bVar = this.f392555e.f392565m;
                        int i18 = -1;
                        if (length > 0) {
                            int i19 = bVar.f357562d;
                            int i26 = bVar.f357563e;
                            if (i19 == i26) {
                                i16 = bVar.f357559a;
                            } else {
                                int i27 = bVar.f357559a;
                                if ((i26 + 1) % i27 == i19) {
                                    i16 = 0;
                                } else {
                                    if (i19 < i26) {
                                        bVar.f357560b = i26 - i19;
                                    } else if (i19 > i26) {
                                        bVar.f357560b = (i26 + i27) - i19;
                                    }
                                    i16 = i27 - bVar.f357560b;
                                }
                            }
                            if (length <= i16) {
                                int i28 = bVar.f357559a;
                                if ((i26 + length) % i28 != i19) {
                                    if (i19 >= i26 || length <= (i17 = i28 - i26)) {
                                        System.arraycopy(bArr, 0, bVar.f357561c, i26, length);
                                        bVar.f357563e = (bVar.f357563e + length) % bVar.f357559a;
                                    } else {
                                        System.arraycopy(bArr, 0, bVar.f357561c, i26, i17);
                                        int i29 = bVar.f357559a - bVar.f357563e;
                                        System.arraycopy(bArr, i29, bVar.f357561c, 0, length - i29);
                                        int i36 = bVar.f357559a;
                                        int i37 = length - (i36 - bVar.f357563e);
                                        bVar.f357563e = i37;
                                        bVar.f357563e = i37 % i36;
                                    }
                                    i18 = 0;
                                }
                            }
                        } else {
                            bVar.getClass();
                        }
                        if (i18 != 0) {
                            m2.e("MicroMsg.RecordModeAsyncRead", "WriteToBuffer Failed, ret:%d AudioBuffer length: %d", Integer.valueOf(i18), Integer.valueOf(this.f392555e.f392565m.a()));
                        }
                    } else if (cVar == null) {
                        continue;
                    } else {
                        if (d0Var7.f392560h) {
                            Arrays.fill(bArr, 0, length, (byte) 0);
                        }
                        d0 d0Var8 = this.f392555e;
                        if (2 != d0Var8.f392558f) {
                            m2.j("MicroMsg.RecordModeAsyncRead", "record mode has not been running and break, do not callback ", null);
                            break;
                        }
                        d0Var8.f392566n.b(bArr, length);
                    }
                }
            }
            if (this.f392554d != null) {
                z zVar = (z) this.f392554d;
                zVar.f392718a.f392564l.f392554d = null;
                q3 q3Var = zVar.f392718a.f392562j;
                if (q3Var != null) {
                    q3Var.removeCallbacksAndMessages(null);
                    zVar.f392718a.f392562j.quitSafely();
                    zVar.f392718a.f392562j = null;
                }
                HandlerThread handlerThread = zVar.f392718a.f392561i;
                if (handlerThread != null) {
                    handlerThread.quitSafely();
                    zVar.f392718a.f392561i = null;
                }
                m2.j("MicroMsg.RecordModeAsyncRead", "finish stopRecord", null);
                d0 d0Var9 = zVar.f392718a;
                if (d0Var9.f392565m != null) {
                    Future future = d0Var9.f392570r;
                    if (future != null) {
                        future.cancel(false);
                        zVar.f392718a.f392570r = null;
                    }
                    d0 d0Var10 = zVar.f392718a;
                    sn.b bVar2 = d0Var10.f392565m;
                    bVar2.f357559a = 0;
                    bVar2.f357560b = 0;
                    bVar2.f357562d = 0;
                    bVar2.f357563e = 0;
                    bVar2.f357561c = null;
                    synchronized (d0Var10.f392567o) {
                        d0Var = zVar.f392718a;
                        d0Var.f392565m = null;
                        d0Var.f392566n = null;
                    }
                    d0Var.f392565m = null;
                }
            }
            m2.j("MicroMsg.RecordModeAsyncRead", "RecordThread exited.", null);
        }
    }
}
