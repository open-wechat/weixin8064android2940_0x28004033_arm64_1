package bk2;

import android.view.MenuItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import qb2.nc;
import tw4.h4;
import tw4.s4;

/* loaded from: classes.dex */
public final class p0 implements s4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f16763a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ qo4.w1 f16764b;

    public p0(com.tencent.mm.ui.widget.dialog.i1 i1Var, qo4.w1 w1Var) {
        this.f16763a = i1Var;
        this.f16764b = w1Var;
    }

    @Override // tw4.s4
    public final void a(MenuItem menuItem, int i16) {
        zd2.v0 v0Var = (zd2.v0) nc.f334681a.i(zd2.v0.class);
        FinderObject finderObject = v0Var != null ? v0Var.f444180m : null;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f16763a;
        if (i1Var == null || finderObject == null) {
            return;
        }
        kotlin.jvm.internal.o.e(menuItem, "null cannot be cast to non-null type com.tencent.mm.ui.base.MMMenuItem");
        ((com.tencent.mm.pluginsdk.forward.m) this.f16764b).Ia(i1Var, (h4) menuItem);
    }
}
