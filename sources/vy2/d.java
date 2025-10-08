package vy2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public int f387178a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f387179b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f387180c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f387181d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f387182e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f387183f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f387184g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f387185h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f387186i = 0;

    /* renamed from: j, reason: collision with root package name */
    public int f387187j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f387188k = 0;

    /* renamed from: l, reason: collision with root package name */
    public int f387189l = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f387190m = 0;

    /* renamed from: n, reason: collision with root package name */
    public long f387191n = 0;

    /* renamed from: o, reason: collision with root package name */
    public String f387192o = "";

    /* renamed from: p, reason: collision with root package name */
    public int f387193p = 0;

    /* renamed from: q, reason: collision with root package name */
    public String f387194q = "";

    /* renamed from: r, reason: collision with root package name */
    public long f387195r = 0;

    /* renamed from: s, reason: collision with root package name */
    public long f387196s = 0;

    /* renamed from: t, reason: collision with root package name */
    public long f387197t = 0;

    /* renamed from: u, reason: collision with root package name */
    public long f387198u = 0;

    /* renamed from: v, reason: collision with root package name */
    public long f387199v = 0;

    /* renamed from: w, reason: collision with root package name */
    public String f387200w = "";

    /* renamed from: x, reason: collision with root package name */
    public String f387201x = "";

    /* renamed from: y, reason: collision with root package name */
    public String f387202y = "";

    /* renamed from: z, reason: collision with root package name */
    public long f387203z = 0;
    public long A = 0;
    public String B = "";
    public long C = 0;
    public int D = 0;
    public int E = 0;
    public int F = 0;
    public int G = 0;

    public void a() {
        m2.j("MicroMsg.IPCallReportHelper", "selfCancel", null);
        this.f387181d = 1;
        if (this.C != 0 || this.f387195r == 0) {
            return;
        }
        this.C = System.currentTimeMillis() - this.f387195r;
    }
}
