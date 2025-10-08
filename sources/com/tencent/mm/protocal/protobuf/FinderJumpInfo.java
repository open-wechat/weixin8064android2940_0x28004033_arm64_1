package com.tencent.mm.protocal.protobuf;

import com.tencent.mm.protobuf.e;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.protobuf.j;
import gf5.x5;
import java.util.LinkedList;
import oa.b;
import wq4.bv2;
import wq4.gn4;
import wq4.w26;
import wq4.yw3;

/* loaded from: classes2.dex */
public class FinderJumpInfo extends e {
    /* JADX WARN: Illegal instructions before constructor call */
    public FinderJumpInfo() {
        Boolean bool = Boolean.FALSE;
        super(new j[]{j.c(1, "jumpinfo_type", 2, false, 0), j.c(2, "business_type", 2, false, 0), j.c(3, "icon_url", 1, false, null), j.c(4, "wording", 1, false, null), j.c(5, "recommend_reason", 1, false, null), j.c(6, "ext_info", 1, false, null), j.c(7, "report_info", 1, false, null), j.b(8, "mini_app_info", 8, false, MiniAppInfo.class, null), j.b(9, "html5_info", 8, false, Html5Info.class, null), j.b(10, "native_info", 8, false, NativeInfo.class, null), j.b(11, "schema_info", 8, false, SchemaInfo.class, null), j.c(12, b.SOURCE, 2, false, 0), j.c(13, "expired_ts", 2, false, 0), j.c(14, "dislike", 2, false, 0), j.c(15, "icon_url_dark", 1, false, null), j.c(16, "icon_url_bg", 1, false, null), j.c(17, "ext_buff", 6, false, null), j.b(18, "red_dot", 8, false, FinderJumpInfoRedDot.class, null), j.c(19, "jump_id", 1, false, null), j.c(20, "banner_type", 2, false, 0), j.c(21, "position", 2, false, 0), j.c(22, "icon_name", 1, false, null), j.c(23, "support_share", 2, false, 0), j.c(24, "need_preload", 7, false, bool), j.b(25, "lite_app_info", 8, false, yw3.class, null), j.b(26, "style", 8, true, w26.class, null), j.c(27, "ext_type", 2, false, 0), j.c(28, "effective_duration", 2, false, 0), j.c(29, "delay_preload_time", 2, false, 0), j.c(30, "red_packet_type", 2, false, 0), j.c(31, "group_key", 1, false, null), j.c(33, "icon_type", 2, false, 0), j.c(34, "pag_icon_url", 1, false, null), j.c(37, "need_auto_show", 7, false, bool), j.c(39, "click_button_name", 1, false, null), j.b(41, "online_help_info", 8, false, gn4.class, null), j.c(42, "open_popup_wording", 1, false, null), j.c(43, "open_popup_title", 1, false, null), j.c(44, "business_sub_type", 2, false, 0), j.b(45, "flutter_info", 8, false, bv2.class, null), j.c(46, "group_style_type", 2, false, 0), j.c(47, "jump_page_id", 1, false, null), j.b(48, "ecs_jump_info", 8, false, x5.class, null), j.c(49, "single_scene_effect", 2, false, 0), j.c(51, "is_native_ad_component", 7, false, bool), j.c(52, "business_category", 2, false, 0)});
        this.__printBytes = true;
    }

    public static FinderJumpInfo create() {
        return new FinderJumpInfo();
    }

    public FinderJumpInfo addElementStyle(w26 w26Var) {
        addElement(25, w26Var);
        return this;
    }

    public final int getBanner_type() {
        return getInteger(19);
    }

    public final int getBusiness_category() {
        return getInteger(45);
    }

    public final int getBusiness_sub_type() {
        return getInteger(38);
    }

    public final int getBusiness_type() {
        return getInteger(1);
    }

    public final String getClick_button_name() {
        return getString(34);
    }

    public final int getDelay_preload_time() {
        return getInteger(28);
    }

    public final int getDislike() {
        return getInteger(13);
    }

    public final x5 getEcs_jump_info() {
        return (x5) getCustom(42);
    }

    public final int getEffective_duration() {
        return getInteger(27);
    }

    public final int getExpired_ts() {
        return getInteger(12);
    }

