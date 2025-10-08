package com.tencent.mm.plugin.performance.watchdogs;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class n0 {

    /* renamed from: a */
    public static final n0 f144298a = new n0();

    /* renamed from: b */
    public static final String f144299b = t0.a() + "_native_heap_top";

    /* renamed from: c */
    public static final String f144300c = t0.a() + "_timestamp";

    public final void a() throws JSONException {
        r4 r4Var = s0.f144321b;
        String str = f144299b;
        long jP = r4Var.p(str, -1L);
        long jP2 = r4Var.p(f144300c, 0L);
        if (jP > 2147483648L) {
            m2.j("MicroMsg.NativeOOMMonitor", "report top native heap last process " + jP, null);
            yh.i0 i0Var = yh.k0.f436737a;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("time", jP2);
            i0Var.a(new yh.j0(302, null, 0, 0, 0L, jP, 0L, 0, null, 0, null, 0, null, 0L, 0L, 0L, null, null, 0, 0, 0, 0, 0, 0L, null, null, yh.l0.b(jSONObject), 0, 0, null, null, 0, 0, -67108898, 1, null));
            r4Var.x(str, -1);
        }
    }
}
