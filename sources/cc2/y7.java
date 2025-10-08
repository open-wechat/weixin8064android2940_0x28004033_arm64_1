package cc2;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes.dex */
public final class y7 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e8 f22800d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p8 f22801e;

    public y7(e8 e8Var, p8 p8Var) {
        this.f22800d = e8Var;
        this.f22801e = p8Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        e8 e8Var;
        qo4.w1 w1Var;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f22800d.f22202c;
        if (i1Var != null) {
            kotlin.jvm.internal.o.d(g4Var);
            p8 p8Var = this.f22801e;
            kotlin.jvm.internal.o.g(p8Var, "<this>");
            if (!md2.k4.f304092a.p(((zd2.v0) p8Var.c(zd2.v0.class)).G1) || ((zd2.v0) p8Var.c(zd2.v0.class)).f444180m == null) {
                return;
            }
            FinderObject finderObject = ((zd2.v0) p8Var.c(zd2.v0.class)).f444180m;
            if ((finderObject != null && finderObject.getId() == 0) || (e8Var = p8Var.f22525f) == null || (w1Var = e8Var.f22210k) == null) {
                return;
            }
            ((com.tencent.mm.pluginsdk.forward.m) w1Var).da(p8Var.f22521d, g4Var, i1Var, 2, new s9(p8Var));
        }
    }
}
