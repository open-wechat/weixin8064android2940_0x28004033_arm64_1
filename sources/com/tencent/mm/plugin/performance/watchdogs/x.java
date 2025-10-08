package com.tencent.mm.plugin.performance.watchdogs;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class x {
    public static final JSONArray a() {
        List listO6;
        yr.e eVar = (yr.e) bv4.n0.c(yr.e.class);
        if (eVar == null || (listO6 = eVar.o6()) == null) {
            return null;
        }
        ArrayList<yr.b> arrayList = new ArrayList();
        for (Object obj : listO6) {
            if (((yr.b) obj).a()) {
                arrayList.add(obj);
            }
        }
        try {
            if (arrayList.isEmpty()) {
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            for (yr.b bVar : arrayList) {
                JSONObject jSONObject = new JSONObject();
                jSONArray.put(jSONObject);
                jSONObject.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, bVar.getF61934d());
                jSONObject.put("size", bVar.getF61935e().size());
                for (String str : bVar.c()) {
                    JSONArray jSONArray2 = new JSONArray();
                    jSONArray2.put(str);
                    jSONObject.put("app", jSONArray2);
                }
            }
            return jSONArray;
        } catch (Throwable th6) {
            vi.j.d("MicroMsg.MemoryReportHelper", th6, "", new Object[0]);
            return null;
        }
    }
}
