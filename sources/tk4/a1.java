package tk4;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes14.dex */
public final class a1 {

    /* renamed from: a */
    public long f365213a;

    /* renamed from: b */
    public long f365214b;

    /* renamed from: c */
    public long f365215c;

    /* renamed from: d */
    public long f365216d;

    /* renamed from: e */
    public long f365217e;

    /* renamed from: f */
    public long f365218f;

    /* renamed from: g */
    public int f365219g;

    /* renamed from: h */
    public long f365220h;

    /* renamed from: i */
    public long f365221i;

    /* renamed from: j */
    public long f365222j;

    /* renamed from: k */
    public long f365223k;

    /* renamed from: l */
    public long f365224l;

    /* renamed from: m */
    public int f365225m;

    /* renamed from: n */
    public int f365226n;

    /* renamed from: o */
    public String f365227o = "";

    /* renamed from: p */
    public String f365228p = "";

    public a1(b1 b1Var) {
    }

    public final void a() {
        b("");
        this.f365213a = 0L;
        this.f365215c = 0L;
        this.f365214b = 0L;
        this.f365216d = 0L;
        this.f365217e = 0L;
        this.f365218f = 0L;
        this.f365219g = 0;
        this.f365221i = 0L;
        this.f365222j = 0L;
        this.f365220h = 0L;
        this.f365223k = 0L;
        this.f365224l = 0L;
        this.f365225m = 0;
        this.f365226n = 0;
        this.f365227o = "";
    }

    public final void b(String value) {
        kotlin.jvm.internal.o.g(value, "value");
        if (x8.K0(value)) {
            value = "";
        } else if (value.length() > 512) {
            value = value.substring(0, 512);
            kotlin.jvm.internal.o.f(value, "substring(...)");
        }
        this.f365228p = value;
    }
}
