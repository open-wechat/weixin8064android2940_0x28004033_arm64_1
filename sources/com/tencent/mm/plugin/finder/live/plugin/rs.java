package com.tencent.mm.plugin.finder.live.plugin;

import android.view.MenuItem;
import com.tencent.mm.protocal.protobuf.FinderContact;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.th1;

/* loaded from: classes3.dex */
public final class rs implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bu f108161d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f108162e;

    public rs(bu buVar, di5.a aVar) {
        this.f108161d = buVar;
        this.f108162e = aVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        String username;
        FinderContact finderContact;
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        int itemId = menuItem.getItemId();
        bu buVar = this.f108161d;
        if (itemId != buVar.f106159u) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = buVar.f106150p1;
            if (i1Var != null) {
                i1Var.t();
                return;
            }
            return;
        }
        this.f108162e.invoke();
        com.tencent.mm.ui.widget.dialog.i1 i1Var2 = buVar.f106150p1;
        if (i1Var2 != null) {
            i1Var2.t();
        }
        if (buVar.f106151q.getLiveRole() == 1) {
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            yc2.h4 h4Var = yc2.h0.f433913i;
            h4Var.T.f434268u++;
            JSONObject jSONObject = new JSONObject();
            yc2.u2[] u2VarArr = yc2.u2.f434605d;
            String strValueOf = String.valueOf(5);
            th1 th1Var = buVar.f106167y0;
            if (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null || (username = finderContact.getUsername()) == null) {
                username = "";
            }
            jSONObject.put(strValueOf, username);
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
