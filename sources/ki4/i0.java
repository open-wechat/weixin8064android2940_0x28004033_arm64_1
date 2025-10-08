package ki4;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import mh4.i2;
import org.json.JSONObject;
import sb0.a2;
import tb0.v0;

/* loaded from: classes.dex */
public final class i0 {

    /* renamed from: a, reason: collision with root package name */
    public final JSONObject f290399a;

    /* renamed from: b, reason: collision with root package name */
    public final String f290400b;

    /* renamed from: c, reason: collision with root package name */
    public final String f290401c;

    /* renamed from: d, reason: collision with root package name */
    public final String f290402d;

    /* renamed from: e, reason: collision with root package name */
    public final int f290403e;

    /* renamed from: f, reason: collision with root package name */
    public final int f290404f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f290405g = oh5.h.a(h0.f290398d);

    public i0() {
        this.f290400b = "";
        this.f290401c = "{\"chatbot\":1}";
        this.f290402d = "";
        this.f290403e = 197;
        this.f290404f = 53;
        String string = a3.f181960a.getString(R.string.nuz);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        ((a2) ((v0) n0.c(v0.class))).getClass();
        JSONObject jSONObjectD = i2.d("educationTab");
        oh5.f0 f0Var = null;
        m2.j("[FTSNativeGlobalTeach] FTSGlobalTeachWebConfig", "get educationTabConfig: " + jSONObjectD, null);
        this.f290399a = jSONObjectD;
        ((a2) ((v0) n0.c(v0.class))).getClass();
        JSONObject jSONObjectD2 = i2.d("aiSearch");
        jSONObjectD2 = jSONObjectD2.has("hotword") ? jSONObjectD2 : null;
        if (jSONObjectD2 != null) {
            m2.j("[FTSNativeGlobalTeach] FTSGlobalTeachWebConfig", "get aiSearchConfig: " + jSONObjectD2, null);
            String strOptString = jSONObjectD2.optString("hotword", string);
            kotlin.jvm.internal.o.f(strOptString, "optString(...)");
            this.f290400b = strOptString;
            String strOptString2 = jSONObjectD2.optString("extParams", "{\"chatbot\":1}");
            kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
            this.f290401c = strOptString2;
            String strOptString3 = jSONObjectD2.optString("navBarParams");
            kotlin.jvm.internal.o.f(strOptString3, "optString(...)");
            this.f290402d = strOptString3;
            this.f290403e = jSONObjectD2.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 197);
            this.f290404f = jSONObjectD2.optInt("businessType", 0);
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            this.f290400b = string;
        }
    }
}