    public final g getExt_buff() {
        return getByteString(16);
    }

    public final String getExt_info() {
        return getString(5);
    }

    public final int getExt_type() {
        return getInteger(26);
    }

    public final bv2 getFlutter_info() {
        return (bv2) getCustom(39);
    }

    public final String getGroup_key() {
        return getString(30);
    }

    public final int getGroup_style_type() {
        return getInteger(40);
    }

    public final Html5Info getHtml5_info() {
        return (Html5Info) getCustom(8);
    }

    public final String getIcon_name() {
        return getString(21);
    }

    public final int getIcon_type() {
        return getInteger(31);
    }

    public final String getIcon_url() {
        return getString(2);
    }

    public final String getIcon_url_bg() {
        return getString(15);
    }

    public final String getIcon_url_dark() {
        return getString(14);
    }

    public final boolean getIs_native_ad_component() {
        return getBoolean(44);
    }

    public final String getJump_id() {
        return getString(18);
    }

    public final String getJump_page_id() {
        return getString(41);
    }

    public final int getJumpinfo_type() {
        return getInteger(0);
    }

    public final yw3 getLite_app_info() {
        return (yw3) getCustom(24);
    }

    public final MiniAppInfo getMini_app_info() {
        return (MiniAppInfo) getCustom(7);
    }

    public final NativeInfo getNative_info() {
        return (NativeInfo) getCustom(9);
    }

    public final boolean getNeed_auto_show() {
        return getBoolean(33);
    }

    public final boolean getNeed_preload() {
        return getBoolean(23);
    }

    public final gn4 getOnline_help_info() {
        return (gn4) getCustom(35);
    }

    public final String getOpen_popup_title() {
        return getString(37);
    }

    public final String getOpen_popup_wording() {
        return getString(36);
    }

    public final String getPag_icon_url() {
        return getString(32);
    }

    public final int getPosition() {
        return getInteger(20);
    }

    public final String getRecommend_reason() {
        return getString(4);
    }

    public final FinderJumpInfoRedDot getRed_dot() {
        return (FinderJumpInfoRedDot) getCustom(17);
    }

    public final int getRed_packet_type() {
        return getInteger(29);
    }

    public final String getReport_info() {
        return getString(6);
    }

    public final SchemaInfo getSchema_info() {
        return (SchemaInfo) getCustom(10);
    }

    public final int getSingle_scene_effect() {
        return getInteger(43);
    }

    public final int getSource() {
        return getInteger(11);
    }

    public final LinkedList<w26> getStyle() {
        return getList(25);
    }

    public final int getSupport_share() {
        return getInteger(22);
    }

    public final String getWording() {
        return getString(3);
    }

    public final FinderJumpInfo setBanner_type(int i16) {
        set(19, Integer.valueOf(i16));
        return this;
    }

    public final FinderJumpInfo setBusiness_category(int i16) {
        set(45, Integer.valueOf(i16));
        return this;
    }

    public final FinderJumpInfo setBusiness_sub_type(int i16) {
        set(38, Integer.valueOf(i16));
        return this;
    }

    public final FinderJumpInfo setBusiness_type(int i16) {
        set(1, Integer.valueOf(i16));
        return this;
    }

    public final FinderJumpInfo setClick_button_name(String str) {
        set(34, str);
        return this;
    }

    public final FinderJumpInfo setDelay_preload_time(int i16) {
        set(28, Integer.valueOf(i16));
        return this;
    }

    public final FinderJumpInfo setDislike(int i16) {
        set(13, Integer.valueOf(i16));
        return this;
    }

    public final FinderJumpInfo setEcs_jump_info(x5 x5Var) {
        set(42, x5Var);
        return this;
    }

    public final FinderJumpInfo setEffective_duration(int i16) {
        set(27, Integer.valueOf(i16));
        return this;
    }

    public final FinderJumpInfo setExpired_ts(int i16) {
        set(12, Integer.valueOf(i16));
        return this;
    }

    public final FinderJumpInfo setExt_buff(g gVar) {
        set(16, gVar);
        return this;
    }

    public final FinderJumpInfo setExt_info(String str) {
        set(5, str);
        return this;
    }

