package vb4;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.xeffect.effect.VLogEffectJNI;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kb4.g;
import kotlin.jvm.internal.o;
import oh5.l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c1;
import ph5.v;
import qa5.c;
import qa5.d;
import qa5.e;
import ra5.p;

/* loaded from: classes12.dex */
public final class b {

    /* renamed from: a */
    public static final b f380871a = new b();

    /* renamed from: b */
    public static final String f380872b = vj0.b.e() + "imageEnhancementSceneFilterSettings.json";

    /* renamed from: c */
    public static final HashMap f380873c = new HashMap();

    /* renamed from: d */
    public static final HashMap f380874d = new HashMap();

    /* renamed from: e */
    public static final float f380875e = 0.45f;

    /* renamed from: f */
    public static final float f380876f = 0.1f;

    /* renamed from: g */
    public static final float f380877g = 0.1f;

    /* renamed from: h */
    public static final float f380878h = 0.2f;

    /* renamed from: i */
    public static final float f380879i = 0.4f;

    /* renamed from: j */
    public static final float[] f380880j;

    static {
        c1.j(new l(c.SkinSmooth, 0), new l(c.EyeBright, 1), new l(c.SkinBright, 2), new l(c.EyeMorph, 3), new l(c.FaceMorph, 4));
        f380880j = new float[]{0.45f, 0.4f, 0.2f, 0.1f, 0.1f};
    }

