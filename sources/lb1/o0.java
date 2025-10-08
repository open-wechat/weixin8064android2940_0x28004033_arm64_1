package lb1;

import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class o0 {

    /* renamed from: a, reason: collision with root package name */
    public static final o0 f297233a = new o0();

    /* renamed from: b, reason: collision with root package name */
    public static final r4 f297234b = r4.H("MicroMsg.PhoneItemsManager");

    public final void a(PhoneItem phoneItem) throws JSONException {
        kotlin.jvm.internal.o.g(phoneItem, "phoneItem");
        ArrayList arrayList = (ArrayList) b();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PhoneItem) it.next()).f82310o = false;
        }
        if (arrayList.contains(phoneItem)) {
            arrayList.set(arrayList.indexOf(phoneItem), phoneItem);
        } else {
            arrayList.add(phoneItem);
        }
        d(arrayList);
    }

    public final List b() throws JSONException {
        JSONArray jSONArray;
        try {
            jSONArray = new JSONArray(f297234b.getString("PhoneItemsManager#PhoneItems", "{}"));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PhoneItemsManager", "e:%s", e16);
            jSONArray = null;
        }
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                m0 m0Var = PhoneItem.f82301q;
                String string = jSONArray.getString(i16);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                PhoneItem phoneItemA = m0Var.a(string);
                if (phoneItemA != null) {
                    arrayList.add(phoneItemA);
                }
            }
        }
        String.valueOf(jSONArray);
        return arrayList;
    }

    public final List c(List list, List list2) {
        boolean z16;
        if (list == null) {
            return null;
        }
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                PhoneItem phoneItem = (PhoneItem) it.next();
                if (phoneItem.f82310o) {
                    Iterator it5 = list.iterator();
                    while (it5.hasNext()) {
                        PhoneItem phoneItem2 = (PhoneItem) it5.next();
                        if (kotlin.jvm.internal.o.b(phoneItem.f82302d, phoneItem2.f82302d)) {
                            phoneItem2.f82310o = true;
                            z16 = true;
                            break;
                        }
                    }
                }
            }
            z16 = false;
        } else {
            z16 = false;
        }
        if (!z16 && list.size() >= 1) {
            ((PhoneItem) list.get(0)).f82310o = true;
        }
        return list;
    }

    public final void d(List list) throws JSONException {
        if (list == null) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PhoneItem phoneItem = (PhoneItem) it.next();
            phoneItem.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mobile", phoneItem.f82302d);
            jSONObject.put("show_mobile", phoneItem.f82303e);
            jSONObject.put("need_auth", phoneItem.f82307i);
            jSONObject.put("allow_send_sms", phoneItem.f82308m);
            jSONObject.put("encryptedData", phoneItem.f82304f);
            jSONObject.put("iv", phoneItem.f82305g);
            jSONObject.put("cloud_id", phoneItem.f82306h);
            jSONObject.put("is_wechat", phoneItem.f82309n);
            jSONObject.put("is_check", phoneItem.f82310o);
            jSONObject.put("data", phoneItem.f82311p);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            jSONArray.put(string);
        }
        String string2 = jSONArray.toString();
        r4 r4Var = f297234b;
        r4Var.putString("PhoneItemsManager#PhoneItems", string2);
        r4Var.getClass();
        jSONArray.toString();
    }

    public final void e(PhoneItem phoneItem) throws JSONException {
        List listB = b();
        if (phoneItem != null) {
            ArrayList arrayList = (ArrayList) listB;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((PhoneItem) it.next()).f82310o = false;
            }
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                PhoneItem phoneItem2 = (PhoneItem) it5.next();
                if (kotlin.jvm.internal.o.b(phoneItem.f82302d, phoneItem2.f82302d)) {
                    phoneItem2.f82310o = true;
                }
            }
        }
        d(listB);
    }
}
