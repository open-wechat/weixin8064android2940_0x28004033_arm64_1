package h63;

import android.os.Message;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.n3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class l implements n3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f259383d;

    public l(n nVar) {
        this.f259383d = nVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Throwable {
        switch (message.what) {
            case 1:
                if (this.f259383d.f259396l.m()) {
                    n nVar = this.f259383d;
                    nVar.f259390f = nVar.f259396l.f259358k;
                    nVar.b(nVar.f259386b, SystemClock.elapsedRealtime(), 0L);
                } else {
                    this.f259383d.f259385a.obtainMessage(5, -1, -1).sendToTarget();
                }
                return false;
            case 2:
                g gVar = this.f259383d.f259393i;
                long j16 = gVar.f259339g;
                boolean z16 = x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
                if (gVar.f259339g > 0 && jElapsedRealtime >= 30) {
                    m2.s("MicroMsg.PlayTimeLine", "%s do some work delay 30ms!!![%d, %d]", gVar.c(), Long.valueOf(gVar.f259339g), Long.valueOf(jElapsedRealtime));
                    gVar.f259340h = 0L;
                }
                if (d.a(this.f259383d.f259396l.f259348a)) {
                    this.f259383d.f259388d.obtainMessage(9).sendToTarget();
                    this.f259383d.f259386b.removeMessages(2);
                } else {
                    if (this.f259383d.f259396l.f259348a == -1) {
                        this.f259383d.f259385a.obtainMessage(-1, -1, -1).sendToTarget();
                        this.f259383d.f259386b.removeMessages(2);
                    } else {
                        n nVar2 = this.f259383d;
                        int iC = nVar2.f259396l.c(nVar2.f259392h, nVar2.f259391g);
                        if (iC == 2) {
                            this.f259383d.f259388d.obtainMessage(2).sendToTarget();
                        }
                        if (iC == 7) {
                            this.f259383d.f259388d.obtainMessage(7).sendToTarget();
                            this.f259383d.f259386b.removeMessages(2);
                        } else {
                            if (iC == 10) {
                                n nVar3 = this.f259383d;
                                nVar3.b(nVar3.f259386b, SystemClock.elapsedRealtime(), 0L);
                                this.f259383d.f259393i.f259339g = SystemClock.elapsedRealtime();
                            } else {
                                n nVar4 = this.f259383d;
                                int i16 = nVar4.f259394j;
                                if (i16 == 3) {
                                    nVar4.b(nVar4.f259386b, SystemClock.elapsedRealtime(), this.f259383d.f259393i.f259340h);
                                } else if (i16 == 5 || i16 == 1 || i16 == 0 || i16 == 6) {
                                    nVar4.b(nVar4.f259386b, SystemClock.elapsedRealtime(), 0L);
                                } else {
                                    nVar4.f259386b.removeMessages(2);
                                }
                                this.f259383d.f259393i.f259339g = SystemClock.elapsedRealtime();
                            }
                        }
                    }
                }
                return false;
            case 3:
                this.f259383d.e(3);
                o oVar = this.f259383d.f259396l;
                m2.j("MicroMsg.TrackDataSource", "%s start to play", oVar.i());
                oVar.f259353f = false;
                oVar.t(3);
                n nVar5 = this.f259383d;
                nVar5.b(nVar5.f259386b, SystemClock.elapsedRealtime(), 0L);
                return false;
            case 4:
                this.f259383d.e(4);
                n nVar6 = this.f259383d;
                nVar6.b(nVar6.f259386b, SystemClock.elapsedRealtime(), 0L);
                this.f259383d.f259396l.l();
                return false;
            case 5:
                Object obj = message.obj;
                if (obj instanceof int[]) {
                    int[] iArr = (int[]) obj;
                    if (iArr.length == 2) {
                        int i17 = iArr[0];
                        boolean z17 = iArr[1] == 1;
                        long jS = this.f259383d.f259396l.s(i17);
                        boolean z18 = z17 && jS >= 0 && jS < ((long) i17);
                        m2.j("MicroMsg.VideoPlayerImpl", "%s can seek precision[%b] after seek [%d, %d]", this.f259383d.a(), Boolean.valueOf(z18), Long.valueOf(jS), Integer.valueOf(i17));
                        this.f259383d.f259396l.t(6);
                        this.f259383d.d(6);
                        if (z18) {
                            this.f259383d.f259393i.f259335c = i17;
                        } else {
                            this.f259383d.f259393i.f259335c = jS;
                        }
                        this.f259383d.e(6);
                        n nVar7 = this.f259383d;
                        nVar7.b(nVar7.f259386b, SystemClock.elapsedRealtime(), 0L);
                    } else {
                        m2.e("MicroMsg.VideoPlayerImpl", "seek data length error", null);
                    }
                } else {
                    m2.e("MicroMsg.VideoPlayerImpl", "seek data type error", null);
                }
                return false;
            case 6:
            default:
                return false;
            case 7:
                this.f259383d.f259396l.o();
                n nVar8 = this.f259383d;
                nVar8.f259395k = true;
                nVar8.f259388d.obtainMessage(0).sendToTarget();
                return false;
            case 8:
                this.f259383d.f259396l.f();
                return false;
        }
    }
}
