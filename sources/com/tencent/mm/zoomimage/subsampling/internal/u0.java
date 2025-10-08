package com.tencent.mm.zoomimage.subsampling.internal;

/* loaded from: classes7.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f201728d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(v0 v0Var) {
        super(0);
        this.f201728d = v0Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("TileDecoder. useDecoder. regionDecoderCount=");
        v0 v0Var = this.f201728d;
        sb6.append(v0Var.f201744i);
        sb6.append(". ");
        sb6.append(v0Var.f201740e);
        return sb6.toString();
    }
}
