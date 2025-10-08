package wq4;

/* loaded from: classes7.dex */
public class d12 extends com.tencent.mm.protobuf.e implements mo3 {
    public d12() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "game_user_info", 8, true, cy2.class, null), com.tencent.mm.protobuf.j.c(3, "has_next", 7, false, Boolean.FALSE), com.tencent.mm.protobuf.j.c(4, "next_offset", 1, false, null)});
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
