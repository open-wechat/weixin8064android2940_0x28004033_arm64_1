package qh2;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.hu;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public long f337002a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f337003b;

    /* renamed from: c, reason: collision with root package name */
    public long f337004c;

    /* renamed from: d, reason: collision with root package name */
    public long f337005d;

    /* renamed from: f, reason: collision with root package name */
    public long f337007f;

    /* renamed from: g, reason: collision with root package name */
    public long f337008g;

    /* renamed from: h, reason: collision with root package name */
    public long f337009h;

    /* renamed from: i, reason: collision with root package name */
    public long f337010i;

    /* renamed from: j, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f337011j;

    /* renamed from: k, reason: collision with root package name */
    public int f337012k;

    /* renamed from: l, reason: collision with root package name */
    public int f337013l;

    /* renamed from: m, reason: collision with root package name */
    public int f337014m;

    /* renamed from: n, reason: collision with root package name */
    public int f337015n;

    /* renamed from: p, reason: collision with root package name */
    public long f337017p;

    /* renamed from: q, reason: collision with root package name */
    public long f337018q;

    /* renamed from: r, reason: collision with root package name */
    public long f337019r;

    /* renamed from: s, reason: collision with root package name */
    public long f337020s;

    /* renamed from: t, reason: collision with root package name */
    public long f337021t;

    /* renamed from: u, reason: collision with root package name */
    public hu f337022u;

    /* renamed from: e, reason: collision with root package name */
    public int f337006e = 22;

    /* renamed from: o, reason: collision with root package name */
    public String f337016o = "";

    public final boolean a() {
        long j16 = this.f337017p;
        boolean z16 = j16 >= 0 && j16 <= 60000 && this.f337018q >= 0 && this.f337019r >= 0 && this.f337020s >= 0;
        m2.j("FinderLiveNewSquareReporter", "isValid: ret=" + z16 + ", enterCost=" + this.f337017p + ", cgiCost=" + this.f337018q + ", uiCost=" + this.f337019r + ", dbCost=" + this.f337020s + ", pullType=" + this.f337012k + ", cgiType=" + this.f337006e, null);
        return z16;
    }
}
