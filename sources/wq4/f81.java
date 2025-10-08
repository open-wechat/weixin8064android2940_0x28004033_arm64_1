package wq4;

/* loaded from: classes2.dex */
public class f81 extends com.tencent.mm.protobuf.e implements mo3 {
    public f81() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "likeId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.b(3, "interaction_comm_resp", 8, false, wp3.class, null)});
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
