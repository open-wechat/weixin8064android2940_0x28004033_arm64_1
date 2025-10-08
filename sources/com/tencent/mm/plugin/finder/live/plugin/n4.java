package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.MenuItem;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class n4 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ int f107506d;

    /* renamed from: e */
    public final /* synthetic */ t4 f107507e;

    /* renamed from: f */
    public final /* synthetic */ int f107508f;

    /* renamed from: g */
    public final /* synthetic */ int f107509g;

    /* renamed from: h */
    public final /* synthetic */ int f107510h;

    public n4(int i16, t4 t4Var, int i17, int i18, int i19) {
        this.f107506d = i16;
        this.f107507e = t4Var;
        this.f107508f = i17;
        this.f107509g = i18;
        this.f107510h = i19;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException, Resources.NotFoundException {
        int itemId = menuItem.getItemId();
        int i17 = this.f107506d;
        t4 t4Var = this.f107507e;
        if (itemId == i17) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 4);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            t4.x1(t4Var, string);
            c72.x xVar = (c72.x) t4Var.T0(c72.x.class);
            if (xVar != null) {
                xVar.l4(1, "");
                return;
            }
            return;
        }
        if (itemId == this.f107508f) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", 4);
            String string2 = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            t4.x1(t4Var, string2);
            c72.x xVar2 = (c72.x) t4Var.T0(c72.x.class);
            if (xVar2 != null) {
                xVar2.l4(1, "");
                return;
            }
            return;
        }
        if (itemId == this.f107509g) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("type", 6);
            String string3 = jSONObject3.toString();
            kotlin.jvm.internal.o.f(string3, "toString(...)");
            t4.x1(t4Var, string3);
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            Context context = t4Var.f3734d.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            int i18 = t4Var.f108374y0;
            ((i70.e) oVar).getClass();
            com.tencent.mm.pluginsdk.ui.tools.g7.d((Activity) context, i18, 1, 28, null);
            return;
        }
        if (itemId == this.f107510h) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("type", 6);
            String string4 = jSONObject4.toString();
            kotlin.jvm.internal.o.f(string4, "toString(...)");
            t4.x1(t4Var, string4);
            c72.x xVar3 = (c72.x) t4Var.T0(c72.x.class);
            if (xVar3 != null) {
                xVar3.l4(2, "");
            }
        }
    }
}
