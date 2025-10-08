package wq4;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public class k12 extends com.tencent.mm.protobuf.e implements mo3 {
    public k12() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "flag", 2, false, 0), com.tencent.mm.protobuf.j.c(3, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.b(4, "object", 8, false, FinderObject.class, null), com.tencent.mm.protobuf.j.c(5, "function_type", 2, false, 0), com.tencent.mm.protobuf.j.b(6, "jump_info", 8, false, FinderJumpInfo.class, null), com.tencent.mm.protobuf.j.c(7, "flag_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(8, "scan_scene", 2, false, 0)});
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
