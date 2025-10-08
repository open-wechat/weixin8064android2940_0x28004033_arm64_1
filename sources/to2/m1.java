package to2;

import android.view.View;

/* loaded from: classes2.dex */
public final class m1 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o1 f366298a;

    public m1(o1 o1Var) {
        this.f366298a = o1Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        o1 o1Var = this.f366298a;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotSessionVM", "enterFindPage isEnable=" + o1Var.f366320h, null);
        } else if (o1Var.f366320h) {
            if (!o1Var.f366321i) {
                o1Var.G3(1);
                o1Var.F3(o1Var.C3(1));
            }
            o1Var.f366321i = false;
        }
    }
}
