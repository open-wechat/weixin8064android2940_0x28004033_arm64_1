package p62;

import android.view.MenuItem;
import java.util.HashMap;
import wq4.rv1;

/* loaded from: classes.dex */
public final class i9 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f324836d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gb f324837e;

    public i9(com.tencent.mm.ui.widget.dialog.i1 i1Var, gb gbVar) {
        this.f324836d = i1Var;
        this.f324837e = gbVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String string;
        String string2;
        String string3;
        String string4;
        Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f324836d;
        String str = "";
        gb gbVar = this.f324837e;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            gb gbVar2 = this.f324837e;
            d05.e.launchUI$default(gbVar2, null, null, new o9(gbVar2, null), 3, null);
            HashMap map = new HashMap();
            rv1 rv1Var = gbVar.I;
            if (rv1Var != null && (string4 = rv1Var.getString(4)) != null) {
                str = string4;
            }
            map.put("notice_id", str);
            map.put("type", "1");
            bv4.m mVarC = bv4.n0.c(pp2.qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.j5((pp2.qa) mVarC, yc2.q1.f434309p2, map, null, "200", null, null, false, 116, null);
        } else if (numValueOf != null && numValueOf.intValue() == 1) {
            gb gbVar3 = this.f324837e;
            d05.e.launchUI$default(gbVar3, null, null, new p9(gbVar3, null), 3, null);
            HashMap map2 = new HashMap();
            rv1 rv1Var2 = gbVar.I;
            if (rv1Var2 != null && (string3 = rv1Var2.getString(4)) != null) {
                str = string3;
            }
            map2.put("notice_id", str);
            map2.put("type", "2");
            bv4.m mVarC2 = bv4.n0.c(pp2.qa.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            pp2.qa.j5((pp2.qa) mVarC2, yc2.q1.f434309p2, map2, null, "200", null, null, false, 116, null);
        } else if (numValueOf != null && numValueOf.intValue() == 3) {
            gb gbVar4 = this.f324837e;
            d05.e.launchUI$default(gbVar4, null, null, new g9(gbVar4, null), 3, null);
            HashMap map3 = new HashMap();
            rv1 rv1Var3 = gbVar.I;
            if (rv1Var3 != null && (string2 = rv1Var3.getString(4)) != null) {
                str = string2;
            }
            map3.put("notice_id", str);
            map3.put("type", "4");
            bv4.m mVarC3 = bv4.n0.c(pp2.qa.class);
            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
            pp2.qa.j5((pp2.qa) mVarC3, yc2.q1.f434309p2, map3, null, "200", null, null, false, 116, null);
        } else if (numValueOf != null && numValueOf.intValue() == 2) {
            gb gbVar5 = this.f324837e;
            d05.e.launchUI$default(gbVar5, null, null, new m9(gbVar5, i1Var, null), 3, null);
            HashMap map4 = new HashMap();
            rv1 rv1Var4 = gbVar.I;
            if (rv1Var4 != null && (string = rv1Var4.getString(4)) != null) {
                str = string;
            }
            map4.put("notice_id", str);
            map4.put("type", "3");
            bv4.m mVarC4 = bv4.n0.c(pp2.qa.class);
            kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
            pp2.qa.j5((pp2.qa) mVarC4, yc2.q1.f434309p2, map4, null, "200", null, null, false, 116, null);
        }
        i1Var.t();
    }
}
