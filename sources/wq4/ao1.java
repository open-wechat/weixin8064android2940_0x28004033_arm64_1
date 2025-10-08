package wq4;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes7.dex */
public class ao1 extends com.tencent.mm.protobuf.e implements mo3 {
    public ao1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, oa.b.ITEM_LIST, 8, true, x12.class, null), com.tencent.mm.protobuf.j.b(3, "add_product_url", 8, false, gu2.class, null), com.tencent.mm.protobuf.j.c(4, "live_cookies", 6, false, null), com.tencent.mm.protobuf.j.b(5, "customed_cs_app", 8, false, gu2.class, null), com.tencent.mm.protobuf.j.b(6, "preload_info", 8, false, w62.class, null), com.tencent.mm.protobuf.j.c(7, "live_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.b(8, "order_info_url", 8, false, gu2.class, null), com.tencent.mm.protobuf.j.c(9, "shop_request_id", 1, false, null), com.tencent.mm.protobuf.j.c(10, "product_count", 2, false, 0), com.tencent.mm.protobuf.j.c(11, "coupon_count", 2, false, 0), com.tencent.mm.protobuf.j.b(12, "direct_cs_info", 8, false, t12.class, null), com.tencent.mm.protobuf.j.b(13, "replay_record_setting", 8, false, zk2.class, null), com.tencent.mm.protobuf.j.c(14, "ext_flag", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(15, "has_virtual_product", 7, false, Boolean.FALSE), com.tencent.mm.protobuf.j.c(16, "business_license_path", 1, false, null), com.tencent.mm.protobuf.j.b(17, "shop_window_profile_info", 8, false, os5.class, null), com.tencent.mm.protobuf.j.c(18, "coupon_list_wording", 1, false, null), com.tencent.mm.protobuf.j.b(19, "license_jump_info", 8, false, an2.class, null), com.tencent.mm.protobuf.j.b(20, "flash_sale_order_setting", 8, false, wx0.class, null), com.tencent.mm.protobuf.j.b(21, "jump_shop_bag_url", 8, false, gu2.class, null), com.tencent.mm.protobuf.j.b(22, "shop_shelf_order_setting", 8, false, jn2.class, null), com.tencent.mm.protobuf.j.b(23, "shop_vip_info", 8, false, ks5.class, null), com.tencent.mm.protobuf.j.b(24, "order_info_hint_info", 8, false, hn2.class, null), com.tencent.mm.protobuf.j.b(25, "label_classify_info_list", 8, true, in2.class, null), com.tencent.mm.protobuf.j.b(26, "flash_sale_setting", 8, false, xx0.class, null), com.tencent.mm.protobuf.j.b(27, "select_product_center_home_page", 8, false, gu2.class, null), com.tencent.mm.protobuf.j.b(28, "add_prelive_products_page_info", 8, false, cw0.class, null), com.tencent.mm.protobuf.j.c(29, "anchor_open_shelf_jump_page_type", 2, false, 0), com.tencent.mm.protobuf.j.c(30, "anchor_thousand_fans_limit_flag", 2, false, 0), com.tencent.mm.protobuf.j.c(31, "anchor_can_use_pre_hot_or_live_exclusive_price_flag", 2, false, 0), com.tencent.mm.protobuf.j.b(32, "anchor_money_off_coupon_list_info", 8, false, dn2.class, null), com.tencent.mm.protobuf.j.b(35, "ask_for_promote_setting", 8, false, en2.class, null), com.tencent.mm.protobuf.j.b(36, "shop_window_coupon_info", 8, false, ms5.class, null), com.tencent.mm.protobuf.j.b(37, "platform_discount_coupon_list_info", 8, false, kn2.class, null), com.tencent.mm.protobuf.j.b(38, "click_product_management_open_page", 8, false, FinderJumpInfo.class, null), com.tencent.mm.protobuf.j.b(39, "product_favorites_button", 8, false, gn2.class, null), com.tencent.mm.protobuf.j.b(40, "product_like_button", 8, false, gn2.class, null), com.tencent.mm.protobuf.j.c(100, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(101, "continue_flag", 2, false, 0), com.tencent.mm.protobuf.j.c(102, "coupon_list_last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(103, "coupon_list_continue_flag", 2, false, 0)});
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
