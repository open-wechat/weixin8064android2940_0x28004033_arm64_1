package com.tencent.mm.plugin.voip.ui;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.plugin.xlabeffect.XEffectConfig;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes13.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final c0 f166900d = new c0();

    public c0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        ArrayList arrayList = new ArrayList();
        try {
            JSONObject jSONObject = new JSONObject(j1.u().d().v(y2.USERINFO_VOIP_FACEBEAUTY_CUSTOM_STRING, ""));
            Iterator<String> itKeys = jSONObject.keys();
            kotlin.jvm.internal.o.f(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                kotlin.jvm.internal.o.d(next);
                try {
                } catch (Exception e16) {
                    m2.m("safeGetInt", "", e16);
                }
                int i16 = jSONObject.has(next) ? jSONObject.getInt(next) : 0;
                arrayList.add(new a(next, i16));
            }
        } catch (Exception unused) {
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new a(ProviderConstants.API_COLNAME_FEATURE_VERSION, nd4.b0.h()));
            XEffectConfig xEffectConfigM = nd4.b0.m();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("skinSmooth", xEffectConfigM.f178383g);
            jSONObject2.put("faceMorph", xEffectConfigM.f178385i);
            jSONObject2.put("skinBright", xEffectConfigM.f178386m);
            jSONObject2.put("eyeBright", xEffectConfigM.f178387n);
            jSONObject2.put("rosy", xEffectConfigM.f178388o);
            jSONObject2.put("eyePouch", xEffectConfigM.f178389p);
            jSONObject2.put("smileFolds", xEffectConfigM.f178390q);
            jSONObject2.put("sharpen", xEffectConfigM.f178391r);
            jSONObject2.put("teethBright", xEffectConfigM.f178392s);
            jSONObject2.put("smallHead", xEffectConfigM.f178393t);
            jSONObject2.put("cheekBone", xEffectConfigM.f178394u);
            jSONObject2.put("lowerJawbone", xEffectConfigM.f178395v);
            jSONObject2.put("wingOfNose", xEffectConfigM.f178396w);
            jSONObject2.put("chinShort", xEffectConfigM.f178397x);
            jSONObject2.put("chinLong", xEffectConfigM.f178398y);
            jSONObject2.put("hairLineHigh", xEffectConfigM.f178399z);
            jSONObject2.put("hairLineLow", xEffectConfigM.A);
            jSONObject2.put("bigEye", xEffectConfigM.B);
            jSONObject2.put("boySlim", xEffectConfigM.C);
            jSONObject2.put("girlSlim", xEffectConfigM.D);
            jSONObject2.put("mouthMorph", xEffectConfigM.E);
            jSONObject2.put("zhaiLian", xEffectConfigM.F);
            jSONObject2.put("contour", xEffectConfigM.G);
            jSONObject2.put("filterRate", xEffectConfigM.H);
            Iterator<String> itKeys2 = jSONObject2.keys();
            kotlin.jvm.internal.o.f(itKeys2, "keys(...)");
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                kotlin.jvm.internal.o.d(next2);
                try {
                } catch (Exception e17) {
                    m2.m("safeGetInt", "", e17);
                }
                int i17 = jSONObject2.has(next2) ? jSONObject2.getInt(next2) : 0;
                arrayList.add(new a(next2, i17));
            }
        }
        return arrayList;
    }
}
