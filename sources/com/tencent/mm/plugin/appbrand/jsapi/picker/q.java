package com.tencent.mm.plugin.appbrand.jsapi.picker;

import java.util.HashMap;
import org.json.JSONArray;

/* loaded from: classes14.dex */
public class q implements ke1.t {

    /* renamed from: a */
    public final /* synthetic */ s f77869a;

    public q(s sVar) {
        this.f77869a = sVar;
    }

    @Override // ke1.t
    public void a(boolean z16, Object obj) {
        int[] iArr = (int[]) obj;
        s sVar = this.f77869a;
        sVar.f288792d.h();
        if (!z16) {
            sVar.d("fail cancel", null);
            return;
        }
        if (iArr == null || iArr.length <= 0) {
            sVar.d("fail error result", null);
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (int i16 : iArr) {
            jSONArray.put(i16);
        }
        HashMap map = new HashMap(1);
        map.put("current", jSONArray);
        sVar.d("ok", map);
    }
}
