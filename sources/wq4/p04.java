package wq4;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes9.dex */
public class p04 extends com.tencent.mm.protobuf.e implements mo3 {
    public p04() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(3, "KeyBuf", 8, false, nh5.class, null), com.tencent.mm.protobuf.j.c(5, "continueFlag", 2, false, 0), com.tencent.mm.protobuf.j.c(6, "userVersion", 2, false, 0), com.tencent.mm.protobuf.j.b(7, "tabInfos", 8, true, iq2.class, null), com.tencent.mm.protobuf.j.c(8, "userver_for_h5", 2, false, 0), com.tencent.mm.protobuf.j.c(9, "user_not_created_flag", 2, false, 0), com.tencent.mm.protobuf.j.b(10, "wx_user_attr", 8, false, ht6.class, null), com.tencent.mm.protobuf.j.b(11, "alias_info", 8, true, k91.class, null), com.tencent.mm.protobuf.j.c(12, "current_alias_role_type", 2, false, 0), com.tencent.mm.protobuf.j.c(13, "next_alias_mod_available_time", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.b(14, "teenmode_tips_config", 8, false, pq2.class, null), com.tencent.mm.protobuf.j.c(15, "finder_username_list", 1, true, null), com.tencent.mm.protobuf.j.c(16, "wx_username_for_h5", 1, false, null), com.tencent.mm.protobuf.j.c(17, "retry_delay_second", 2, false, 0), com.tencent.mm.protobuf.j.b(18, "teenmode_setting", 8, false, oq2.class, null), com.tencent.mm.protobuf.j.b(19, "slide_up_guide_config", 8, true, tn2.class, null), com.tencent.mm.protobuf.j.b(20, "wx_personalized_setting", 8, false, iu2.class, null), com.tencent.mm.protobuf.j.b(21, "ringtone_config", 8, false, il2.class, null), com.tencent.mm.protobuf.j.b(22, "carousel_config", 8, false, aw0.class, null), com.tencent.mm.protobuf.j.c(26, "show_in_wx_finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(28, "pc_card_show_style", 2, false, 0), com.tencent.mm.protobuf.j.b(29, "sns_create_user_info", 8, false, un2.class, null), com.tencent.mm.protobuf.j.b(30, "finder_check_prefetch_conf", 8, false, xr0.class, null), com.tencent.mm.protobuf.j.b(32, "finder_config_item", 8, true, rt0.class, null), com.tencent.mm.protobuf.j.c(33, "expt_buffers", 6, true, null), com.tencent.mm.protobuf.j.b(34, "recommend_close_config", 8, false, ak2.class, null), com.tencent.mm.protobuf.j.b(37, "datacenter_jump_info", 8, false, FinderJumpInfo.class, null), com.tencent.mm.protobuf.j.b(38, "my_finder_tab_show_info_list", 8, true, wh4.class, null), com.tencent.mm.protobuf.j.c(39, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(43, "finder_shop_order_center_init_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(10000, "isLocalValid", 7, false, Boolean.FALSE)});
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
