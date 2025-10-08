package com.tencent.mm.zoomimage.subsampling.internal;

/* loaded from: classes14.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m0 f201700d;

    /* renamed from: e */
    public final /* synthetic */ String f201701e;

    /* renamed from: f */
    public final /* synthetic */ boolean f201702f;

    /* renamed from: g */
    public final /* synthetic */ boolean f201703g;

    /* renamed from: h */
    public final /* synthetic */ boolean f201704h;

    /* renamed from: i */
    public final /* synthetic */ boolean f201705i;

    /* renamed from: m */
    public final /* synthetic */ boolean f201706m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(m0 m0Var, String str, boolean z16, boolean z17, boolean z18, boolean z19, boolean z26) {
        super(0);
        this.f201700d = m0Var;
        this.f201701e = str;
        this.f201702f = z16;
        this.f201703g = z17;
        this.f201704h = z18;
        this.f201705i = z19;
        this.f201706m = z26;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        m0 m0Var = this.f201700d;
        sb6.append(m0Var.f201615a);
        sb6.append(". refreshReadyState:");
        sb6.append(this.f201701e);
        sb6.append(". ready=");
        sb6.append(this.f201702f);
        sb6.append(", imageInfoReady=");
        sb6.append(this.f201703g);
        sb6.append(", tileManagerReady=");
        sb6.append(this.f201704h);
        sb6.append(", tileDecoderReady=");
        sb6.append(this.f201705i);
        sb6.append(", stoppedReady=");
        sb6.append(this.f201706m);
        sb6.append(". '");
        sb6.append(m0.a(m0Var));
        sb6.append('\'');
        return sb6.toString();
    }
}
