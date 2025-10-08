package wq4;

/* loaded from: classes2.dex */
public class wq0 extends com.tencent.mm.protobuf.e implements mo3 {
    public wq0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.c(1, "object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(2, "export_id", 1, false, null), com.tencent.mm.protobuf.j.b(3, "BaseResponse", 8, false, kd.class, null)});
        this.__printBytes = true;
    }

    @Override // wq4.mo3
    public final kd getBaseResponse() {
        return (kd) getCustom(2);
    }

    @Override // wq4.mo3
    public mo3 setBaseResponse(kd kdVar) {
        set(2, kdVar);
        return this;
    }
}
