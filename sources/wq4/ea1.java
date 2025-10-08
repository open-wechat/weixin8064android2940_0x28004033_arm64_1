package wq4;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes2.dex */
public class ea1 extends com.tencent.mm.protobuf.e implements mo3 {
    public ea1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "promote_info_list", 8, true, kx1.class, null), com.tencent.mm.protobuf.j.b(3, "available_items", 8, true, lx1.class, null), com.tencent.mm.protobuf.j.c(4, "promotion_valid_time", 2, false, 0), com.tencent.mm.protobuf.j.b(5, "promotion_jump_info", 8, false, FinderJumpInfo.class, null)});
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
