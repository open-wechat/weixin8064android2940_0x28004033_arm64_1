package com.tencent.mm.plugin.finder.feed;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.feed.ui.FinderPoiManageUI;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.fx4;
import wq4.yw4;
import wq4.zw5;

/* loaded from: classes2.dex */
public final class om implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pm f102802d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.h4 f102803e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.c2 f102804f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f102805g;

    public om(pm pmVar, sf2.h4 h4Var, androidx.recyclerview.widget.c2 c2Var, int i16) {
        this.f102802d = pmVar;
        this.f102803e = h4Var;
        this.f102804f = c2Var;
        this.f102805g = i16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        fx4 fx4Var;
        yw4 yw4Var;
        if (menuItem.getItemId() == 10002) {
            pm pmVar = this.f102802d;
            pmVar.getClass();
            sf2.h4 h4Var = this.f102803e;
            boolean z16 = true;
            String poiId = h4Var.f355385d.getString(1);
            if (poiId != null && poiId.length() != 0) {
                z16 = false;
            }
            if (!z16) {
                fm fmVar = pmVar.f102890e;
                fmVar.getClass();
                kotlin.jvm.internal.o.g(poiId, "poiId");
                rg0.j1.d().g(new g32.p6(fmVar.f100886d, poiId));
            }
            zw5 zw5Var = (zw5) h4Var.f355385d.getCustom(0);
            if (zw5Var != null && (fx4Var = zw5Var.f416444d) != null && (yw4Var = fx4Var.f399475d) != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("poi_name", yw4Var.f415576e);
                bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                fk2.f3 f3Var = (fk2.f3) mVarC;
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                String strR = wk5.i0.r(string, ",", ";", false);
                FinderPoiManageUI context = pmVar.f102889d;
                kotlin.jvm.internal.o.g(context, "context");
                com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
                fk2.f3.Ma(f3Var, 1, "profile_poiMngmt_del", strR, jzVar != null ? jzVar.J3() : null, null, 16, null);
            }
            if (pmVar.f102890e.f100890h.remove(h4Var)) {
                this.f102804f.notifyItemRemoved(this.f102805g);
            }
        }
    }
}
