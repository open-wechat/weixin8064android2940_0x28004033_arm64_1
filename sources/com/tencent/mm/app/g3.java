package com.tencent.mm.app;

/* loaded from: classes11.dex */
public final class g3 extends d3 {

    /* renamed from: k, reason: collision with root package name */
    public final c3 f50782k;

    /* renamed from: l, reason: collision with root package name */
    public final c3 f50783l;

    /* renamed from: m, reason: collision with root package name */
    public final c3 f50784m;

    /* renamed from: n, reason: collision with root package name */
    public final c3 f50785n;

    /* renamed from: o, reason: collision with root package name */
    public final c3 f50786o;

    /* renamed from: p, reason: collision with root package name */
    public final c3 f50787p;

    /* renamed from: q, reason: collision with root package name */
    public final c3 f50788q;

    /* renamed from: r, reason: collision with root package name */
    public final c3 f50789r;

    /* renamed from: s, reason: collision with root package name */
    public final c3 f50790s;

    /* renamed from: t, reason: collision with root package name */
    public final c3 f50791t;

    /* renamed from: u, reason: collision with root package name */
    public final c3 f50792u;

    /* renamed from: v, reason: collision with root package name */
    public final c3 f50793v;

    public g3() {
        super("ext.status", true);
        this.f50782k = new c3(this.f50694j, "xweb", false, false, null, new g3$$a(), null);
        this.f50783l = new c3(this.f50694j, "xweb_plugin", false, false, null, new g3$$b(), null);
        this.f50784m = new c3(this.f50694j, "magicbrush", false, false, null, new g3$$c(), null);
        this.f50785n = new c3(this.f50694j, "maas", false, false, null, null, null);
        new c3(this.f50694j, "expansion", false, false, null, null, null);
        this.f50786o = new c3(this.f50694j, "liteapp", false, false, null, null, null);
        new c3(this.f50694j, "flutter", false, false, null, null, null);
        this.f50787p = new c3(this.f50694j, "finder", false, false, null, null, null);
        this.f50788q = new c3(null, null, false, false, null, null, null);
        this.f50789r = new c3(null, null, false, false, null, null, null);
        this.f50790s = new c3(null, null, false, false, null, null, null);
        this.f50791t = new c3(null, null, false, false, null, null, null);
        this.f50792u = new c3(null, null, false, false, null, null, null);
        new c3(this.f50694j, "isFinderLiving", false, false, new c() { // from class: com.tencent.mm.app.g3$$d
            @Override // com.tencent.mm.app.a
            public final void a(Object obj, Object obj2, String str) {
                boolean z16;
                String str2;
                StringBuilder sb6 = (StringBuilder) obj2;
                g3 g3Var = this.f50794a;
                g3Var.getClass();
                try {
                    c3 c3Var = g3Var.f50789r;
                    Boolean bool = Boolean.FALSE;
                    boolean zBooleanValue = ((Boolean) c3Var.d(false, bool)).booleanValue();
                    long jLongValue = ((Long) g3Var.f50790s.d(false, 0L)).longValue();
                    boolean zBooleanValue2 = ((Boolean) g3Var.f50788q.d(false, bool)).booleanValue();
                    boolean zBooleanValue3 = ((Boolean) g3Var.f50791t.d(false, bool)).booleanValue();
                    boolean zBooleanValue4 = ((Boolean) g3Var.f50792u.d(false, bool)).booleanValue();
                    boolean z17 = zBooleanValue && jLongValue != 0 && !zBooleanValue2 && zBooleanValue3;
                    boolean z18 = (!zBooleanValue || jLongValue == 0 || zBooleanValue2 || zBooleanValue3) ? false : true;
                    boolean z19 = z17 || z18 || zBooleanValue4;
                    if (zBooleanValue) {
                        if (jLongValue == 0) {
                            str2 = "0";
                        } else if (jLongValue > 0) {
                            str2 = Long.toString(jLongValue, 10);
                        } else {
                            char[] cArr = new char[64];
                            long j16 = (jLongValue >>> 1) / 5;
                            long j17 = 10;
                            char cForDigit = Character.forDigit((int) (jLongValue - (j16 * j17)), 10);
                            int i16 = 63;
                            cArr[63] = cForDigit;
                            while (j16 > 0) {
                                i16--;
                                cArr[i16] = Character.forDigit((int) (j16 % j17), 10);
                                j16 /= j17;
                                z17 = z17;
                            }
                            z16 = z17;
                            str2 = new String(cArr, i16, 64 - i16);
                        }
                        z16 = z17;
                    } else {
                        z16 = z17;
                        str2 = "";
                    }
                    sb6.append(z19);
                    sb6.append(':');
                    sb6.append(str2);
                    sb6.append(':');
                    sb6.append(z16);
                    sb6.append(':');
                    sb6.append(z18);
                    sb6.append(':');
                    sb6.append(zBooleanValue4);
                } catch (Throwable unused) {
                }
            }
        }, null, null);
        this.f50793v = new c3(this.f50694j, "appbrand", false, false, null, null, null);
    }
}
