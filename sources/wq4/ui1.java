package wq4;

/* loaded from: classes2.dex */
public class ui1 extends com.tencent.mm.protobuf.e implements mo3 {
    public ui1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "container_list", 8, true, p22.class, null), com.tencent.mm.protobuf.j.b(3, "live_preload_info", 8, false, sw1.class, null), com.tencent.mm.protobuf.j.b(4, "style_info", 8, false, d22.class, null)});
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
