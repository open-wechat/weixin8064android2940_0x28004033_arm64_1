package jh4;

import android.content.Context;
import android.os.Build;
import android.webkit.JavascriptInterface;
import bv4.n0;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import java.util.ArrayList;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import vn.w0;
import zc1.o0;

/* loaded from: classes6.dex */
public final class m extends a {

    /* renamed from: d, reason: collision with root package name */
    public static final oh5.g f280087d;

    /* renamed from: e, reason: collision with root package name */
    public static final String f280088e;

    static {
        new j(null);
        f280087d = oh5.h.a(i.f280082d);
        f280088e = vj0.b.D() + "jsengine/trace/";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(c context) {
        super("wxJsEngine", context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0117 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @android.webkit.JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void dump(java.lang.String r9, java.lang.String r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 300
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jh4.m.dump(java.lang.String, java.lang.String):void");
    }

    @JavascriptInterface
    public final int getLogLevel() {
        return m2.g();
    }

    @JavascriptInterface
    public final String getNetWorkType() throws JSONException {
        Context context = a3.f181960a;
        boolean zS = w4.s(context);
        String str = this.f280077c;
        if (!zS) {
            m2.j(str, "getNetworkType, not connected", null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("networkType", LiteAppCenter.FRAMEWORK_TYPE_NONE);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            return string;
        }
        c63.f fVar = (c63.f) n0.c(c63.f.class);
        Integer numValueOf = fVar != null ? Integer.valueOf(((d63.n) fVar).da(16)) : null;
        Integer num = (numValueOf != null && numValueOf.intValue() == 0) ? 0 : (numValueOf != null && numValueOf.intValue() == 1) ? 1 : 2;
        m2.j(str, "getNetworkType, type = " + w4.i(context) + ", simType = " + num, null);
        if (w4.o(context)) {
            m2.j(str, "getNetworkType, 2g", null);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("networkType", "2g");
            jSONObject2.put("simtype", num.intValue());
            String string2 = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            return string2;
        }
        if (w4.p(context)) {
            m2.j(str, "getNetworkType, 3g", null);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("networkType", "3g");
            jSONObject3.put("simtype", num.intValue());
            String string3 = jSONObject3.toString();
            kotlin.jvm.internal.o.f(string3, "toString(...)");
            return string3;
        }
        if (w4.q(context)) {
            m2.j(str, "getNetworkType, 4g", null);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("networkType", "4g");
            jSONObject4.put("simtype", num.intValue());
            String string4 = jSONObject4.toString();
            kotlin.jvm.internal.o.f(string4, "toString(...)");
            return string4;
        }
        if (w4.r(context)) {
            m2.j(str, "getNetworkType, 5g", null);
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("networkType", "5g");
            jSONObject5.put("simtype", num.intValue());
            String string5 = jSONObject5.toString();
            kotlin.jvm.internal.o.f(string5, "toString(...)");
            return string5;
        }
        if (!(w4.i(context) == 0)) {
            m2.s(str, "getNetworkType, unknown", null);
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("networkType", LiteAppCenter.FRAMEWORK_TYPE_NONE);
            String string6 = jSONObject6.toString();
            kotlin.jvm.internal.o.f(string6, "toString(...)");
            return string6;
        }
        m2.j(str, "getNetworkType, wifi", null);
        JSONObject jSONObject7 = new JSONObject();
        jSONObject7.put("networkType", "wifi");
        jSONObject7.put("simtype", num.intValue());
        String string7 = jSONObject7.toString();
        kotlin.jvm.internal.o.f(string7, "toString(...)");
        return string7;
    }

    @JavascriptInterface
    public final String getPlatform() {
        return Platform.ANDROID;
    }

    @JavascriptInterface
    public final String getSystemInfo() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("devicesType", 2);
        jSONObject.put("osVersion", Build.VERSION.SDK_INT);
        jSONObject.put("brand", Build.BRAND);
        jSONObject.put("model", w0.m());
        oh5.g gVar = e.f280079d;
        jSONObject.put("pixelRatio", Float.valueOf(((Number) ((oh5.n) e.f280079d).getValue()).floatValue()));
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    @JavascriptInterface
    public final void idkey(long j16, long j17, long j18) {
        if (j16 <= 0) {
            m2.e(this.f280077c, "idkey id can't be 0", null);
        } else {
            g0.INSTANCE.B(j16, j17, j18);
        }
    }

    @JavascriptInterface
    public final void idkeyList(String idkeyList) {
        kotlin.jvm.internal.o.g(idkeyList, "idkeyList");
        lf0.e eVar = new lf0.e(idkeyList);
        LinkedList linkedList = new LinkedList();
        int length = eVar.length();
        for (int i16 = 0; i16 < length; i16++) {
            lf0.e eVarA = eVar.a(i16);
            linkedList.add(new IDKey(eVarA.getLong(0), eVarA.getLong(1), eVarA.getLong(2)));
        }
        g0 g0Var = g0.INSTANCE;
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedList) {
            if (((IDKey) obj).GetID() > 0) {
                arrayList.add(obj);
            }
        }
        g0Var.j(new ArrayList(arrayList), false, false);
    }

    @JavascriptInterface
    public final void kv(int i16, String data) {
        kotlin.jvm.internal.o.g(data, "data");
        m2.j(this.f280077c, "kvStat id=" + i16 + ", data=" + data, null);
        g0.INSTANCE.kvStat(i16, data);
    }

    @JavascriptInterface
    public final void reportCgi(Number businessId, String reqJson, String callback) {
        kotlin.jvm.internal.o.g(businessId, "businessId");
        kotlin.jvm.internal.o.g(reqJson, "reqJson");
        kotlin.jvm.internal.o.g(callback, "callback");
        m2.j(this.f280077c, "reportCgi businessId=" + businessId, null);
        sl3.r.f357268a.a(businessId, reqJson, new k(this, callback), new l(this, callback));
    }

    @JavascriptInterface
    public final String userAgent() {
        String strA = o0.a(a3.f181960a, vk4.w.f384093f.a(), (vk4.w) ((oh5.n) f280087d).getValue());
        kotlin.jvm.internal.o.d(strA);
        return strA;
    }
}
