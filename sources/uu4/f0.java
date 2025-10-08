package uu4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.smiley.d1;
import com.tencent.mm.storage.y2;
import ht4.q0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes10.dex */
public class f0 extends q0 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f376125d;

    public f0() {
        LinkedList linkedList = new LinkedList();
        this.f376125d = linkedList;
        String str = (String) j1.u().d().m(y2.USERINFO_RECENT_SMILEY_STRING, "");
        try {
            synchronized (linkedList) {
                linkedList.clear();
                JSONArray jSONArray = new JSONArray(str);
                for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                    e0 e0Var = new e0();
                    JSONObject jSONObject = jSONArray.getJSONObject(i16);
                    e0Var.f376122a = jSONObject.optString("key", "");
                    e0Var.f376123b = jSONObject.optInt("use_count", 0);
                    e0Var.f376124c = jSONObject.optLong("last_time", 0L);
                    this.f376125d.add(e0Var);
                }
            }
        } catch (JSONException unused) {
            m2.s("SmileyUsageInfoStorage", "data error clear all", null);
            j1.u().d().x(y2.USERINFO_RECENT_SMILEY_STRING, null);
            this.f376125d.clear();
        }
    }

    public List e0() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f376125d) {
            Iterator it = this.f376125d.iterator();
            while (it.hasNext()) {
                e0 e0Var = (e0) it.next();
                if (d1.b().a(e0Var.f376122a)) {
                    arrayList.add(e0Var);
                }
            }
        }
        return arrayList;
    }
}
