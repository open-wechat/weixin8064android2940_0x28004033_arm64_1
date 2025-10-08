package wq4;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public class qr2 extends com.tencent.mm.protobuf.e implements mo3 {
    public qr2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "object", 8, true, FinderObject.class, null), com.tencent.mm.protobuf.j.c(3, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(4, "continue_flag", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "prefetch_last_feed_count", 2, false, 0), com.tencent.mm.protobuf.j.b(6, "preload_info", 8, false, ni2.class, null), com.tencent.mm.protobuf.j.c(7, "from_session_id", 1, false, null), com.tencent.mm.protobuf.j.b(8, "prefetch_flow_config", 8, false, ki2.class, null)});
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
