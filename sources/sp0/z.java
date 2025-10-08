package sp0;

import com.tencent.maas.moviecomposing.segments.FancyTextSegment;
import oh5.f0;
import zp0.v0;

/* loaded from: classes6.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f357867d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FancyTextSegment f357868e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(d0 d0Var, FancyTextSegment fancyTextSegment) {
        super(0);
        this.f357867d = d0Var;
        this.f357868e = fancyTextSegment;
    }

    @Override // di5.a
    public Object invoke() {
        d0 d0Var = this.f357867d;
        if (((v0) ((oh5.n) d0Var.A).getValue()).R3()) {
            t tVar = (t) d0Var.f65158w;
            if ((tVar != null ? tVar.getSelectedTabPage() : null) == zo0.e.f446465e) {
                d0 d0Var2 = this.f357867d;
                d05.e.launchUI$default(d0Var2, null, null, new y(d0Var2, this.f357868e, null), 3, null);
            }
        }
        return f0.f319900a;
    }
}
