package p62;

import android.view.MenuItem;
import wq4.rv1;

/* loaded from: classes.dex */
public final class p4 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f325045d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l8 f325046e;

    public p4(com.tencent.mm.ui.widget.dialog.i1 i1Var, l8 l8Var) {
        this.f325045d = i1Var;
        this.f325046e = l8Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String string;
        Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        if (numValueOf != null && numValueOf.intValue() == 3) {
            l8 l8Var = this.f325046e;
            if (l8Var.f324936s1.f325027a) {
                yc2.v2[] v2VarArr = yc2.v2.f434639d;
                l8Var.c4(5);
            } else {
                bv4.m mVarC = bv4.n0.c(pp2.qa.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                pp2.qa qaVar = (pp2.qa) mVarC;
                yc2.t2 t2Var = yc2.t2.f434538m;
                lf0.g gVar = new lf0.g();
                gVar.o("style_id", l8Var.f324929p0);
                String str = l8Var.f324932q1;
                gVar.o("is_pic", ((str == null || str.length() == 0) ? 1 : 0) ^ 1);
                String string2 = gVar.toString();
                rv1 rv1Var = l8Var.f324936s1.f325028b;
                if (rv1Var == null || (string = rv1Var.getString(3)) == null) {
                    string = "";
                }
                pp2.qa.fb(qaVar, t2Var, string2, string, null, 8, null);
            }
            d05.e.launchUI$default(l8Var, null, null, new l4(l8Var, null), 3, null);
        }
        this.f325045d.t();
    }
}
