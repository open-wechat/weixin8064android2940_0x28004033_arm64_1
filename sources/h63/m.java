package h63;

import android.os.Message;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.n3;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class m implements n3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f259384d;

    public m(n nVar) {
        this.f259384d = nVar;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws IllegalStateException {
        n nVar = this.f259384d;
        a aVar = nVar.f259398n;
        if (aVar == null) {
            return false;
        }
        int i16 = message.what;
        if (i16 == 1) {
            if (!aVar.m()) {
                m2.j("MicroMsg.VideoPlayerImpl", "%s audio track prepare error, release now.", this.f259384d.a());
                this.f259384d.f259398n.o();
                n nVar2 = this.f259384d;
                nVar2.f259397m = true;
                nVar2.f259398n = null;
            }
            n nVar3 = this.f259384d;
            nVar3.b(nVar3.f259387c, SystemClock.elapsedRealtime(), 0L);
        } else if (i16 != 2) {
            if (i16 == 3) {
                m2.j("MicroMsg.TrackDataSource", "%s start to play", aVar.i());
                aVar.f259353f = false;
                aVar.t(3);
                aVar.w();
                n nVar4 = this.f259384d;
                nVar4.b(nVar4.f259387c, SystemClock.elapsedRealtime(), 0L);
            } else if (i16 == 4) {
                nVar.b(nVar.f259387c, SystemClock.elapsedRealtime(), 0L);
                this.f259384d.f259398n.l();
            } else if (i16 == 7) {
                aVar.o();
                n nVar5 = this.f259384d;
                nVar5.f259397m = true;
                nVar5.f259388d.obtainMessage(0).sendToTarget();
            }
        } else if (d.a(aVar.f259348a)) {
            this.f259384d.f259388d.obtainMessage(9).sendToTarget();
            this.f259384d.f259387c.removeMessages(2);
        } else {
            if (this.f259384d.f259398n.f259348a == -1) {
                this.f259384d.f259385a.obtainMessage(-1, -1, -1).sendToTarget();
                this.f259384d.f259386b.removeMessages(2);
            } else {
                n nVar6 = this.f259384d;
                if (nVar6.f259398n.c(nVar6.f259392h, nVar6.f259391g) == 2) {
                    q3 q3Var = this.f259384d.f259388d;
                    q3Var.sendMessageDelayed(q3Var.obtainMessage(2), 10L);
                }
                n nVar7 = this.f259384d;
                int i17 = nVar7.f259394j;
                if (i17 == 3) {
                    nVar7.b(nVar7.f259387c, SystemClock.elapsedRealtime(), this.f259384d.f259393i.f259340h);
                } else if (i17 == 5 || i17 == 1 || i17 == 0) {
                    nVar7.b(nVar7.f259387c, SystemClock.elapsedRealtime(), 0L);
                } else {
                    nVar7.f259387c.removeMessages(2);
                }
            }
        }
        return false;
    }
}
