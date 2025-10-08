package dw0;

import android.media.AudioTrack;
import android.media.MediaPlayer;
import android.os.Process;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes13.dex */
public class j0 implements de5.h {

    /* renamed from: d */
    public final /* synthetic */ k0 f216640d;

    public j0(k0 k0Var) {
        this.f216640d = k0Var;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "SpeexPlayer_play";
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException, SecurityException, IOException, IllegalArgumentException {
        AudioTrack audioTrack;
        try {
            Process.setThreadPriority(-16);
            k0 k0Var = this.f216640d;
            k0Var.f216657q = w6.F(k0Var.f216642b);
            while (true) {
                if (this.f216640d.f216645e != 1 && this.f216640d.f216645e != 2) {
                    break;
                }
                k0 k0Var2 = this.f216640d;
                k0Var2.f216656p = k0Var2.f216657q.read(k0Var2.f216655o);
                k0 k0Var3 = this.f216640d;
                int i16 = k0Var3.f216656p;
                if (i16 != -1) {
                    byte[] bArrA = k0Var3.f216648h.a(k0Var3.f216655o, 0, i16);
                    if (bArrA != null && bArrA.length != 0) {
                        int length = bArrA.length;
                        int i17 = 0;
                        while (true) {
                            k0 k0Var4 = this.f216640d;
                            if (length < k0Var4.f216658r || k0Var4.f216645e != 1) {
                                break;
                            }
                            k0 k0Var5 = this.f216640d;
                            boolean z16 = k0Var5.f216653m;
                            if (z16) {
                                Thread.sleep(20L);
                            } else {
                                AudioTrack audioTrack2 = k0Var5.f216641a;
                                if (audioTrack2 != null && !z16) {
                                    audioTrack2.write(bArrA, i17, k0Var5.f216658r);
                                    int i18 = this.f216640d.f216658r;
                                    i17 += i18;
                                    length -= i18;
                                }
                            }
                        }
                        k0 k0Var6 = this.f216640d;
                        if (length < k0Var6.f216658r && length > 0 && (audioTrack = k0Var6.f216641a) != null) {
                            audioTrack.write(bArrA, i17, length);
                        }
                    }
                    this.f216640d.f216645e = 0;
                } else {
                    k0Var3.f216645e = 0;
                }
                if (this.f216640d.f216645e == 2) {
                    this.f216640d.getClass();
                    synchronized ("") {
                        try {
                            this.f216640d.getClass();
                            "".notify();
                        } catch (Exception e16) {
                            boolean z17 = x8.f182599a;
                            m2.e("MicroMsg.SpeexPlayer", "exception:%s", c4.c(e16));
                        }
                    }
                    this.f216640d.getClass();
                    synchronized ("") {
                        try {
                            this.f216640d.getClass();
                            "".wait();
                        } catch (Exception e17) {
                            boolean z18 = x8.f182599a;
                            m2.e("MicroMsg.SpeexPlayer", "exception:%s", c4.c(e17));
                        }
                    }
                } else {
                    this.f216640d.getClass();
                    synchronized ("") {
                        try {
                            this.f216640d.getClass();
                            "".notify();
                        } catch (Exception e18) {
                            boolean z19 = x8.f182599a;
                            m2.e("MicroMsg.SpeexPlayer", "exception:%s", c4.c(e18));
                        }
                    }
                }
            }
            if (this.f216640d.f216645e != 3) {
                Thread.sleep(1000L);
            }
        } catch (Exception e19) {
            boolean z26 = x8.f182599a;
            m2.e("MicroMsg.SpeexPlayer", "exception:%s", c4.c(e19));
            MediaPlayer.OnErrorListener onErrorListener = this.f216640d.f216650j;
            if (onErrorListener != null) {
                ((i0) onErrorListener).onError(null, 0, 0);
            }
            this.f216640d.f216645e = 0;
        }
        InputStream inputStream = this.f216640d.f216657q;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e26) {
                boolean z27 = x8.f182599a;
                m2.e("MicroMsg.SpeexPlayer", "exception:%s", c4.c(e26));
            }
            this.f216640d.f216657q = null;
        }
        int iC = this.f216640d.f216648h.c();
        if (this.f216640d.f216645e != 3) {
            wk.e eVar = this.f216640d.f216643c;
            if (eVar != null) {
                eVar.onCompletion();
            }
            MediaPlayer.OnCompletionListener onCompletionListener = this.f216640d.f216649i;
            if (onCompletionListener != null) {
                ((h0) onCompletionListener).onCompletion(null);
            }
        } else {
            try {
                this.f216640d.m();
            } catch (Exception unused) {
            }
        }
        if (iC != 0) {
            m2.e("MicroMsg.SpeexPlayer", "res: " + iC, null);
        }
    }
}
