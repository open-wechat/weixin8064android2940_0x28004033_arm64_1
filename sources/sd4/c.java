package sd4;

import com.tencent.mm.plugin.voip.model.d0;
import com.tencent.mm.plugin.voip.model.i2;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import lc0.w;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import vd4.p1;
import yc4.v;

/* loaded from: classes12.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public static w f354942b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f354943c;

    /* renamed from: a, reason: collision with root package name */
    public static final c f354941a = new c();

    /* renamed from: d, reason: collision with root package name */
    public static JSONArray f354944d = new JSONArray();

    public static void a(c cVar, int i16, String str, int i17, Object obj) throws JSONException {
        Boolean boolValueOf;
        yc4.a aVar;
        pd4.a aVar2;
        cVar.getClass();
        try {
            JSONArray jSONArray = f354944d;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("action", i16);
            i2 i2VarFa = v.fa();
            if (i2VarFa == null || (aVar = i2VarFa.f166575b) == null) {
                boolValueOf = null;
            } else {
                p1 p1Var = ((d0) aVar).f166323f;
                boolValueOf = Boolean.valueOf((p1Var == null || (aVar2 = p1Var.f381089c) == null) ? false : ((rd4.a) aVar2).f344459a);
            }
            jSONObject.put("isFront", boolValueOf);
            jSONObject.put("timeStamp", System.currentTimeMillis());
            JSONArray jSONArrayPut = jSONArray.put(jSONObject);
            o.f(jSONArrayPut, "put(...)");
            f354944d = jSONArrayPut;
        } catch (Exception e16) {
            m2.e("MicroMsg.VirtualBackgroundFilter", "recordAction fail: " + e16.getLocalizedMessage(), null);
        }
    }

    public final void b(w mode) throws JSONException {
        o.g(mode, "mode");
        m2.j("MicroMsg.VirtualBackgroundFilter", "setSegmentBgBlur: " + mode, null);
        a(this, 1, null, 2, null);
        f354942b = mode;
    }
}
