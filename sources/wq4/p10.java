package wq4;

/* loaded from: classes2.dex */
public class p10 extends com.tencent.mm.protobuf.e implements mo3 {
    public p10() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "upload_packet", 8, false, wz5.class, null), com.tencent.mm.protobuf.j.b(3, "download_packet", 8, false, wz5.class, null), com.tencent.mm.protobuf.j.c(4, "retcode", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "suspension_duration", 2, false, 0)});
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
