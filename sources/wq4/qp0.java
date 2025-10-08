package wq4;

/* loaded from: classes2.dex */
public class qp0 extends com.tencent.mm.protobuf.e implements mo3 {
    public qp0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "title_bar_info", 8, false, pt0.class, null), com.tencent.mm.protobuf.j.c(3, "request_id", 3, false, new Long(0L))});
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
