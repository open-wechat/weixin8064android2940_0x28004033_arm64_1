package cc2;

import android.view.MenuItem;
import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes.dex */
public final class d8 implements tw4.s4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p8 f22164a;

    public d8(p8 p8Var) {
        this.f22164a = p8Var;
    }

    @Override // tw4.s4
    public final void a(MenuItem menuItem, int i16) {
        qo4.w1 w1Var;
        p8 p8Var = this.f22164a;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        e8 e8Var = p8Var.f22525f;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = e8Var != null ? e8Var.f22202c : null;
        FinderObject finderObject = ((zd2.v0) p8Var.c(zd2.v0.class)).f444180m;
        if (i1Var == null || finderObject == null || e8Var == null || (w1Var = e8Var.f22210k) == null) {
            return;
        }
        kotlin.jvm.internal.o.e(menuItem, "null cannot be cast to non-null type com.tencent.mm.ui.base.MMMenuItem");
        ((com.tencent.mm.pluginsdk.forward.m) w1Var).Ia(i1Var, (tw4.h4) menuItem);
    }
}
