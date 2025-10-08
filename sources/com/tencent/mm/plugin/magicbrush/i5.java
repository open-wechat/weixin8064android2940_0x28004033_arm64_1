package com.tencent.mm.plugin.magicbrush;

import android.content.Context;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@cv4.b
/* loaded from: classes8.dex */
public final class i5 extends bv4.w implements v3 {

    /* renamed from: d, reason: collision with root package name */
    public int f139288d;

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f139289e = new ConcurrentHashMap();

    public j23.i0 aa(String bizName) throws JSONException {
        ConcurrentHashMap concurrentHashMap;
        String str;
        String str2;
        j23.h0 h0Var;
        JSONObject jSONObject;
        JSONArray jSONArray;
        String str3;
        String str4;
        HashMap map;
        String str5;
        String str6;
        JSONObject jSONObject2;
        String str7;
        String str8;
        i5 i5Var = this;
        kotlin.jvm.internal.o.g(bizName, "bizName");
        Locale locale = Locale.ROOT;
        String lowerCase = bizName.toLowerCase(locale);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        if (i5Var.f139289e.get(lowerCase) != null) {
            Object obj = i5Var.f139289e.get(lowerCase);
            kotlin.jvm.internal.o.d(obj);
            return (j23.i0) obj;
        }
        String lowerCase2 = "MagicPermissionConfig".toLowerCase(locale);
        kotlin.jvm.internal.o.f(lowerCase2, "toLowerCase(...)");
        boolean zB = kotlin.jvm.internal.o.b(lowerCase, lowerCase2);
        j23.h0 h0Var2 = j23.i0.f276208i;
        if (zB) {
            i5Var.f139289e.put(lowerCase, h0Var2.a(new HashMap()));
        } else {
            ConcurrentHashMap concurrentHashMap2 = i5Var.f139289e;
            ((l6) ((i4) bv4.n0.c(i4.class))).getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MagicPermissionConfig", "getBizConfig biz:%s,module:%s,configName:%s", lowerCase, "magicbrush", "config");
            Locale locale2 = Locale.getDefault();
            kotlin.jvm.internal.o.f(locale2, "getDefault(...)");
            String lowerCase3 = lowerCase.toLowerCase(locale2);
            kotlin.jvm.internal.o.f(lowerCase3, "toLowerCase(...)");
            String str9 = "/magicbrush/" + lowerCase3 + "/config.json";
            bv4.m mVarC = bv4.n0.c(j4.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            com.tencent.mm.plugin.appbrand.appstorage.t1 t1VarB = j4.R8((j4) mVarC, "MagicPermissionConfig", null, 2, null).b();
            zc1.e0 e0Var = new zc1.e0();
            com.tencent.mm.plugin.appbrand.appstorage.i1 file = t1VarB.readFile("/magicbrush/config.json", e0Var);
            kotlin.jvm.internal.o.f(file, "readFile(...)");
            HashMap map2 = new HashMap();
            com.tencent.mm.plugin.appbrand.appstorage.i1 i1Var = com.tencent.mm.plugin.appbrand.appstorage.i1.OK;
            String str10 = "value";
            String str11 = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
            String str12 = "UTF_8";
            String str13 = "arrayOfByteBuffer(...)";
            if (file == i1Var) {
                byte[] bArrA = zc1.h.a((ByteBuffer) e0Var.f443487a);
                kotlin.jvm.internal.o.f(bArrA, "arrayOfByteBuffer(...)");
                concurrentHashMap = concurrentHashMap2;
                Charset UTF_8 = StandardCharsets.UTF_8;
                kotlin.jvm.internal.o.f(UTF_8, "UTF_8");
                h0Var = h0Var2;
                JSONObject jSONObject3 = new JSONObject(new String(bArrA, UTF_8));
                JSONArray jSONArrayNames = jSONObject3.names();
                int length = jSONArrayNames.length();
                int i16 = 0;
                while (i16 < length) {
                    int i17 = length;
                    String strOptString = jSONArrayNames.optString(i16);
                    JSONArray jSONArray2 = jSONArrayNames;
                    JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray(strOptString);
                    if (jSONArrayOptJSONArray != null) {
                        jSONObject2 = jSONObject3;
                        HashMap map3 = new HashMap();
                        str5 = str12;
                        int length2 = jSONArrayOptJSONArray.length();
                        str6 = str13;
                        int i18 = 0;
                        while (i18 < length2) {
                            int i19 = length2;
                            JSONObject jSONObject4 = jSONArrayOptJSONArray.getJSONObject(i18);
                            JSONArray jSONArray3 = jSONArrayOptJSONArray;
                            String strOptString2 = jSONObject4.optString(str11);
                            String strOptString3 = jSONObject4.optString(str10);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MagicPermissionConfig", "global bizName %s module %s name:%s,value:%s", lowerCase, strOptString, strOptString2, strOptString3);
                            kotlin.jvm.internal.o.d(strOptString2);
                            kotlin.jvm.internal.o.d(strOptString3);
                            map3.put(strOptString2, strOptString3);
                            i18++;
                            length2 = i19;
                            jSONArrayOptJSONArray = jSONArray3;
                            str10 = str10;
                            str11 = str11;
                        }
                        str7 = str10;
                        str8 = str11;
                        kotlin.jvm.internal.o.d(strOptString);
                        map2.put(strOptString, map3);
                    } else {
                        str5 = str12;
                        str6 = str13;
                        jSONObject2 = jSONObject3;
                        str7 = str10;
                        str8 = str11;
                    }
                    i16++;
                    length = i17;
                    jSONArrayNames = jSONArray2;
                    jSONObject3 = jSONObject2;
                    str12 = str5;
                    str13 = str6;
                    str10 = str7;
                    str11 = str8;
                }
                str = str12;
                str2 = str13;
            } else {
                concurrentHashMap = concurrentHashMap2;
                str = "UTF_8";
                str2 = "arrayOfByteBuffer(...)";
                h0Var = h0Var2;
            }
            String str14 = str10;
            String str15 = str11;
            com.tencent.mm.plugin.appbrand.appstorage.i1 file2 = t1VarB.readFile(str9, e0Var);
            kotlin.jvm.internal.o.f(file2, "readFile(...)");
            if (file2 == i1Var) {
                byte[] bArrA2 = zc1.h.a((ByteBuffer) e0Var.f443487a);
                kotlin.jvm.internal.o.f(bArrA2, str2);
                Charset charset = StandardCharsets.UTF_8;
                kotlin.jvm.internal.o.f(charset, str);
                JSONObject jSONObject5 = new JSONObject(new String(bArrA2, charset));
                JSONArray jSONArrayNames2 = jSONObject5.names();
                int length3 = jSONArrayNames2.length();
                int i26 = 0;
                while (i26 < length3) {
                    String strOptString4 = jSONArrayNames2.optString(i26);
                    JSONArray jSONArrayOptJSONArray2 = jSONObject5.optJSONArray(strOptString4);
                    if (jSONArrayOptJSONArray2 != null) {
                        HashMap map4 = new HashMap();
                        if ((!map2.isEmpty()) && (map = (HashMap) map2.get(strOptString4)) != null) {
                            map4 = map;
                        }
                        int length4 = jSONArrayOptJSONArray2.length();
                        int i27 = 0;
                        while (i27 < length4) {
                            JSONObject jSONObject6 = jSONArrayOptJSONArray2.getJSONObject(i27);
                            String strOptString5 = jSONObject6.optString(str15);
                            String strOptString6 = jSONObject6.optString(str14);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MagicPermissionConfig", "bizName %s, module %s, name:%s,value:%s", lowerCase, strOptString4, strOptString5, strOptString6);
                            kotlin.jvm.internal.o.d(strOptString5);
                            kotlin.jvm.internal.o.d(strOptString6);
                            map4.put(strOptString5, strOptString6);
                            i27++;
                            jSONObject5 = jSONObject5;
                            jSONArrayNames2 = jSONArrayNames2;
                        }
                        jSONObject = jSONObject5;
                        jSONArray = jSONArrayNames2;
                        str3 = str14;
                        str4 = str15;
                        kotlin.jvm.internal.o.d(strOptString4);
                        map2.put(strOptString4, map4);
                    } else {
                        jSONObject = jSONObject5;
                        jSONArray = jSONArrayNames2;
                        str3 = str14;
                        str4 = str15;
                    }
                    i26++;
                    str14 = str3;
                    str15 = str4;
                    jSONObject5 = jSONObject;
                    jSONArrayNames2 = jSONArray;
                }
            }
            concurrentHashMap.put(lowerCase, h0Var.a(map2));
            i5Var = this;
        }
        Object obj2 = i5Var.f139289e.get(lowerCase);
        kotlin.jvm.internal.o.d(obj2);
        return (j23.i0) obj2;
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.sdk.platformtools.m2.j("MagicBrushGlobalConfigFeatureService", "onAccountReleased", null);
        super.onAccountReleased(context);
        this.f139289e.clear();
    }
}
