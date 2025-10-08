package va3;

import android.widget.FrameLayout;

/* loaded from: classes9.dex */
public final class y extends g0 {

    /* renamed from: y */
    public final String f380696y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(String str, FrameLayout container, e64.j0 j0Var, e64.t tVar) {
        super(str, container, j0Var, tVar);
        kotlin.jvm.internal.o.g(container, "container");
        this.f380696y = "MicroMsg.TingCardFeedView#" + hashCode();
    }

    @Override // va3.g0, y45.r
    public void a() {
        h();
        f();
    }

    @Override // va3.g0, y45.r
    public void b() {
        a();
    }

    @Override // y45.r
    public boolean d() {
        return true;
    }

    @Override // va3.g0
    public String m() {
        return this.f380696y;
    }

    @Override // va3.g0
    public void o() {
    }

    @Override // y45.r, d05.g
    public boolean onBackPressed() {
        return false;
    }
}
