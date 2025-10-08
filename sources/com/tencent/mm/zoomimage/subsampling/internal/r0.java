package com.tencent.mm.zoomimage.subsampling.internal;

/* loaded from: classes7.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ v0 f201697d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(v0 v0Var) {
        super(0);
        this.f201697d = v0Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("TileDecoder. useDecoder. regionDecoderCount=");
        v0 v0Var = this.f201697d;
        sb6.append(v0Var.f201744i);
        sb6.append(". ");
        sb6.append(v0Var.f201740e);
        return sb6.toString();
    }
}
