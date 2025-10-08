package com.tencent.mm.plugin.performance.watchdogs;

import c70.s2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class i implements s2 {

    /* renamed from: a, reason: collision with root package name */
    public final String f144248a;

    /* renamed from: b, reason: collision with root package name */
    public final long f144249b;

    /* renamed from: c, reason: collision with root package name */
    public final String f144250c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f144251d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f144252e;

    /* renamed from: f, reason: collision with root package name */
    public b f144253f;

    /* renamed from: g, reason: collision with root package name */
    public de5.c f144254g;

    /* renamed from: h, reason: collision with root package name */
    public b f144255h;

    /* renamed from: i, reason: collision with root package name */
    public de5.c f144256i;

    public i(String bizTag, long j16) {
        kotlin.jvm.internal.o.g(bizTag, "bizTag");
        this.f144248a = bizTag;
        this.f144249b = j16;
        this.f144250c = "MicroMsg.BizStat_" + bizTag;
        this.f144251d = oh5.h.a(c.f144228d);
        this.f144252e = oh5.h.a(new d(this));
    }

    public void a() {
        m2.j(this.f144250c, "stat start", null);
        if (this.f144253f != null) {
            m2.e(this.f144250c, "duplicated start!!!", null);
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (vs4.c.a()) {
                throw new RuntimeException("duplicated start!!!");
            }
            return;
        }
        this.f144253f = new b();
        this.f144254g = ((rd5.t0) rd5.t0.f344539d).d(new f(this), 1000L, 30000L);
        if (((Boolean) ((oh5.n) this.f144251d).getValue()).booleanValue()) {
            this.f144255h = new b();
            rd5.u0 u0Var = rd5.t0.f344539d;
            this.f144256i = ((rd5.t0) u0Var).d(new h(this), 1000L, TimeUnit.MINUTES.toMillis(1L));
        }
    }

    public void b() throws JSONException {
        String str = this.f144250c;
        m2.j(str, "stat stop", null);
        de5.c cVar = this.f144254g;
        if (cVar != null) {
            cVar.cancel(true);
        }
        this.f144254g = null;
        de5.c cVar2 = this.f144256i;
        if (cVar2 != null) {
            cVar2.cancel(true);
        }
        this.f144256i = null;
        if (((Boolean) ((oh5.n) this.f144252e).getValue()).booleanValue()) {
            b bVar = this.f144253f;
            if ((bVar != null ? bVar.f144203b : 0L) > 10) {
                yh.i0 i0Var = yh.k0.f436737a;
                long j16 = bVar != null ? (long) bVar.f144204c : 0L;
                b bVar2 = this.f144255h;
                int i16 = bVar2 != null ? (int) bVar2.f144204c : 0;
                String str2 = this.f144248a;
                JSONObject jSONObject = new JSONObject();
                b bVar3 = this.f144253f;
                if (bVar3 != null) {
                    jSONObject.put("rss-max", bVar3.f144205d);
                }
                b bVar4 = this.f144255h;
                if (bVar4 != null) {
                    jSONObject.put("pss-max", bVar4.f144205d);
                }
                yh.j0 j0Var = new yh.j0(3000, null, 0, 0, 0L, 0L, 0L, i16, null, 0, null, 0, null, j16, 0L, 0L, str2, null, 0, 0, 0, 0, 0, 0L, null, null, yh.l0.b(jSONObject), 0, 0, null, null, 0, 0, -67182722, 1, null);
                m2.j(str, "stat report " + j0Var, null);
                i0Var.a(j0Var);
            }
        }
        this.f144253f = null;
        this.f144255h = null;
    }
}
