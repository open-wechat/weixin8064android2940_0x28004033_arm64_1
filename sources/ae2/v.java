package ae2;

import wq4.th1;

/* loaded from: classes3.dex */
public final class v extends a0 {

    /* renamed from: a, reason: collision with root package name */
    public final m f2687a;

    public v(m songInfo) {
        kotlin.jvm.internal.o.g(songInfo, "songInfo");
        this.f2687a = songInfo;
    }

    @Override // ae2.a0
    public boolean a(a0 newState) {
        kotlin.jvm.internal.o.g(newState, "newState");
        if (v.class != newState.getClass()) {
            return true;
        }
        v vVar = (v) newState;
        m mVar = this.f2687a;
        th1 th1Var = mVar != null ? mVar.f2661b : null;
        return !kotlin.jvm.internal.o.b(th1Var, vVar.f2687a != null ? r4.f2661b : null);
    }
}
