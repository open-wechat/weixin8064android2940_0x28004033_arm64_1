package wq4;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes2.dex */
public class nj1 extends com.tencent.mm.protobuf.e implements mo3 {
    /* JADX WARN: Illegal instructions before constructor call */
    public nj1() {
        Boolean bool = Boolean.FALSE;
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "cur_intimacy", 2, false, 0), com.tencent.mm.protobuf.j.b(3, "badge_infos", 8, true, tf1.class, null), com.tencent.mm.protobuf.j.c(4, "next_level_need_intimacy", 2, false, 0), com.tencent.mm.protobuf.j.b(5, "new_rights_info", 8, false, mv1.class, null), com.tencent.mm.protobuf.j.b(6, "task_progress_info", 8, false, k76.class, null), com.tencent.mm.protobuf.j.c(7, "introduction_url", 1, false, null), com.tencent.mm.protobuf.j.c(8, "notice_reserved", 7, false, bool), com.tencent.mm.protobuf.j.c(9, "can_reserve_notice", 7, false, bool), com.tencent.mm.protobuf.j.b(10, "all_rights_info", 8, false, n91.class, null), com.tencent.mm.protobuf.j.b(11, "float_msg_info", 8, false, jj1.class, null), com.tencent.mm.protobuf.j.b(12, "super_fan_rights_info", 8, false, i32.class, null), com.tencent.mm.protobuf.j.b(13, "cancel_subscription_entrance", 8, false, FinderJumpInfo.class, null)});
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
