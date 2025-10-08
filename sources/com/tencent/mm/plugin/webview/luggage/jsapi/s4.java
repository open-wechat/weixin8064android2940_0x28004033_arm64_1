package com.tencent.mm.plugin.webview.luggage.jsapi;

import com.tencent.mm.R;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes6.dex */
public class s4 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONArray f172424d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z4 f172425e;

    public s4(z4 z4Var, JSONArray jSONArray) {
        this.f172425e = z4Var;
        this.f172424d = jSONArray;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) throws JSONException {
        z4 z4Var = this.f172425e;
        g4Var.h(1, z4Var.f172508f.getString(R.string.hr_), R.raw.icons_filled_share, z4Var.f172508f.getResources().getColor(R.color.f35342m));
        g4Var.h(2, z4Var.f172508f.getString(R.string.hra), R.raw.bottomsheet_icon_moment, 0);
        z4Var.f172509g.j(this.f172424d, g4Var, z4Var.f172508f);
    }
}
