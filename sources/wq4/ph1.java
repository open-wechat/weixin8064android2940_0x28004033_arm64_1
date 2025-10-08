package wq4;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes2.dex */
public class ph1 extends com.tencent.mm.protobuf.e implements mo3 {
    public ph1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "realname_url", 1, false, null), com.tencent.mm.protobuf.j.c(3, "server_msg_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(4, "session_id", 1, false, null), com.tencent.mm.protobuf.j.b(5, "purchase_mic_evaluate_entrance", 8, false, FinderJumpInfo.class, null)});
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
