package y42;

import android.view.View;

/* loaded from: classes6.dex */
public final class j2 implements oj0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f429585a;

    public j2(View view) {
        this.f429585a = view;
    }

    @Override // oj0.a
    public final void a(boolean z16, Object[] objArr) {
        t2 t2Var = t2.f429717a;
        View view = this.f429585a;
        if (view != null) {
            ah0.v.V(new j1(z16, view));
        }
    }
}
