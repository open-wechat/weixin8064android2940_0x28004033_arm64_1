package vb2;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f380805a = new c();

    public final ArrayList a(String str) throws JSONException {
        JSONArray jSONArray;
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            m2.e("Finder.FinderLiveFrameSetLayoutParam", "paramJson is empty", null);
            return arrayList;
        }
        m2.j("Finder.FinderLiveFrameSetLayoutParam", "parseFrameSetParam:%s", str);
        try {
            jSONArray = new JSONArray(str);
        } catch (Exception e16) {
            m2.n("Finder.FinderLiveFrameSetLayoutParam", e16, "parseFrameSetParam", new Object[0]);
        }
        if (jSONArray.length() == 0) {
            return arrayList;
        }
        int length = jSONArray.length();
        for (int i16 = 0; i16 < length; i16++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i16);
            d dVar = new d();
            dVar.f380806a = jSONObject.getString(d4.COL_ID);
            dVar.f380807b = jSONObject.getString("parentId");
            dVar.f380808c = jSONObject.optInt("portrait", 0) == 1;
            dVar.f380809d = jSONObject.optInt("landscape", 0) == 1;
            dVar.f380810e = jSONObject.optInt("clearScreen", 0) == 1;
            dVar.f380811f = (int) Math.pow(2.0d, jSONObject.optInt("bit", 0));
            dVar.f380812g = is4.a.b(a3.f181960a, jSONObject.optInt("marginTop", 0));
            dVar.f380813h = is4.a.b(a3.f181960a, jSONObject.optInt("marginLeft", 0));
            dVar.f380814i = is4.a.b(a3.f181960a, jSONObject.optInt("marginRight", 0));
            dVar.f380815j = is4.a.b(a3.f181960a, jSONObject.optInt("marginBottom", 0));
            int iOptInt = jSONObject.optInt("width", 0);
            int iOptInt2 = jSONObject.optInt("height", 0);
            if (iOptInt >= 0) {
                dVar.f380816k = is4.a.b(a3.f181960a, iOptInt);
            } else {
                dVar.f380816k = iOptInt;
            }
            if (iOptInt2 >= 0) {
                dVar.f380817l = is4.a.b(a3.f181960a, iOptInt2);
            } else {
                dVar.f380817l = iOptInt2;
            }
            dVar.f380818m = jSONObject.optInt("alignParentTop", 0) == 1;
            dVar.f380819n = jSONObject.optInt("alignParentLeft", 0) == 1;
            dVar.f380820o = jSONObject.optInt("alignParentRight", 0) == 1;
            dVar.f380821p = jSONObject.optInt("alignParentBottom", 0) == 1;
            dVar.f380822q = jSONObject.optInt("alignParentStart", 0) == 1;
            dVar.f380823r = jSONObject.optInt("alignParentEnd", 0) == 1;
            dVar.f380824s = jSONObject.optInt("centerInParent", 0) == 1;
            dVar.f380825t = jSONObject.optInt("centerHorizontal", 0) == 1;
            dVar.f380826u = jSONObject.optInt("centerVertical", 0) == 1;
            jSONObject.optInt("alignWithParentIfMissing", 0);
            String strOptString = jSONObject.optString("alignTop");
            o.f(strOptString, "optString(...)");
            dVar.f380827v = strOptString;
            String strOptString2 = jSONObject.optString("alignBottom");
            o.f(strOptString2, "optString(...)");
            dVar.f380828w = strOptString2;
            String strOptString3 = jSONObject.optString("alignLeft");
            o.f(strOptString3, "optString(...)");
            dVar.f380829x = strOptString3;
            String strOptString4 = jSONObject.optString("alignRight");
            o.f(strOptString4, "optString(...)");
            dVar.f380830y = strOptString4;
            String strOptString5 = jSONObject.optString("below");
            o.f(strOptString5, "optString(...)");
            dVar.f380831z = strOptString5;
            String strOptString6 = jSONObject.optString("above");
            o.f(strOptString6, "optString(...)");
            dVar.A = strOptString6;
            String strOptString7 = jSONObject.optString("toLeftOf");
            o.f(strOptString7, "optString(...)");
            dVar.B = strOptString7;
            String strOptString8 = jSONObject.optString("toRightOf");
            o.f(strOptString8, "optString(...)");
            dVar.C = strOptString8;
            String strOptString9 = jSONObject.optString("toStartOf");
            o.f(strOptString9, "optString(...)");
            dVar.D = strOptString9;
            String strOptString10 = jSONObject.optString("toEndOf");
            o.f(strOptString10, "optString(...)");
            dVar.E = strOptString10;
            arrayList.add(dVar);
        }
        return arrayList;
    }
}
