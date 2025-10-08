package com.tencent.mm.feature.lite;

import android.graphics.Bitmap;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class s implements d30.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONArray f63313a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JSONArray f63314b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.lite.s f63315c;

    public s(i iVar, JSONArray jSONArray, JSONArray jSONArray2, com.tencent.mm.plugin.lite.s sVar) {
        this.f63313a = jSONArray;
        this.f63314b = jSONArray2;
        this.f63315c = sVar;
    }

    @Override // d30.l0
    public void a(String str, Bitmap bitmap, String str2) throws JSONException {
        JSONArray jSONArray = this.f63314b;
        JSONArray jSONArray2 = this.f63313a;
        if (x8.K0(str)) {
            return;
        }
        try {
            int length = jSONArray2.length();
            for (int i16 = 0; i16 < length; i16++) {
                if (str.equals(jSONArray2.optString(i16))) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i16);
                    if (jSONObjectOptJSONObject == null) {
                        return;
                    }
                    if (x8.K0(str2)) {
                        jSONObjectOptJSONObject.put("state", "fail");
                    } else {
                        jSONObjectOptJSONObject.put("state", oa.b.SUCCESS);
                        jSONObjectOptJSONObject.put(ConstantsKinda.INTENT_LITEAPP_PATH, w6.i(str2, false));
                    }
                    HashMap map = new HashMap();
                    map.put("preloadImages", jSONArray);
                    this.f63315c.d(map);
                }
            }
        } catch (JSONException e16) {
            m2.n("MicroMsg.LiteAppFeatureService", e16, "", new Object[0]);
        }
    }
}
