package wq4;

/* loaded from: classes2.dex */
public class h02 extends com.tencent.mm.protobuf.e implements mo3 {
    public h02() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(3, "live_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(4, "invitation_id", 1, false, null)});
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
