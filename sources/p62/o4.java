package p62;

import android.view.MenuItem;
import wq4.rv1;

/* loaded from: classes.dex */
public final class o4 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l8 f325016d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f325017e;

    public o4(l8 l8Var, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f325016d = l8Var;
        this.f325017e = i1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String string;
        String string2;
        Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        l8 l8Var = this.f325016d;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            l8 l8Var2 = this.f325016d;
            d05.e.launchUI$default(l8Var2, null, null, new u4(l8Var2, null), 3, null);
            if (!l8Var.f324936s1.f325027a) {
                bv4.m mVarC = bv4.n0.c(pp2.qa.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                pp2.qa qaVar = (pp2.qa) mVarC;
                yc2.t2 t2Var = yc2.t2.f434540o;
                lf0.g gVar = new lf0.g();
                gVar.o("type", 2);
                gVar.o("style_id", l8Var.f324929p0);
                String str = l8Var.f324932q1;
                gVar.o("is_pic", ((str == null || str.length() == 0) ? 1 : 0) ^ 1);
                String string3 = gVar.toString();
                rv1 rv1Var = l8Var.f324936s1.f325028b;
                pp2.qa.fb(qaVar, t2Var, string3, (rv1Var == null || (string2 = rv1Var.getString(3)) == null) ? "" : string2, null, 8, null);
            }
        } else if (numValueOf != null && numValueOf.intValue() == 1) {
            l8 l8Var3 = this.f325016d;
            d05.e.launchUI$default(l8Var3, null, null, new v4(l8Var3, null), 3, null);
            if (!l8Var.f324936s1.f325027a) {
                bv4.m mVarC2 = bv4.n0.c(pp2.qa.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                pp2.qa qaVar2 = (pp2.qa) mVarC2;
                yc2.t2 t2Var2 = yc2.t2.f434540o;
                lf0.g gVar2 = new lf0.g();
                gVar2.o("type", 1);
                gVar2.o("style_id", l8Var.f324929p0);
                String str2 = l8Var.f324932q1;
                gVar2.o("is_pic", ((str2 == null || str2.length() == 0) ? 1 : 0) ^ 1);
                String string4 = gVar2.toString();
                rv1 rv1Var2 = l8Var.f324936s1.f325028b;
                pp2.qa.fb(qaVar2, t2Var2, string4, (rv1Var2 == null || (string = rv1Var2.getString(3)) == null) ? "" : string, null, 8, null);
            }
        } else if (numValueOf != null && numValueOf.intValue() == 2) {
            l8 l8Var4 = this.f325016d;
            d05.e.launchUI$default(l8Var4, null, null, new k4(l8Var4, null), 3, null);
        }
        this.f325017e.t();
    }
}
