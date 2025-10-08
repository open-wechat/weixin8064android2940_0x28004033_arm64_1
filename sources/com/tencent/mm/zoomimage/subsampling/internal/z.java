package com.tencent.mm.zoomimage.subsampling.internal;

/* loaded from: classes14.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m0 f201787d;

    /* renamed from: e */
    public final /* synthetic */ String f201788e;

    /* renamed from: f */
    public final /* synthetic */ va5.k f201789f;

    /* renamed from: g */
    public final /* synthetic */ long f201790g;

    /* renamed from: h */
    public final /* synthetic */ long f201791h;

    /* renamed from: i */
    public final /* synthetic */ v0 f201792i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(m0 m0Var, String str, va5.k kVar, long j16, long j17, v0 v0Var) {
        super(0);
        this.f201787d = m0Var;
        this.f201788e = str;
        this.f201789f = kVar;
        this.f201790g = j16;
        this.f201791h = j17;
        this.f201792i = v0Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        m0 m0Var = this.f201787d;
        sb6.append(m0Var.f201615a);
        sb6.append(". resetTileManager:");
        sb6.append(this.f201788e);
        sb6.append(". skipped. parameters are not ready yet. subsamplingImage=");
        sb6.append(this.f201789f);
        sb6.append(", contentSize=");
        sb6.append(wa5.h.f(this.f201790g));
        sb6.append(", preferredTileSize=");
        sb6.append(wa5.h.f(this.f201791h));
        sb6.append(", tileDecoder=");
        sb6.append(this.f201792i);
        sb6.append(", '");
        sb6.append(m0.a(m0Var));
        sb6.append('\'');
        return sb6.toString();
    }
}
