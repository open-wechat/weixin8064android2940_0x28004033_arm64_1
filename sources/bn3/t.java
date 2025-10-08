package bn3;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.jsapi.address.AddressSelectorContract$SelectRequest;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.y2;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import ph5.n0;

/* loaded from: classes.dex */
public final class t extends cn3.c {

    /* renamed from: e */
    public static final t f17148e = new t();

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 y2Var) throws JSONException {
        int i16;
        y2 msg = y2Var;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        String str = (String) msg.f247333a.get("current");
        String str2 = "";
        if (str == null) {
            str = "";
        }
        ArrayList arrayList = new ArrayList();
        if (str.length() > 0) {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            for (int i17 = 0; i17 < length; i17++) {
                String string = jSONArray.getString(i17);
                if (string == null) {
                    string = "";
                }
                arrayList.add(string);
            }
        }
        try {
            Object obj = msg.f247333a.get("mode");
            String str3 = obj instanceof String ? (String) obj : null;
            if (str3 != null) {
                str2 = str3;
            }
            String str4 = "showAddressPickerView current: %s, mode: " + str2;
            Object[] objArr = new Object[1];
            try {
                objArr[0] = n0.e0(arrayList, ",", null, null, 0, null, null, 62, null);
                m2.j("MicroMsg.JsApiShowAddressPickerView", str4, objArr);
                HashMap map = new HashMap();
                w31.f fVar = (w31.f) bv4.n0.c(w31.f.class);
                Context context = env.f247396a;
                w31.c cVarA = w31.c.f388741e.a(str2);
                if (cVarA == null) {
                    cVarA = w31.c.f388744h;
                }
                i16 = 0;
                msg = y2Var;
                try {
                    ((w31.l) fVar).da(context, new AddressSelectorContract$SelectRequest(cVarA, arrayList, false), new r(map, env, msg), new s(map, env, msg));
                    return true;
                } catch (Exception e16) {
                    e = e16;
                    m2.n("MicroMsg.JsApiShowAddressPickerView", e, "showAddressPickerView exception", new Object[i16]);
                    HashMap map2 = new HashMap();
                    map2.put("retCode", 1);
                    env.f247399d.c(msg.f247558c, "showAddressPickerView:fail", map2);
                    return true;
                }
            } catch (Exception e17) {
                e = e17;
                i16 = 0;
                msg = y2Var;
            }
        } catch (Exception e18) {
            e = e18;
            i16 = 0;
        }
    }

    @Override // gj4.q2
    public String c() {
        return w31.x.NAME;
    }
}
