package h21;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class q {

    /* renamed from: r, reason: collision with root package name */
    public static final q f258314r = new p();

    /* renamed from: s, reason: collision with root package name */
    public static final JSONObject f258315s = new JSONObject();

    /* renamed from: a, reason: collision with root package name */
    public final String f258316a;

    /* renamed from: b, reason: collision with root package name */
    public final String f258317b;

    /* renamed from: c, reason: collision with root package name */
    public final String f258318c;

    /* renamed from: d, reason: collision with root package name */
    public final String f258319d;

    /* renamed from: e, reason: collision with root package name */
    public final String f258320e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f258321f;

    /* renamed from: g, reason: collision with root package name */
    public final String f258322g;

    /* renamed from: h, reason: collision with root package name */
    public final String f258323h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f258324i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f258325j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f258326k;

    /* renamed from: l, reason: collision with root package name */
    public final String f258327l;

    /* renamed from: m, reason: collision with root package name */
    public final String f258328m;

    /* renamed from: n, reason: collision with root package name */
    public final String f258329n;

    /* renamed from: o, reason: collision with root package name */
    public final k f258330o;

    /* renamed from: p, reason: collision with root package name */
    public final String f258331p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f258332q;

    public q(b bVar) {
        this.f258316a = null;
        this.f258317b = null;
        this.f258318c = "default";
        this.f258319d = "#000000";
        this.f258320e = null;
        this.f258321f = false;
        this.f258322g = null;
        this.f258323h = null;
        this.f258324i = false;
        this.f258325j = false;
        this.f258326k = false;
        this.f258327l = null;
        this.f258328m = null;
        this.f258330o = new k();
        this.f258331p = null;
        this.f258332q = false;
        this.f258329n = "";
    }

    public q(JSONObject jSONObject, q qVar, boolean z16) {
        qVar = qVar == null ? f258314r : qVar;
        JSONObject jSONObject2 = f258315s;
        jSONObject = jSONObject == null ? jSONObject2 : jSONObject;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("window");
        jSONObjectOptJSONObject = jSONObjectOptJSONObject == null ? jSONObject2 : jSONObjectOptJSONObject;
        this.f258316a = jSONObjectOptJSONObject.optString("navigationBarTitleText", qVar.f258316a);
        this.f258317b = jSONObjectOptJSONObject.optString("navigationBarTextStyle", qVar.f258317b);
        this.f258318c = z16 ? "custom" : jSONObjectOptJSONObject.optString("navigationStyle", qVar.f258318c);
        this.f258319d = jSONObjectOptJSONObject.optString("navigationBarBackgroundColor", qVar.f258319d);
        this.f258322g = jSONObjectOptJSONObject.optString("backgroundColor", qVar.f258322g);
        this.f258323h = jSONObjectOptJSONObject.optString("backgroundColorContent", qVar.f258323h);
        this.f258325j = jSONObjectOptJSONObject.optBoolean("enablePullDownRefresh", qVar.f258325j);
        this.f258327l = jSONObjectOptJSONObject.optString("backgroundTextStyle", qVar.f258327l);
        this.f258324i = jSONObjectOptJSONObject.optBoolean("enableFullScreen", qVar.f258324i);
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("navigationBarRightButton");
        jSONObject2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2 : jSONObject2;
        this.f258326k = jSONObjectOptJSONObject.optBoolean("disableSwipeBack", qVar.f258326k);
        this.f258321f = jSONObject2.optBoolean("hide", qVar.f258321f);
        this.f258320e = jSONObject2.optString("customButtonIconData", qVar.f258320e);
        this.f258328m = jSONObjectOptJSONObject.optString("pageOrientation", qVar.f258328m);
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("singlePage");
        jSONObjectOptJSONObject3 = jSONObjectOptJSONObject3 == null ? jSONObject.optJSONObject("singlePage") : jSONObjectOptJSONObject3;
        k kVar = new k();
        if (jSONObjectOptJSONObject3 != null) {
            kVar.f258224a = jSONObjectOptJSONObject3.optString("navigationBarFit", null);
            kVar.f258225b = jSONObjectOptJSONObject3.optString("navigationBarBackgroundColor", "");
            kVar.f258226c = jSONObjectOptJSONObject3.optDouble("navigationBarBackgroundAlpha", -1.0d);
            kVar.f258227d = jSONObjectOptJSONObject3.optString("navigationBarTextStyle", "");
            kVar.f258228e = jSONObjectOptJSONObject3.optString("navigationBarTitleText", "");
        }
        this.f258330o = kVar;
        jSONObjectOptJSONObject.optBoolean("resizable", false);
        this.f258331p = jSONObjectOptJSONObject.optString("visualEffectInBackground", qVar.f258331p);
        this.f258329n = jSONObjectOptJSONObject.optString("renderer", "");
        this.f258332q = jSONObjectOptJSONObject.optBoolean("homeButton", qVar.f258332q);
    }
}
