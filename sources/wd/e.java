package wd;

import com.tencent.mm.sdk.platformtools.m2;
import eo.r0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.json.JSONObject;
import ph5.n0;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f390558a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public String f390559b;

    public e(i iVar) {
    }

    public final String a() {
        String str = this.f390559b;
        if (str == null || str.length() == 0) {
            try {
                HashMap map = this.f390558a;
                ArrayList arrayList = new ArrayList(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    String str2 = (String) entry.getKey();
                    Object value = entry.getValue();
                    arrayList.add(value instanceof JSONObject ? str2 + '=' + r0.a(value.toString()) : str2 + '=' + value);
                }
                this.f390559b = n0.e0(arrayList, "&", null, null, 0, null, null, 62, null);
            } catch (Exception e16) {
                m2.e("Luggage.ExptMapping", "reportValue::get exception:" + e16, null);
            }
        }
        String str3 = this.f390559b;
        return str3 == null ? "" : str3;
    }
}
