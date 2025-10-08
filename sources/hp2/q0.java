package hp2;

import wq4.j82;
import wq4.o04;
import wq4.p14;
import wq4.sf2;
import wq4.z72;

/* loaded from: classes2.dex */
public final class q0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f264241a;

    /* renamed from: b, reason: collision with root package name */
    public final int f264242b;

    /* renamed from: c, reason: collision with root package name */
    public final o04 f264243c;

    /* renamed from: d, reason: collision with root package name */
    public final String f264244d;

    /* renamed from: e, reason: collision with root package name */
    public final int f264245e;

    /* renamed from: f, reason: collision with root package name */
    public String f264246f;

    /* renamed from: g, reason: collision with root package name */
    public sf2 f264247g;

    /* renamed from: h, reason: collision with root package name */
    public String f264248h;

    /* renamed from: i, reason: collision with root package name */
    public p14 f264249i;

    /* renamed from: j, reason: collision with root package name */
    public j82 f264250j;

    /* renamed from: k, reason: collision with root package name */
    public String f264251k;

    /* renamed from: l, reason: collision with root package name */
    public String f264252l;

    /* renamed from: m, reason: collision with root package name */
    public z72 f264253m;

    /* renamed from: n, reason: collision with root package name */
    public String f264254n;

    /* renamed from: o, reason: collision with root package name */
    public int f264255o;

    /* renamed from: p, reason: collision with root package name */
    public String f264256p;

    /* renamed from: q, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f264257q;

    public q0(boolean z16, int i16, o04 o04Var, String videoPathBeforeCut, int i17, String shortTitle, sf2 sf2Var, int i18, kotlin.jvm.internal.i iVar) {
        videoPathBeforeCut = (i18 & 8) != 0 ? "" : videoPathBeforeCut;
        i17 = (i18 & 16) != 0 ? 0 : i17;
        shortTitle = (i18 & 32) != 0 ? "" : shortTitle;
        sf2Var = (i18 & 64) != 0 ? null : sf2Var;
        kotlin.jvm.internal.o.g(videoPathBeforeCut, "videoPathBeforeCut");
        kotlin.jvm.internal.o.g(shortTitle, "shortTitle");
        this.f264241a = z16;
        this.f264242b = i16;
        this.f264243c = o04Var;
        this.f264244d = videoPathBeforeCut;
        this.f264245e = i17;
        this.f264246f = shortTitle;
        this.f264247g = sf2Var;
        this.f264248h = "";
    }
}
