package wq4;

/* loaded from: classes2.dex */
public class qt2 extends com.tencent.mm.protobuf.e implements mo3 {
    public qt2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "article", 8, false, nt2.class, null), com.tencent.mm.protobuf.j.b(3, "miniapp", 8, false, ot2.class, null), com.tencent.mm.protobuf.j.b(4, "musicInfo", 8, false, bb2.class, null), com.tencent.mm.protobuf.j.c(6, "finder_secret_data", 6, false, null), com.tencent.mm.protobuf.j.c(7, "last_buffer", 6, false, null)});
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
