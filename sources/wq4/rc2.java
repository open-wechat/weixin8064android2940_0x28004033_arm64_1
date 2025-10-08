package wq4;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public class rc2 extends com.tencent.mm.protobuf.e implements mo3 {
    public rc2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "objects", 8, true, FinderObject.class, null), com.tencent.mm.protobuf.j.b(3, "config", 8, false, pc2.class, null), com.tencent.mm.protobuf.j.b(4, "jump_tab_info", 8, false, i52.class, null), com.tencent.mm.protobuf.j.c(5, "jump_type", 2, false, 0), com.tencent.mm.protobuf.j.c(6, "req_interval", 2, false, 0), com.tencent.mm.protobuf.j.b(7, "object", 8, true, FinderObject.class, null), com.tencent.mm.protobuf.j.c(8, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(9, "continue_flag", 2, false, 0), com.tencent.mm.protobuf.j.b(10, "live_notice_preload_config", 8, false, li1.class, null), com.tencent.mm.protobuf.j.c(11, "left_content", 1, false, null), com.tencent.mm.protobuf.j.c(12, "request_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(13, "is_enable", 7, false, Boolean.FALSE), com.tencent.mm.protobuf.j.c(14, "jump_navlive_buffer", 6, false, null)});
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
