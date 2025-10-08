package wq4;

import com.tencent.mm.protocal.protobuf.FinderContact;

/* loaded from: classes9.dex */
public class gq2 extends com.tencent.mm.protobuf.e implements mo3 {
    public gq2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "oldCmdList", 8, false, c20.class, null), com.tencent.mm.protobuf.j.c(3, "continueFlag", 2, false, 0), com.tencent.mm.protobuf.j.b(4, "keyBuf", 8, false, nh5.class, null), com.tencent.mm.protobuf.j.b(5, "contacts", 8, true, FinderContact.class, null), com.tencent.mm.protobuf.j.b(6, "self", 8, true, FinderContact.class, null), com.tencent.mm.protobuf.j.b(7, "cmdList", 8, true, ms0.class, null), com.tencent.mm.protobuf.j.c(8, "round_robin_interval", 2, false, 0), com.tencent.mm.protobuf.j.b(9, "check_expire_info", 8, false, wr0.class, null), com.tencent.mm.protobuf.j.b(10, "entrance_expose_switch", 8, false, ih0.class, null), com.tencent.mm.protobuf.j.c(11, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.b(12, "object_ctrl", 8, false, jd2.class, null), com.tencent.mm.protobuf.j.b(13, "reddot_freq_ctrl", 8, true, qa5.class, null), com.tencent.mm.protobuf.j.b(14, "reddot_discard_config", 8, true, ma5.class, null), com.tencent.mm.protobuf.j.b(15, "popup_client_freq_config", 8, false, eh2.class, null)});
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
