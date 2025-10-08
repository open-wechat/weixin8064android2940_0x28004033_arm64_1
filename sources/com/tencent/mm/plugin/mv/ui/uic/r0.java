package com.tencent.mm.plugin.mv.ui.uic;

import android.view.MenuItem;
import com.tencent.mm.R;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class r0 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f142578d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f142579e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f142580f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ JSONArray f142581g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ JSONArray f142582h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ JSONObject f142583i;

    public r0(t0 t0Var, JSONObject jSONObject, JSONObject jSONObject2, JSONArray jSONArray, JSONArray jSONArray2, JSONObject jSONObject3) {
        this.f142578d = t0Var;
        this.f142579e = jSONObject;
        this.f142580f = jSONObject2;
        this.f142581g = jSONArray;
        this.f142582h = jSONArray2;
        this.f142583i = jSONObject3;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        if (itemId == 1201) {
            com.tencent.mm.vfs.w6.f(rg0.j1.u().e() + "music/cover/");
            t0 t0Var = this.f142578d;
            t0Var.getActivity().finish();
            co.a.makeText(t0Var.getActivity(), R.string.f46326sn, 0).show();
            return;
        }
        if (itemId != 1202) {
            return;
        }
        String str = "music_mv_info_" + qp4.m1.d("yyyy-MM-dd_HH_mm_ss", System.currentTimeMillis() / 1000) + ".json";
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("songInfoText", this.f142579e);
            jSONObject.put("mvHeadInfoText", this.f142580f);
            jSONObject.put("mvTrackInfoText", this.f142581g);
            jSONObject.put("mvRefObjInfoText", this.f142582h);
            jSONObject.put("cgiInfo", this.f142583i);
        } finally {
            qr.b1 b1Var = (qr.b1) bv4.n0.c(qr.b1.class);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            byte[] bytes = string.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            ((l80.h) b1Var).Fa(str, bytes, true);
        }
    }
}
