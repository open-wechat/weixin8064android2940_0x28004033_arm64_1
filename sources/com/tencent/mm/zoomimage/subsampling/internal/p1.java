package com.tencent.mm.zoomimage.subsampling.internal;

import java.util.List;

/* loaded from: classes14.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f201678d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f201679e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f201680f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f201681g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f201682h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f201683i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f201684m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f201685n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ List f201686o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ wa5.e f201687p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ wa5.e f201688q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ float f201689r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ wa5.e f201690s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ v1 f201691t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(int i16, String str, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.f0 f0Var2, kotlin.jvm.internal.f0 f0Var3, kotlin.jvm.internal.f0 f0Var4, int i17, int i18, List list, wa5.e eVar, wa5.e eVar2, float f16, wa5.e eVar3, v1 v1Var) {
        super(0);
        this.f201678d = i16;
        this.f201679e = str;
        this.f201680f = f0Var;
        this.f201681g = f0Var2;
        this.f201682h = f0Var3;
        this.f201683i = f0Var4;
        this.f201684m = i17;
        this.f201685n = i18;
        this.f201686o = list;
        this.f201687p = eVar;
        this.f201688q = eVar2;
        this.f201689r = f16;
        this.f201690s = eVar3;
        this.f201691t = v1Var;
    }

    @Override // di5.a
    public Object invoke() {
        String strA = db5.s.f209884a.a(this.f201678d);
        StringBuilder sb6 = new StringBuilder("TileManager. refreshTiles:");
        sb6.append(this.f201679e);
        sb6.append(". loadCount=");
        sb6.append(this.f201680f.f292775d);
        sb6.append('/');
        sb6.append(this.f201681g.f292775d);
        sb6.append(", freeCount=");
        sb6.append(this.f201682h.f292775d);
        sb6.append('/');
        sb6.append(this.f201683i.f292775d);
        sb6.append(". sampleSize=");
        sb6.append(this.f201684m);
        sb6.append(" -> ");
        sb6.append(this.f201685n);
        sb6.append(", foregroundTiles=");
        sb6.append(this.f201686o.size());
        sb6.append(", imageLoadRect=");
        sb6.append(wa5.f.b(this.f201687p));
        sb6.append(" -> ");
        sb6.append(wa5.f.b(this.f201688q));
        sb6.append(". scale=");
        sb6.append(this.f201689r);
        sb6.append(", contentVisibleRect=");
        sb6.append(wa5.f.b(this.f201690s));
        sb6.append(", contentSize=");
        v1 v1Var = this.f201691t;
        sb6.append(wa5.h.f(v1Var.f201751f));
        sb6.append(", continuousTransformType=");
        sb6.append(strA);
        sb6.append(", imageInfo=");
        sb6.append(v1Var.f201750e.a());
        sb6.append(", '");
        sb6.append(v1Var.f201747b.a());
        return sb6.toString();
    }
}
