package wq4;

import com.tencent.mm.protocal.protobuf.FinderContact;

/* loaded from: classes2.dex */
public class k21 extends com.tencent.mm.protobuf.e implements mo3 {
    public k21() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "live_notice_info", 8, false, rv1.class, null), com.tencent.mm.protobuf.j.b(3, "live_status_info", 8, false, k22.class, null), com.tencent.mm.protobuf.j.b(4, "anchor_contact", 8, false, FinderContact.class, null), com.tencent.mm.protobuf.j.b(5, "live_notice_list_info", 8, false, sv1.class, null), com.tencent.mm.protobuf.j.c(6, "member_status", 2, false, 0), com.tencent.mm.protobuf.j.c(7, "notice_aggregate_type", 2, false, 0)});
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
