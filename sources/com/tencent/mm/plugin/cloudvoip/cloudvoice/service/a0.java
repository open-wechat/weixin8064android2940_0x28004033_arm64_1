package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class a0 {

    /* renamed from: f, reason: collision with root package name */
    public de5.c f90423f;

    /* renamed from: c, reason: collision with root package name */
    public ArrayList f90420c = new ArrayList(10);

    /* renamed from: d, reason: collision with root package name */
    public long f90421d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f90422e = new ArrayList(2);

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f90418a = new ArrayList(10);

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f90419b = new ArrayList(10);

    public Map a() throws JSONException {
        HashMap map = new HashMap();
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        try {
            Iterator it = this.f90419b.iterator();
            while (it.hasNext()) {
                no1.c cVar = (no1.c) it.next();
                jSONArray.put(cVar.f312987b);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("openId", cVar.f312987b);
                jSONObject.put("memberId", cVar.f312986a);
                jSONObject.put("type", cVar.f312988c);
                jSONArray2.put(jSONObject);
            }
            map.put("openIdList", jSONArray);
            map.put("data", jSONArray2);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.OpenVoice.OpenVoiceMemberMgr", e16, "", new Object[0]);
        }
        return map;
    }

    public String b(int i16) {
        ArrayList arrayList = this.f90418a;
        if (arrayList == null) {
            return null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            no1.c cVar = (no1.c) it.next();
            if (cVar != null && i16 == cVar.f312986a) {
                return cVar.f312987b;
            }
        }
        return null;
    }
}
