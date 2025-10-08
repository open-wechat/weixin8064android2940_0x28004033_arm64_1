package ij4;

import android.webkit.JavascriptInterface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.n0;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public int f270533a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f270534b;

    /* renamed from: c, reason: collision with root package name */
    public float f270535c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f270536d;

    /* renamed from: f, reason: collision with root package name */
    public float f270538f;

    /* renamed from: i, reason: collision with root package name */
    public float f270541i;

    /* renamed from: j, reason: collision with root package name */
    public float f270542j;

    /* renamed from: k, reason: collision with root package name */
    public float f270543k;

    /* renamed from: m, reason: collision with root package name */
    public Integer f270545m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f270546n;

    /* renamed from: o, reason: collision with root package name */
    public Map f270547o;

    /* renamed from: e, reason: collision with root package name */
    public String f270537e = "";

    /* renamed from: g, reason: collision with root package name */
    public int f270539g = -1;

    /* renamed from: h, reason: collision with root package name */
    public int f270540h = -1;

    /* renamed from: l, reason: collision with root package name */
    public String f270544l = "";

    @JavascriptInterface
    public final String getEnv() throws JSONException {
        f0 f0Var;
        Set<Map.Entry> setEntrySet;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("immersiveMode", this.f270533a);
        jSONObject.put("normalTopInset", Float.valueOf(this.f270535c));
        jSONObject.put("childView", this.f270534b);
        int i16 = this.f270539g;
        if (i16 >= 0 && this.f270540h >= 0) {
            jSONObject.put("fontLevel", i16);
            jSONObject.put("fontScale", this.f270540h);
        }
        String str = this.f270537e;
        if (!(str == null || n0.K(str))) {
            jSONObject.put("extData", this.f270537e);
        }
        float f16 = this.f270538f;
        if (f16 > 0.0f) {
            jSONObject.put("heightPercent", Float.valueOf(f16));
        }
        jSONObject.put("isPreload", this.f270546n);
        jSONObject.put("maxHeight", Float.valueOf(this.f270542j));
        jSONObject.put("peekHeight", Float.valueOf(this.f270541i));
        jSONObject.put("currHeight", Float.valueOf(this.f270543k));
        if (!x8.K0(this.f270544l)) {
            jSONObject.put("jumperExtInfo", this.f270544l);
        }
        Integer num = this.f270545m;
        if (num != null) {
            jSONObject.put("bizSessionId", num);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Map map = this.f270547o;
            if (map == null || (setEntrySet = map.entrySet()) == null) {
                f0Var = null;
            } else {
                for (Map.Entry entry : setEntrySet) {
                    if (((CharSequence) entry.getKey()).length() > 0) {
                        jSONObject.put((String) entry.getKey(), entry.getValue());
                    }
                }
                f0Var = f0.f319900a;
            }
            Result.m311constructorimpl(f0Var);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        m2.j("MicroMsg.WebViewEnv", "getEnv ".concat(string), null);
        return string;
    }
}
