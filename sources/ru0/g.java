package ru0;

import com.google.android.gms.wearable.WearableStatusCodes;
import com.tencent.map.geolocation.sapp.internal.TencentExtraKeys;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.modelgeo.Addr;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes10.dex */
public class g implements u0, o20.f {

    /* renamed from: i */
    public static g f349573i;

    /* renamed from: d */
    public o20.h f349574d = null;

    /* renamed from: e */
    public final CopyOnWriteArrayList f349575e = new CopyOnWriteArrayList();

    /* renamed from: f */
    public final HashMap f349576f = new HashMap();

    /* renamed from: g */
    public final m6 f349577g = new m6(1, "addr_worker", 1);

    /* renamed from: h */
    public boolean f349578h = true;

    static {
        w9.a(R.string.fy3);
    }

    public final void a(Addr addr) {
        o20.h hVar = this.f349574d;
        if (hVar == null) {
            return;
        }
        if (addr == null) {
            addr = new Addr();
        }
        Object obj = hVar.f316080f;
        if (obj == null) {
            obj = new Object();
        }
        addr.f66789w = obj;
        addr.f66786t = (float) hVar.f316075a;
        addr.f66787u = (float) hVar.f316076b;
        HashMap map = this.f349576f;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) map.get(hVar.toString());
        if (copyOnWriteArrayList != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                if (weakReference != null && weakReference.get() != null) {
                    ((o20.e) weakReference.get()).onLocationAddr(addr);
                }
            }
        }
        map.remove(this.f349574d.toString());
        map.size();
        this.f349574d = null;
        d();
        if (this.f349574d != null || this.f349575e.size() <= 0) {
            return;
        }
        j1.d().s(com.tencent.mm.plugin.appbrand.jsapi.appdownload.t.CTRL_INDEX, this);
        j1.d().s(WearableStatusCodes.ASSET_UNAVAILABLE, this);
    }

    public boolean b(o20.h hVar, o20.e eVar) {
        boolean z16;
        Object obj;
        Object obj2 = hVar.f316080f;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f349575e;
        if (obj2 != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                o20.h hVar2 = (o20.h) it.next();
                if (hVar2 != null && (obj = hVar2.f316080f) != null && obj.equals(obj2)) {
                    copyOnWriteArrayList.remove(hVar2);
                    break;
                }
            }
        }
        HashMap map = this.f349576f;
        CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) map.get(hVar.toString());
        if (copyOnWriteArrayList2 == null) {
            copyOnWriteArrayList2 = new CopyOnWriteArrayList();
        }
        Iterator it5 = copyOnWriteArrayList2.iterator();
        while (true) {
            if (!it5.hasNext()) {
                z16 = false;
                break;
            }
            WeakReference weakReference = (WeakReference) it5.next();
            if (weakReference != null && weakReference.get() != null && ((o20.e) weakReference.get()).equals(eVar)) {
                z16 = true;
                break;
            }
        }
        if (!z16) {
            copyOnWriteArrayList2.add(new WeakReference(eVar));
        }
        map.put(hVar.toString(), copyOnWriteArrayList2);
        Iterator it6 = copyOnWriteArrayList.iterator();
        while (it6.hasNext()) {
            if (((o20.h) it6.next()).equals(hVar)) {
                d();
                return false;
            }
        }
        o20.h hVar3 = this.f349574d;
        if (hVar3 != null && hVar.equals(hVar3)) {
            return false;
        }
        copyOnWriteArrayList.add(hVar);
        m2.j("MicroMsg.LocationAddr", "push task size %d listeners %d", Integer.valueOf(copyOnWriteArrayList.size()), Integer.valueOf(map.size()));
        while (copyOnWriteArrayList.size() > 30) {
            m2.j("MicroMsg.LocationAddr", "force remove task", null);
            o20.h hVar4 = (o20.h) copyOnWriteArrayList.remove(0);
            if (hVar4 != null) {
                map.remove(hVar4.toString());
            }
        }
        d();
        return true;
    }

    public boolean c(o20.e eVar) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        HashMap map = this.f349576f;
        for (String str : map.keySet()) {
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) map.get(str);
            if (copyOnWriteArrayList != null) {
                Iterator it = copyOnWriteArrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    WeakReference weakReference = (WeakReference) it.next();
                    if (weakReference != null && weakReference.get() != null && ((o20.e) weakReference.get()).equals(eVar)) {
                        copyOnWriteArrayList.remove(weakReference);
                        break;
                    }
                }
            }
            map.put(str, copyOnWriteArrayList);
            if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() == 0) {
                linkedList2.add(str);
            }
        }
        Iterator it5 = linkedList2.iterator();
        while (it5.hasNext()) {
            map.remove((String) it5.next());
        }
        CopyOnWriteArrayList copyOnWriteArrayList2 = this.f349575e;
        Iterator it6 = copyOnWriteArrayList2.iterator();
        while (it6.hasNext()) {
            o20.h hVar = (o20.h) it6.next();
            CopyOnWriteArrayList copyOnWriteArrayList3 = (CopyOnWriteArrayList) map.get(hVar.toString());
            if (copyOnWriteArrayList3 == null || copyOnWriteArrayList3.size() == 0) {
                linkedList.add(hVar);
                map.remove(hVar.toString());
            }
        }
        Iterator it7 = linkedList.iterator();
        while (it7.hasNext()) {
            copyOnWriteArrayList2.remove((o20.h) it7.next());
        }
        m2.j("MicroMsg.LocationAddr", "remove taskLists %d listeners size %d", Integer.valueOf(copyOnWriteArrayList2.size()), Integer.valueOf(map.size()));
        return true;
    }

    public final void d() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if (this.f349574d != null || (copyOnWriteArrayList = this.f349575e) == null || copyOnWriteArrayList.size() <= 0) {
            return;
        }
        this.f349574d = (o20.h) copyOnWriteArrayList.remove(0);
        j1.d().a(com.tencent.mm.plugin.appbrand.jsapi.appdownload.t.CTRL_INDEX, this);
        j1.d().a(WearableStatusCodes.ASSET_UNAVAILABLE, this);
        if (!this.f349574d.f316081g) {
            j1.d().g(new q(this.f349574d));
            return;
        }
        s1 s1VarD = j1.d();
        o20.h hVar = this.f349574d;
        s1VarD.g(new r(hVar.f316075a, hVar.f316076b, hVar.f316077c));
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws JSONException {
        String str2;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        Addr addr = null;
        try {
            if (n1Var.getType() == 4005) {
                r rVar = (r) n1Var;
                if (!x8.K0(rVar.f349632f)) {
                    Addr addr2 = new Addr();
                    JSONObject jSONObject = new JSONObject(rVar.f349632f);
                    addr2.f66785s = jSONObject.optString("request_id");
                    JSONObject jSONObject2 = jSONObject.getJSONObject("result");
                    JSONObject jSONObjectOptJSONObject3 = jSONObject2.optJSONObject("address_component");
                    if (jSONObjectOptJSONObject3 != null) {
                        addr2.f66774e = jSONObjectOptJSONObject3.optString(TencentExtraKeys.LOCATION_KEY_NATION);
                        addr2.f66775f = jSONObjectOptJSONObject3.optString("province", jSONObjectOptJSONObject3.optString("ad_level_1"));
                        addr2.f66776g = jSONObjectOptJSONObject3.optString("city", jSONObjectOptJSONObject3.optString("ad_level_2"));
                        addr2.f66778i = jSONObjectOptJSONObject3.optString("district");
                        addr2.f66779m = "";
                        addr2.f66780n = jSONObjectOptJSONObject3.optString("street");
                        addr2.f66781o = jSONObjectOptJSONObject3.optString("street_number");
                    }
                    JSONObject jSONObjectOptJSONObject4 = jSONObject2.optJSONObject("formatted_addresses");
                    if (jSONObjectOptJSONObject4 != null) {
                        addr2.f66773d = jSONObjectOptJSONObject4.optString("recommend");
                        addr2.f66783q = jSONObjectOptJSONObject4.optString("rough");
                    } else {
                        JSONObject jSONObjectOptJSONObject5 = jSONObject2.optJSONObject("address_component");
                        if (jSONObjectOptJSONObject5 != null) {
                            String strOptString = jSONObjectOptJSONObject5.optString("street_number");
                            addr2.f66773d = strOptString;
                            if (x8.K0(strOptString)) {
                                addr2.f66773d = jSONObjectOptJSONObject5.optString("street");
                            }
                            if (x8.K0(addr2.f66773d)) {
                                addr2.f66773d = jSONObjectOptJSONObject5.optString("ad_level_3");
                            }
                            if (x8.K0(addr2.f66773d)) {
                                addr2.f66773d = jSONObjectOptJSONObject5.optString("ad_level_2");
                            }
                            if (x8.K0(addr2.f66773d)) {
                                addr2.f66773d = jSONObjectOptJSONObject5.optString("ad_level_1");
                            }
                        }
                    }
                    if (!x8.K0(addr2.f66781o)) {
                        addr2.f66780n = "";
                    }
                    JSONObject jSONObjectOptJSONObject6 = jSONObject2.optJSONObject("address_reference");
                    if (jSONObjectOptJSONObject6 != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject6.optJSONObject("town")) != null) {
                        addr2.f66782p = jSONObjectOptJSONObject2.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                        addr2.f66788v = jSONObjectOptJSONObject2.optString(d4.COL_ID);
                    }
                    if (x8.K0(addr2.f66788v) && (jSONObjectOptJSONObject = jSONObject2.optJSONObject("ad_info")) != null) {
                        addr2.f66788v = jSONObjectOptJSONObject.optString("adcode");
                    }
                    JSONObject jSONObjectOptJSONObject7 = jSONObject2.optJSONObject("ad_info");
                    if (jSONObjectOptJSONObject7 != null) {
                        addr2.A = jSONObjectOptJSONObject7.optString("nation_code");
                    }
                    addr = addr2;
                }
            } else if (n1Var.getType() == 655) {
                q qVar = (q) n1Var;
                if (!x8.K0(qVar.f349629f)) {
                    Addr addr3 = new Addr();
                    JSONObject jSONObject3 = new JSONObject(qVar.f349629f);
                    addr3.f66785s = jSONObject3.optString("request_id");
                    JSONArray jSONArray = jSONObject3.getJSONArray("results");
                    JSONObject jSONObject4 = jSONArray.getJSONObject(1);
                    addr3.f66773d = jSONObject4.getString("address_name");
                    addr3.f66790x = jSONObject4.getString("address_name_id");
                    JSONObject jSONObject5 = jSONArray.getJSONObject(0);
                    addr3.f66775f = jSONObject5.getString("p");
                    addr3.f66791y = jSONObject5.getString("city_code");
                    addr3.f66776g = jSONObject5.getString("c");
                    addr3.f66778i = jSONObject5.getString("d");
                    addr3.f66792z = jSONObject5.getString("adcode");
                    addr3.f66779m = "";
                    addr3.f66780n = "";
                    addr3.f66781o = "";
                    for (int i18 = 0; i18 < jSONArray.length(); i18++) {
                        try {
                            JSONObject jSONObject6 = jSONArray.getJSONObject(i18);
                            String string = jSONObject6.getString("dtype");
                            if ("ST".equals(string)) {
                                addr3.f66780n = jSONObject6.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                            } else if ("ST_NO".equals(string)) {
                                addr3.f66781o = jSONObject6.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                            }
                            if ("FORMAT_ADDRESS".equals(string)) {
                                addr3.f66783q = jSONObject6.getString("rough_address_name");
                            }
                        } catch (Exception unused) {
                        }
                    }
                    if (!x8.K0(addr3.f66781o)) {
                        addr3.f66780n = "";
                    }
                    addr = addr3;
                }
            }
        } catch (Exception unused2) {
        }
        if (addr == null || (str2 = addr.f66773d) == null || str2.equals("")) {
            this.f349577g.a(new f(this));
        } else {
            a(addr);
        }
    }
}
