package com.tencent.mm.plugin.appbrand.jsapi.picker;

import java.util.HashMap;
import org.json.JSONArray;

/* loaded from: classes14.dex */
public class v implements ke1.t {

    /* renamed from: a */
    public final /* synthetic */ x f77874a;

    public v(x xVar) {
        this.f77874a = xVar;
    }

    @Override // ke1.t
    public void a(boolean z16, Object obj) {
        int[] iArr = (int[]) obj;
        x xVar = this.f77874a;
        xVar.f288792d.h();
        if (!z16) {
            xVar.d("fail cancel", null);
            return;
        }
        if (iArr == null || iArr.length <= 0) {
            xVar.d("fail error result", null);
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (int i16 : iArr) {
            jSONArray.put(i16);
        }
        HashMap map = new HashMap(1);
        map.put("current", jSONArray);
        xVar.d("ok", map);
    }
}
