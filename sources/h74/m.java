package h74;

import oh5.f0;
import rd5.t0;
import yt4.e1;
import yt4.g0;
import yt4.h0;
import yt4.n0;

/* loaded from: classes13.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f259701d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f259702e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(di5.l lVar, o oVar) {
        super(0);
        this.f259701d = lVar;
        this.f259702e = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        if (((e1) ((n0) bv4.n0.c(n0.class))).ga(h0.MICRO_PHONE, g0.Q, l.f259700a)) {
            di5.l lVar = this.f259701d;
            if (lVar != null) {
                lVar.invoke("permission_denied");
            }
        } else {
            ((t0) t0.f344539d).h(new k(this.f259702e, this.f259701d), "MicroMsg.AudioRecorderImpl");
        }
        return f0.f319900a;
    }
}
