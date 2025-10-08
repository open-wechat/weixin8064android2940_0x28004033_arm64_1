package n03;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class g {

    /* renamed from: g */
    public static final e f307927g = new e(null);

    /* renamed from: h */
    public static final wk5.t f307928h = new wk5.t("^\\d{6,20}_[a-zA-Z0-9]+@pay$");

    /* renamed from: i */
    public static final String f307929i = "HceRegistChecker";

    /* renamed from: a */
    public final JSONObject f307930a;

    /* renamed from: b */
    public final String f307931b;

    /* renamed from: c */
    public final v f307932c;

    /* renamed from: d */
    public final List f307933d;

    /* renamed from: e */
    public final String f307934e;

    /* renamed from: f */
    public final f f307935f;

    public g(JSONObject registerOption, String uin, v walletType) {
        kotlin.jvm.internal.o.g(registerOption, "registerOption");
        kotlin.jvm.internal.o.g(uin, "uin");
        kotlin.jvm.internal.o.g(walletType, "walletType");
        this.f307930a = registerOption;
        this.f307931b = uin;
        this.f307932c = walletType;
        this.f307933d = new ArrayList();
        this.f307934e = "HceRegisterationManager";
        StringBuilder sb6 = new StringBuilder();
        sb6.append(uin);
        sb6.append('_');
        String strOptString = registerOption.optString("storeAppId");
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        sb6.append(strOptString);
        this.f307935f = new f(registerOption, sb6.toString());
    }

    public final JSONArray a() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = this.f307933d.iterator();
        while (it.hasNext()) {
            List list = ((f) it.next()).f307918a;
            if (list != null) {
                linkedHashSet.addAll(list);
            }
        }
        String str = "get all registeredAids=" + linkedHashSet + ", registeringAids=" + b();
        String str2 = this.f307934e;
        m2.j(str2, str, null);
        linkedHashSet.addAll(b());
        m2.j(str2, "registeringAids allAids=" + linkedHashSet, null);
        return new JSONArray((Collection) linkedHashSet);
    }

    public final List b() throws JSONException {
        JSONArray jSONArrayOptJSONArray = this.f307930a.optJSONArray("aidList");
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        for (int i16 = 0; i16 < length; i16++) {
            String string = jSONArrayOptJSONArray.getString(i16);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String upperCase = string.toUpperCase(Locale.ROOT);
            kotlin.jvm.internal.o.f(upperCase, "toUpperCase(...)");
            arrayList.add(upperCase);
        }
        return arrayList;
    }
}