    public final FinderJumpInfo setExt_type(int i16) {
        set(26, Integer.valueOf(i16));
        return this;
    }

    public final FinderJumpInfo setFlutter_info(bv2 bv2Var) {
        set(39, bv2Var);
        return this;
    }

    public final FinderJumpInfo setGroup_key(String str) {
        set(30, str);
        return this;
    }

    public final FinderJumpInfo setGroup_style_type(int i16) {
        set(40, Integer.valueOf(i16));
        return this;
    }

    public final FinderJumpInfo setHtml5_info(Html5Info html5Info) {
        set(8, html5Info);
        return this;
    }

    public final FinderJumpInfo setIcon_name(String str) {
        set(21, str);
        return this;
    }

    public final FinderJumpInfo setIcon_type(int i16) {
        set(31, Integer.valueOf(i16));
        return this;
    }

    public final FinderJumpInfo setIcon_url(String str) {
        set(2, str);
        return this;
    }

    public final FinderJumpInfo setIcon_url_bg(String str) {
        set(15, str);
        return this;
    }

    public final FinderJumpInfo setIcon_url_dark(String str) {
        set(14, str);
        return this;
    }

    public final FinderJumpInfo setIs_native_ad_component(boolean z16) {
        set(44, Boolean.valueOf(z16));
        return this;
    }

    public final FinderJumpInfo setJump_id(String str) {
        set(18, str);
        return this;
    }

    public final FinderJumpInfo setJump_page_id(String str) {
        set(41, str);
        return this;
    }

    public final FinderJumpInfo setJumpinfo_type(int i16) {
        set(0, Integer.valueOf(i16));
        return this;
    }

    public final FinderJumpInfo setLite_app_info(yw3 yw3Var) {
        set(24, yw3Var);
        return this;
    }

    public final FinderJumpInfo setMini_app_info(MiniAppInfo miniAppInfo) {
        set(7, miniAppInfo);
        return this;
    }

    public final FinderJumpInfo setNative_info(NativeInfo nativeInfo) {
        set(9, nativeInfo);
        return this;
    }

    public final FinderJumpInfo setNeed_auto_show(boolean z16) {
        set(33, Boolean.valueOf(z16));
        return this;
    }

    public final FinderJumpInfo setNeed_preload(boolean z16) {
        set(23, Boolean.valueOf(z16));
        return this;
    }

    public final FinderJumpInfo setOnline_help_info(gn4 gn4Var) {
        set(35, gn4Var);
        return this;
    }

    public final FinderJumpInfo setOpen_popup_title(String str) {
        set(37, str);
        return this;
    }

    public final FinderJumpInfo setOpen_popup_wording(String str) {
        set(36, str);
        return this;
    }

    public final FinderJumpInfo setPag_icon_url(String str) {
        set(32, str);
        return this;
    }

    public final FinderJumpInfo setPosition(int i16) {
        set(20, Integer.valueOf(i16));
        return this;
    }

    public final FinderJumpInfo setRecommend_reason(String str) {
        set(4, str);
        return this;
    }

    public final FinderJumpInfo setRed_dot(FinderJumpInfoRedDot finderJumpInfoRedDot) {
        set(17, finderJumpInfoRedDot);
        return this;
    }

    public final FinderJumpInfo setRed_packet_type(int i16) {
        set(29, Integer.valueOf(i16));
        return this;
    }

    public final FinderJumpInfo setReport_info(String str) {
        set(6, str);
        return this;
    }

    public final FinderJumpInfo setSchema_info(SchemaInfo schemaInfo) {
        set(10, schemaInfo);
        return this;
    }

    public final FinderJumpInfo setSingle_scene_effect(int i16) {
        set(43, Integer.valueOf(i16));
        return this;
    }

    public final FinderJumpInfo setSource(int i16) {
        set(11, Integer.valueOf(i16));
        return this;
    }

    public final FinderJumpInfo setStyle(LinkedList<w26> linkedList) {
        set(25, linkedList);
        return this;
    }

    public final FinderJumpInfo setSupport_share(int i16) {
        set(22, Integer.valueOf(i16));
        return this;
    }

    public final FinderJumpInfo setWording(String str) {
        set(3, str);
        return this;
    }
}
