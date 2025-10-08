package wq4;

/* loaded from: classes2.dex */
public class m21 extends com.tencent.mm.protobuf.e implements mo3 {
    public m21() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "live_contacts", 8, true, th1.class, null), com.tencent.mm.protobuf.j.c(3, "live_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.b(4, "offline_contacts", 8, true, th1.class, null), com.tencent.mm.protobuf.j.c(5, "reward_total_amount_in_heat", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(6, "online_member_count", 2, false, 0), com.tencent.mm.protobuf.j.c(7, "offline_member_count", 2, false, 0), com.tencent.mm.protobuf.j.b(8, "self_contact", 8, false, th1.class, null), com.tencent.mm.protobuf.j.c(9, "live_contacts_last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(10, "live_contacts_continue_flag", 2, false, 0), com.tencent.mm.protobuf.j.c(11, "live_contacts_max_display_count", 2, false, 0), com.tencent.mm.protobuf.j.b(12, "recent_reward_contacts", 8, true, dz1.class, null), com.tencent.mm.protobuf.j.c(13, "live_heat_value", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(14, "ad_img_url", 1, false, null), com.tencent.mm.protobuf.j.c(15, "preview_live_online_member_count", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(16, "live_heat_value_str", 1, false, null), com.tencent.mm.protobuf.j.c(17, "board_member_count", 2, false, 0), com.tencent.mm.protobuf.j.c(18, "live_participate_member_count_str", 1, false, null), com.tencent.mm.protobuf.j.c(19, "live_online_count_str", 1, false, null), com.tencent.mm.protobuf.j.c(20, "live_online_member_board_version", 2, false, 0), com.tencent.mm.protobuf.j.c(21, "business_filter_buffer", 6, false, null)});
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
