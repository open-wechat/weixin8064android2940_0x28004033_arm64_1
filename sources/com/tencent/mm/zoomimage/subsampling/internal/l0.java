package com.tencent.mm.zoomimage.subsampling.internal;

/* loaded from: classes14.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f201606d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f201607e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f201608f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f201609g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f201610h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(m0 m0Var, boolean z16, long j16, long j17, long j18) {
        super(0);
        this.f201606d = m0Var;
        this.f201607e = z16;
        this.f201608f = j16;
        this.f201609g = j17;
        this.f201610h = j18;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        m0 m0Var = this.f201606d;
        sb6.append(m0Var.f201615a);
        sb6.append(". preferredTileSize. ");
        sb6.append(this.f201607e ? "changed" : "keep");
        sb6.append(". ");
        sb6.append(wa5.h.f(this.f201608f));
        sb6.append(" -> ");
        sb6.append(wa5.h.f(this.f201609g));
        sb6.append(", containerSize=");
        sb6.append(wa5.h.f(this.f201610h));
        sb6.append(". '");
        sb6.append(m0.a(m0Var));
        sb6.append('\'');
        return sb6.toString();
    }
}
