package md2;

import android.view.MenuItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import qb2.nc;

/* loaded from: classes.dex */
public final class c2 implements tw4.s4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f303983a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f303984b;

    public c2(kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2) {
        this.f303983a = h0Var;
        this.f303984b = h0Var2;
    }

    @Override // tw4.s4
    public final void a(MenuItem menuItem, int i16) {
        Object obj = this.f303983a.f292782d;
        zd2.v0 v0Var = (zd2.v0) nc.f334681a.i(zd2.v0.class);
        FinderObject finderObject = v0Var != null ? v0Var.f444180m : null;
        if (obj == null || finderObject == null) {
            return;
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = (com.tencent.mm.ui.widget.dialog.i1) obj;
        qo4.w1 w1Var = (qo4.w1) this.f303984b.f292782d;
        if (w1Var != null) {
            kotlin.jvm.internal.o.e(menuItem, "null cannot be cast to non-null type com.tencent.mm.ui.base.MMMenuItem");
            ((com.tencent.mm.pluginsdk.forward.m) w1Var).Ia(i1Var, (tw4.h4) menuItem);
        }
    }
}