    public final void a() {
        boolean z16 = r4.H("FINDER_CONFIG_USER_KEY").getInt("USERINFO_FINDER_SHOW_IMAGE_ENHANCEMENT_SETTING_INT_SYNC", 0) == 1;
        String str = f380872b;
        if (z16) {
            d();
            HashMap infoMap = f380874d;
            o.g(infoMap, "infoMap");
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry entry : infoMap.entrySet()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, ((Number) entry.getKey()).intValue());
                List<e> filtersInfo = (List) entry.getValue();
                o.g(filtersInfo, "filtersInfo");
                JSONArray jSONArray2 = new JSONArray();
                for (e info : filtersInfo) {
                    o.g(info, "info");
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("type", info.f334096a.ordinal());
                    jSONObject2.put("filterWeight", Float.valueOf(info.f334097b));
                    jSONObject2.put("filterPath", info.f334098c);
                    jSONObject2.put("builtinLutFilterType", info.f334099d.ordinal());
                    JSONArray jSONArray3 = new JSONArray();
                    float[] filterWeights = info.f334100e;
                    o.f(filterWeights, "filterWeights");
                    for (float f16 : filterWeights) {
                        jSONArray3.put(Float.valueOf(f16));
                    }
                    jSONObject2.put("filterWeights", jSONArray3);
                    jSONArray2.put(jSONObject2);
                }
                jSONObject.put("filters", jSONArray2);
                jSONArray.put(jSONObject);
            }
            String string = jSONArray.toString();
            o.f(string, "toString(...)");
            byte[] bytes = string.getBytes(wk5.c.f393260a);
            o.f(bytes, "getBytes(...)");
            w6.T(str, bytes, 0, bytes.length);
        }
        String strN = w6.N(str);
        g gVar = g.f288272a;
        o.d(strN);
        kb4.a aVar = g.f288276e;
        if (aVar == null || aVar.a() <= 0) {
            return;
        }
        p pVar = aVar.f288262a;
        if (pVar != null) {
            VLogEffectJNI.INSTANCE.setConfigJson$renderlib_release(pVar.f343886c, strN);
        }
        m2.j("MicroMsg.LocalEffectManager", "setImageEnhancementSceneFilterSettingsByJson:".concat(strN), null);
        m2.j("MicroMsg.LocalEffectManager", "setImageEnhancementSceneFilterSettingsByJson, ret:true, effectId:" + aVar.a(), null);
    }

    public final String b(int i16) {
        Context context = a3.f181960a;
        if (i16 == 0) {
            String string = context.getString(R.string.k7j);
            o.f(string, "getString(...)");
            return string;
        }
        if (i16 == 1) {
            String string2 = context.getString(R.string.k7i);
            o.f(string2, "getString(...)");
            return string2;
        }
        if (i16 == 2) {
            String string3 = context.getString(R.string.k7f);
            o.f(string3, "getString(...)");
            return string3;
        }
        if (i16 == 3) {
            String string4 = context.getString(R.string.k7k);
            o.f(string4, "getString(...)");
            return string4;
        }
        if (i16 == 4) {
            String string5 = context.getString(R.string.k7e);
            o.f(string5, "getString(...)");
            return string5;
        }
        if (i16 == 5) {
            String string6 = context.getString(R.string.k7m);
            o.f(string6, "getString(...)");
            return string6;
        }
        if (i16 == 6) {
            String string7 = context.getString(R.string.k7o);
            o.f(string7, "getString(...)");
            return string7;
        }
        if (i16 == 7) {
            String string8 = context.getString(R.string.k7n);
            o.f(string8, "getString(...)");
            return string8;
        }
        if (i16 == 8) {
            String string9 = context.getString(R.string.k7c);
            o.f(string9, "getString(...)");
            return string9;
        }
        if (i16 == 9) {
            String string10 = context.getString(R.string.k7g);
            o.f(string10, "getString(...)");
            return string10;
        }
        if (i16 == 10) {
            String string11 = context.getString(R.string.k7l);
            o.f(string11, "getString(...)");
            return string11;
        }
        if (i16 == 11) {
            String string12 = context.getString(R.string.k7d);
            o.f(string12, "getString(...)");
            return string12;
        }
        if (i16 != 12) {
            return "Unknown type";
        }
        String string13 = context.getString(R.string.k7h);
        o.f(string13, "getString(...)");
        return string13;
    }

    public final HashMap c(JSONArray json) throws JSONException {
        d dVar;
        qa5.b bVar;
        o.g(json, "json");
        HashMap map = new HashMap();
        int length = json.length();
        int i16 = 0;
        int i17 = 0;
        while (i17 < length) {
            JSONObject jSONObject = json.getJSONObject(i17);
            int iOptInt = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, -1);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("filters");
            if (iOptInt >= 0 && jSONArrayOptJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                int length2 = jSONArrayOptJSONArray.length();
                int i18 = i16;
                while (i18 < length2) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i18);
                    o.f(jSONObject2, "getJSONObject(...)");
                    e eVar = new e();
                    int iOptInt2 = jSONObject2.optInt("type", i16);
                    d[] dVarArrValues = d.values();
                    int length3 = dVarArrValues.length;
                    int i19 = i16;
                    while (true) {
                        if (i19 >= length3) {
                            dVar = d.Unknown;
                            break;
                        }
                        dVar = dVarArrValues[i19];
                        if (dVar.ordinal() == iOptInt2) {
                            break;
                        }
                        i19++;
                    }
                    eVar.f334096a = dVar;
                    eVar.f334097b = (float) jSONObject2.optDouble("filterWeight", 0.0d);
                    eVar.f334098c = jSONObject2.optString("filterPath");
                    int iOptInt3 = jSONObject2.optInt("builtinLutFilterType", 0);
                    qa5.b[] bVarArrValues = qa5.b.values();
                    int length4 = bVarArrValues.length;
                    int i26 = 0;
                    while (true) {
                        if (i26 >= length4) {
                            bVar = qa5.b.Unknown;
                            break;
                        }
                        bVar = bVarArrValues[i26];
                        if (bVar.ordinal() == iOptInt3) {
                            break;
                        }
                        i26++;
                    }
                    eVar.f334099d = bVar;
                    JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("filterWeights");
                    if (jSONArrayOptJSONArray2 != null) {
                        eVar.f334100e = new float[jSONArrayOptJSONArray2.length()];
                        int length5 = jSONArrayOptJSONArray2.length();
                        for (int i27 = 0; i27 < length5; i27++) {
                            eVar.f334100e[i27] = (float) jSONArrayOptJSONArray2.getDouble(i27);
                        }
                    }
                    arrayList.add(eVar);
                    i18++;
                    i16 = 0;
                }
                map.put(Integer.valueOf(iOptInt), arrayList);
            }
            i17++;
            i16 = 0;
        }
        return map;
    }

    public final void d() {
        Object next;
        List list = (List) f380874d.get(1);
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((e) next).f334096a == d.FACE_BEAUTY) {
                        break;
                    }
                }
            }
            e eVar = (e) next;
            if (eVar != null) {
                float[] filterWeights = eVar.f334100e;
                int length = filterWeights.length;
                float[] fArr = f380880j;
                if (length == fArr.length) {
                    o.f(filterWeights, "filterWeights");
                    v.l(filterWeights, fArr, 0, 0, 0, 14, null);
                } else {
                    float[] fArr2 = new float[fArr.length];
                    eVar.f334100e = fArr2;
                    v.l(fArr, fArr2, 0, 0, 0, 14, null);
                }
            }
        }
        m2.j("MicroMsg.ImageEnhancementFilterSettingLogic", "loadFaceBeautySettings, skinSmooth:" + f380875e + ", skinBright:" + f380878h + ", faceMorph:" + f380877g + ", eyeBright:" + f380879i + ", eyeMorph:" + f380876f, null);
    }
}
