package com.tencent.mm.plugin.mv.ui.uic;

import android.view.MenuItem;
import com.tencent.mm.R;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class q0 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f142556d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0 f142557e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f142558f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ JSONArray f142559g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ JSONArray f142560h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ JSONObject f142561i;

    public q0(JSONObject jSONObject, t0 t0Var, JSONObject jSONObject2, JSONArray jSONArray, JSONArray jSONArray2, JSONObject jSONObject3) {
        this.f142556d = jSONObject;
        this.f142557e = t0Var;
        this.f142558f = jSONObject2;
        this.f142559g = jSONArray;
        this.f142560h = jSONArray2;
        this.f142561i = jSONObject3;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        t0 t0Var = this.f142557e;
        switch (itemId) {
            case 1101:
                com.tencent.mm.sdk.platformtools.b0.e(this.f142556d.toString());
                co.a.makeText(t0Var.getActivity(), R.string.f46332st, 0).show();
                break;
            case 1102:
                com.tencent.mm.sdk.platformtools.b0.e(this.f142558f.toString());
                co.a.makeText(t0Var.getActivity(), R.string.f46332st, 0).show();
                break;
            case 1103:
                com.tencent.mm.sdk.platformtools.b0.e(this.f142559g.toString());
                co.a.makeText(t0Var.getActivity(), R.string.f46332st, 0).show();
                break;
            case 1104:
                com.tencent.mm.sdk.platformtools.b0.e(this.f142560h.toString());
                co.a.makeText(t0Var.getActivity(), R.string.f46332st, 0).show();
                break;
            case 1105:
                com.tencent.mm.sdk.platformtools.b0.e(this.f142561i.toString());
                co.a.makeText(t0Var.getActivity(), R.string.f46332st, 0).show();
                break;
        }
    }
}
