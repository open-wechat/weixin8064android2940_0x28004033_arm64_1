package rc2;

import android.view.View;

/* loaded from: classes.dex */
public final class f2 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j2 f344198a;

    public f2(j2 j2Var) {
        this.f344198a = j2Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            j2 j2Var = this.f344198a;
            j2Var.f344228d.postDelayed(new e2(j2Var), 3000L);
        }
    }
}
