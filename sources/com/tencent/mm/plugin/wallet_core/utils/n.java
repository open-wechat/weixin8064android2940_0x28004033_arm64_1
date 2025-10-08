package com.tencent.mm.plugin.wallet_core.utils;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.cq3;
import wq4.kt3;

/* loaded from: classes10.dex */
public class n {

    /* renamed from: a */
    public String f170909a;

    /* renamed from: b */
    public kt3 f170910b;

    /* renamed from: c */
    public kt3 f170911c;

    /* renamed from: d */
    public int f170912d;

    /* renamed from: e */
    public int f170913e;

    /* renamed from: f */
    public String f170914f;

    /* renamed from: g */
    public int f170915g;

    public static n a(JSONObject jSONObject) {
        if (jSONObject == null) {
            m2.s("MicroMsg.InterceptWin", "createFromJSONObject() jsonObject == null", null);
            return null;
        }
        n nVar = new n();
        nVar.f170909a = jSONObject.optString("wording");
        try {
            nVar.f170910b = com.tencent.mm.wallet_core.model.f0.a(jSONObject.getJSONObject("left_button"));
            nVar.f170911c = com.tencent.mm.wallet_core.model.f0.a(jSONObject.getJSONObject("right_button"));
            nVar.f170912d = jSONObject.optInt("win_type");
            nVar.f170913e = jSONObject.optInt("show_type");
            nVar.f170914f = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            nVar.f170915g = jSONObject.optInt("icon_type");
            return nVar;
        } catch (JSONException e16) {
            m2.e("MicroMsg.InterceptWin", "createFromJSONObject() Exception:%s", e16.getMessage());
            return null;
        }
    }

    public static n b(cq3 cq3Var) {
        if (cq3Var == null) {
            return null;
        }
        n nVar = new n();
        nVar.f170909a = cq3Var.f396665d;
        nVar.f170910b = cq3Var.f396666e;
        nVar.f170911c = cq3Var.f396667f;
        nVar.f170912d = cq3Var.f396668g;
        nVar.f170913e = cq3Var.f396669h;
        nVar.f170914f = cq3Var.f396670i;
        nVar.f170915g = cq3Var.f396671m;
        return nVar;
    }
}
