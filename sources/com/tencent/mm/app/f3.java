package com.tencent.mm.app;

import com.google.android.gms.measurement.AppMeasurement;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class f3 extends d3 {

    /* renamed from: k, reason: collision with root package name */
    public final c3 f50738k;

    /* renamed from: l, reason: collision with root package name */
    public final c3 f50739l;

    /* renamed from: m, reason: collision with root package name */
    public final c3 f50740m;

    /* renamed from: n, reason: collision with root package name */
    public final c3 f50741n;

    /* renamed from: o, reason: collision with root package name */
    public final c3 f50742o;

    /* renamed from: p, reason: collision with root package name */
    public final c3 f50743p;

    /* renamed from: q, reason: collision with root package name */
    public final c3 f50744q;

    /* renamed from: r, reason: collision with root package name */
    public final c3 f50745r;

    /* renamed from: s, reason: collision with root package name */
    public final c3 f50746s;

    /* renamed from: t, reason: collision with root package name */
    public final c3 f50747t;

    /* renamed from: u, reason: collision with root package name */
    public final c3 f50748u;

    /* renamed from: v, reason: collision with root package name */
    public final c3 f50749v;

    public f3() {
        super(AppMeasurement.CRASH_ORIGIN);
        this.f50738k = new c3(this.f50694j, "crash_time", false, true, null, null, null);
        this.f50739l = new c3(this.f50694j, "crash_url", false, true, null, null, null);
        this.f50740m = new c3(this.f50694j, "hook_extra", false, true, null, null, null);
        c3 c3Var = new c3(this.f50694j, "patchid", false, false, null, null, null);
        c3Var.e(MMCrashReportContents.f50588b);
        this.f50741n = c3Var;
        this.f50742o = new c3(this.f50694j, "signal", false, false, null, null, null);
        this.f50743p = new c3(this.f50694j, "native_backtrace", false, false, null, new f3$$a(), null);
        this.f50744q = new c3(this.f50694j, "java_backtrace", false, false, null, new f3$$b(), null);
        this.f50745r = new c3(null, null, false, false, null, null, null);
        this.f50746s = new c3(null, null, false, false, null, null, null);
        this.f50747t = new c3(null, null, false, false, null, null, null);
        this.f50748u = new c3(null, null, false, false, null, null, null);
        this.f50749v = new c3(this.f50694j, "flutter_backtrace", false, false, null, new b() { // from class: com.tencent.mm.app.f3$$c
            @Override // com.tencent.mm.app.a
            public final void a(Object obj, Object obj2, String str) throws JSONException {
                JSONObject jSONObject = (JSONObject) obj2;
                f3 f3Var = this.f50750a;
                f3Var.getClass();
                String str2 = (String) ((c3) obj).c(true);
                if (str2 == null) {
                    return;
                }
                try {
                    String str3 = (String) f3Var.f50745r.c(true);
                    if (str3 != null && !str3.isEmpty()) {
                        jSONObject.put("subHeader", str3);
                    }
                    String str4 = (String) f3Var.f50746s.c(true);
                    if (str4 != null && !str4.isEmpty()) {
                        jSONObject.put("plugin_name", str4);
                    }
                    Boolean bool = (Boolean) f3Var.f50747t.c(true);
                    if (bool != null) {
                        jSONObject.put("kill_self", bool);
                    }
                    String str5 = (String) f3Var.f50748u.c(true);
                    if (str5 != null && !str5.isEmpty()) {
                        jSONObject.put("err_msg", str5);
                    }
                } catch (JSONException unused) {
                }
                try {
                    jSONObject.put("contents", JSONObject.wrap(str2.split("\n")));
                } catch (JSONException unused2) {
                }
            }
        }, null);
    }
}
