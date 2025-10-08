package va3;

import android.widget.FrameLayout;

/* loaded from: classes9.dex */
public final class i extends p {

    /* renamed from: v, reason: collision with root package name */
    public final String f380645v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(String str, FrameLayout container, e64.j0 j0Var, e64.t tVar, int i16) {
        super(str, container, j0Var, tVar, i16);
        kotlin.jvm.internal.o.g(container, "container");
        this.f380645v = "MicroMsg.MusicCardFeedView#" + hashCode();
    }

    @Override // y45.r
    public void a() {
        h();
        f();
    }

    @Override // y45.r
    public void b() {
        a();
    }

    @Override // va3.p
    public String l() {
        return this.f380645v;
    }
}
