package wq4;

/* loaded from: classes7.dex */
public class p02 extends com.tencent.mm.protobuf.e implements mo3 {
    public p02() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "prepare_buf", 6, false, null), com.tencent.mm.protobuf.j.c(3, "ctx_buf", 6, false, null), com.tencent.mm.protobuf.j.b(4, "prepare_buf_infos", 8, true, n02.class, null), com.tencent.mm.protobuf.j.b(5, "ctx_buf_infos", 8, true, i02.class, null)});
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
