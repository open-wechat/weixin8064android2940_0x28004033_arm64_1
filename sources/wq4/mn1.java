package wq4;

/* loaded from: classes2.dex */
public class mn1 extends com.tencent.mm.protobuf.e implements mo3 {
    public mn1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "purchase_mic_info_for_anchor", 8, false, x6.class, null), com.tencent.mm.protobuf.j.b(3, "purchase_mic_info_for_audience", 8, false, ra.class, null)});
        this.__printBytes = true;
    }

    @Override // wq4.mo3
    public final kd getBaseResponse() {
        return (kd) getCustom(0);
    }

    @Override // wq4.mo3
    public mo3 setBaseResponse(kd kdVar) {
        set(0, kdVar);
        return this;
    }
}
