package com.tencent.mm.app;

import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class MMBugReportContents {

    /* renamed from: a, reason: collision with root package name */
    public static final String f50572a = "java_crash";

    /* renamed from: b, reason: collision with root package name */
    public static final String f50573b = "native_crash";

    /* renamed from: c, reason: collision with root package name */
    public static final String f50574c = "anr";

    /* renamed from: d, reason: collision with root package name */
    public static String f50575d = "";

    /* renamed from: e, reason: collision with root package name */
    public static final c3 f50576e = new c3(null, "bug.type", false, false, null, null, null);

    /* renamed from: f, reason: collision with root package name */
    public static final c3 f50577f;

    /* renamed from: g, reason: collision with root package name */
    public static final i3 f50578g;

    /* renamed from: h, reason: collision with root package name */
    public static final e3 f50579h;

    /* renamed from: i, reason: collision with root package name */
    public static final j3 f50580i;

    /* renamed from: j, reason: collision with root package name */
    public static final b3 f50581j;

    /* renamed from: k, reason: collision with root package name */
    public static final g3 f50582k;

    /* renamed from: l, reason: collision with root package name */
    public static final f3 f50583l;

    /* renamed from: m, reason: collision with root package name */
    public static final h3 f50584m;

    static {
        c3 c3Var = new c3(null, "previous", false, false, null, null, null);
        c3Var.e(Boolean.FALSE);
        f50577f = c3Var;
        f50578g = new i3();
        f50579h = new e3();
        f50580i = new j3();
        f50581j = new b3();
        f50582k = new g3();
        f50583l = new f3();
        f50584m = new h3();
    }

    private static native void A_PSEUDO_NATIVE_METHOD_THAT_MAKES_JAVAC_KEEP_ALL_UNUSED_PRIVATE_FIELDS();

    public static String a(boolean z16, boolean z17) {
        JSONObject jSONObject = new JSONObject();
        f50576e.b(jSONObject, z16, z17);
        f50577f.b(jSONObject, z16, z17);
        f50578g.b(jSONObject, z16, z17);
        f50579h.b(jSONObject, z16, z17);
        f50580i.b(jSONObject, z16, z17);
        f50581j.b(jSONObject, z16, z17);
        f50582k.b(jSONObject, z16, z17);
        f50583l.b(jSONObject, z16, z17);
        f50584m.b(jSONObject, z16, z17);
        return jSONObject.toString();
    }
}
