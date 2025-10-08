package wq4;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public class o21 extends com.tencent.mm.protobuf.e implements mo3 {
    public o21() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "object", 8, true, FinderObject.class, null), com.tencent.mm.protobuf.j.c(3, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(4, "continue_flag", 2, false, 0), com.tencent.mm.protobuf.j.b(5, "live_preload_info", 8, false, sw1.class, null), com.tencent.mm.protobuf.j.c(6, "refresh_interval", 2, false, 0), com.tencent.mm.protobuf.j.b(7, "jump_tab_info", 8, false, i52.class, null), com.tencent.mm.protobuf.j.c(8, "swipe_up_guide", 7, false, Boolean.FALSE)});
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
