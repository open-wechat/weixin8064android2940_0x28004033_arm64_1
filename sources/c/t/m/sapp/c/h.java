package c.t.m.sapp.c;

import android.content.Context;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class h implements Runnable {

    /* renamed from: a */
    public Context f18886a;

    /* renamed from: b */
    public List<a> f18887b;

    /* renamed from: c */
    public boolean f18888c = false;

    /* renamed from: d */
    public List<a> f18889d = null;

    /* renamed from: e */
    public c f18890e;

    /* renamed from: f */
    public boolean f18891f;

    public h(Context context, List<a> list, boolean z16) {
        this.f18887b = null;
        this.f18890e = null;
        this.f18886a = context;
        this.f18891f = z16;
        ArrayList arrayList = new ArrayList();
        this.f18887b = arrayList;
        arrayList.addAll(list);
        this.f18890e = new c(this.f18886a);
    }

    public final boolean a(String str) throws JSONException {
        String strC = q.c(l.a(str, "sE0zy%DVqLnXA$hmNZ8NBwcg7FDrvi!q"));
        if (strC == null) {
            return false;
        }
        this.f18889d = q.d(strC);
        List<a> listD = q.d(q.c(this.f18886a, "__bad_dex_info___sapp", "preference_default_sapp"));
        boolean zA = !listD.isEmpty() ? k.a(listD, this.f18889d) : false;
        boolean zA2 = a(this.f18887b, this.f18889d);
        List<a> listD2 = q.d(q.c(this.f18886a, "__SP_UPDATE_TencentLoc_COMP_INFO__sapp_", "preference_default_sapp"));
        boolean zA3 = !listD2.isEmpty() ? k.a(listD2, this.f18889d) : false;
        e.a(this.f18886a).a("DRG", "need and samebad:" + zA2 + "," + zA);
        if (zA2 || zA || zA3) {
            return false;
        }
        e.a(this.f18886a).a("DRG", "to download:".concat(strC));
        this.f18890e.b(this.f18889d);
        return true;
    }

    public final boolean b() {
        return System.currentTimeMillis() - q.a(this.f18886a, "__last_check_update_time___sapp", (Long) 0L).longValue() > 3600000;
    }

    public final boolean c() throws JSONException, InterruptedException {
        byte[] bytes;
        String strA = a();
        if (strA != null && (bytes = strA.getBytes()) != null) {
            new HashMap();
            int i16 = 0;
            while (true) {
                int i17 = i16 + 1;
                if (i16 >= 3) {
                    break;
                }
                byte[] bArrA = o.a("https://lhp.map.qq.com?desc_c", bytes);
                if (bArrA != null) {
                    String str = new String(bArrA);
                    e.a(this.f18886a).a("DRG", "response suc,try:" + i17);
                    return a(str);
                }
                q.a(10000L);
                i16 = i17;
            }
        }
        return false;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException, InterruptedException {
        boolean zB = b();
        e.a(this.f18886a).a("DRG", "t:" + zB + ",i:" + this.f18891f);
        c();
        q.b(this.f18886a, "__last_check_update_time___sapp", Long.valueOf(System.currentTimeMillis()));
        e.a(this.f18886a).d();
    }

    public final boolean a(List<a> list, List<a> list2) {
        boolean z16;
        boolean z17 = true;
        for (a aVar : list) {
            Iterator<a> it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z16 = false;
                    break;
                }
                a next = it.next();
                if (!next.f18849c.contains(ShareConstants.DEX_SUFFIX)) {
                    next.f18849c += ShareConstants.DEX_SUFFIX;
                }
                if (aVar.f18849c.equals(next.f18849c) && aVar.f18850d == next.f18850d && aVar.f18851e.equals(next.f18851e)) {
                    z16 = true;
                    break;
                }
            }
            if (!z16) {
                z17 = false;
            }
        }
        return z17;
    }

    public final String a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = this.f18886a.getFilesDir().getAbsolutePath() + File.separator + q.f18908b;
        try {
            jSONObject.put("appkey", q.k(this.f18886a));
            jSONObject.put("appversion", q.b(this.f18886a));
            jSONObject.put("imei", q.g(this.f18886a));
            jSONObject.put("coverSDKver", g.f18882a);
            jSONObject.put("model", q.e() + "_" + q.f());
            jSONObject.put("APILevel", q.b());
            JSONArray jSONArray = new JSONArray();
            List<a> list = this.f18887b;
            if (list != null) {
                for (a aVar : list) {
                    if (aVar != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("compId", aVar.f18847a);
                        jSONObject2.put("compVer", aVar.f18848b);
                        jSONObject2.put("size", aVar.f18850d);
                        jSONObject2.put("md5", q.a(new File(str, aVar.f18849c)));
                        jSONArray.put(jSONObject2);
                    }
                }
            }
            jSONObject.put("compList", jSONArray);
            String string = jSONObject.toString();
            e.a(this.f18886a).a("DRG", "req:" + string);
            return l.b(string, "sE0zy%DVqLnXA$hmNZ8NBwcg7FDrvi!q");
        } catch (Exception e16) {
            e.a(this.f18886a).a("DRG", "reqDerror:" + e16.toString());
            return null;
        }
    }
}
