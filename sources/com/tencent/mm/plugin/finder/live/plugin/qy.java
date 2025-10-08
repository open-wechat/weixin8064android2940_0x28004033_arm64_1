package com.tencent.mm.plugin.finder.live.plugin;

import android.view.MenuItem;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class qy implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ cz f108029d;

    /* renamed from: e */
    public final /* synthetic */ di5.a f108030e;

    public qy(cz czVar, di5.a aVar) {
        this.f108029d = czVar;
        this.f108030e = aVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        int itemId = menuItem.getItemId();
        cz czVar = this.f108029d;
        if (itemId != czVar.f106288r) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = czVar.G;
            if (i1Var != null) {
                i1Var.t();
            }
            czVar.t1();
            return;
        }
        this.f108030e.invoke();
        com.tencent.mm.ui.widget.dialog.i1 i1Var2 = czVar.G;
        if (i1Var2 != null) {
            i1Var2.t();
        }
        if (czVar.f106286p.getLiveRole() == 1) {
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            yc2.h4 h4Var = yc2.h0.f433913i;
            h4Var.T.f434268u++;
            JSONObject jSONObject = new JSONObject();
            yc2.u2[] u2VarArr = yc2.u2.f434605d;
            String strValueOf = String.valueOf(5);
            String str = czVar.H;
            if (str == null) {
                str = "";
            }
            jSONObject.put(strValueOf, str);
            yc2.i4 i4Var = yc2.i4.f434006i;
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            if (h4Var.W) {
                i4Var = yc2.i4.f434009n;
            }
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.L6((pp2.qa) mVarC, i4Var, jSONObject.toString(), null, 4, null);
        }
    }
}
