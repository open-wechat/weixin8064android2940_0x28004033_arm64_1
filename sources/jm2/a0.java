package jm2;

import wq4.a02;
import wq4.al2;
import wq4.cy0;

/* loaded from: classes2.dex */
public final class a0 extends r {

    /* renamed from: d, reason: collision with root package name */
    public final String f281042d;

    /* renamed from: e, reason: collision with root package name */
    public final int f281043e;

    /* renamed from: f, reason: collision with root package name */
    public final long f281044f;

    /* renamed from: g, reason: collision with root package name */
    public final al2 f281045g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f281046h;

    /* renamed from: i, reason: collision with root package name */
    public final int f281047i;

    /* renamed from: j, reason: collision with root package name */
    public final String f281048j;

    /* renamed from: k, reason: collision with root package name */
    public final a02 f281049k;

    /* renamed from: l, reason: collision with root package name */
    public final Integer f281050l;

    /* renamed from: m, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f281051m;

    /* renamed from: n, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f281052n;

    /* renamed from: o, reason: collision with root package name */
    public final int f281053o;

    /* renamed from: p, reason: collision with root package name */
    public final long f281054p;

    /* renamed from: q, reason: collision with root package name */
    public final int f281055q;

    /* renamed from: r, reason: collision with root package name */
    public final cy0 f281056r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(String finderUser, int i16, long j16, al2 al2Var, boolean z16, int i17, String str, a02 a02Var, Integer num, com.tencent.mm.protobuf.g gVar, com.tencent.mm.protobuf.g gVar2, int i18, long j17, int i19, cy0 cy0Var, int i26, kotlin.jvm.internal.i iVar) {
        super(null);
        String participantFinderUsername = (i26 & 64) != 0 ? "" : str;
        a02 a02Var2 = (i26 & 128) != 0 ? null : a02Var;
        Integer num2 = (i26 & 256) != 0 ? 0 : num;
        com.tencent.mm.protobuf.g gVar3 = (i26 & 512) != 0 ? null : gVar;
        com.tencent.mm.protobuf.g gVar4 = (i26 & 1024) != 0 ? null : gVar2;
        int i27 = (i26 & 2048) != 0 ? -1 : i18;
        long j18 = (i26 & 4096) != 0 ? 0L : j17;
        int i28 = (i26 & 8192) == 0 ? i19 : 0;
        cy0 newLifeReportInfo = (i26 & 16384) != 0 ? new cy0() : cy0Var;
        kotlin.jvm.internal.o.g(finderUser, "finderUser");
        kotlin.jvm.internal.o.g(participantFinderUsername, "participantFinderUsername");
        kotlin.jvm.internal.o.g(newLifeReportInfo, "newLifeReportInfo");
        this.f281042d = finderUser;
        this.f281043e = i16;
        this.f281044f = j16;
        this.f281045g = al2Var;
        this.f281046h = z16;
        this.f281047i = i17;
        this.f281048j = participantFinderUsername;
        this.f281049k = a02Var2;
        this.f281050l = num2;
        this.f281051m = gVar3;
        this.f281052n = gVar4;
        this.f281053o = i27;
        this.f281054p = j18;
        this.f281055q = i28;
        this.f281056r = newLifeReportInfo;
    }

    @Override // jm2.r
    public void a(n1 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        super.a(callback);
        new g32.g0(this, false).j().K(new z(this, callback));
    }

    @Override // jm2.r
    public String c() {
        return "id_" + this.f281042d + '_' + this.f281043e;
    }

    public String toString() {
        return "action_" + this.f281042d + '_' + this.f281043e + '_' + this.f281177c + '_' + this.f281048j;
    }
}
