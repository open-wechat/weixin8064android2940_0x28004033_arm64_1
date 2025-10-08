package androidx.fragment.app;

import android.view.View;

/* loaded from: classes12.dex */
public class u extends s0 {

    /* renamed from: d */
    public final /* synthetic */ s0 f7157d;

    /* renamed from: e */
    public final /* synthetic */ DialogFragment f7158e;

    public u(DialogFragment dialogFragment, s0 s0Var) {
        this.f7158e = dialogFragment;
        this.f7157d = s0Var;
    }

    @Override // androidx.fragment.app.s0
    public View b(int i16) {
        View viewOnFindViewById = this.f7158e.onFindViewById(i16);
        if (viewOnFindViewById != null) {
            return viewOnFindViewById;
        }
        s0 s0Var = this.f7157d;
        if (s0Var.c()) {
            return s0Var.b(i16);
        }
        return null;
    }

    @Override // androidx.fragment.app.s0
    public boolean c() {
        return this.f7158e.onHasView() || this.f7157d.c();
    }
}
