package com.tencent.mm.protocal.protobuf;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.protobuf.e;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.protobuf.j;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes9.dex */
public class MiniAppInfo extends e {
    /* JADX WARN: Illegal instructions before constructor call */
    public MiniAppInfo() {
        Boolean bool = Boolean.FALSE;
        super(new j[]{j.c(1, ConstantsKinda.INTENT_LITEAPP_APPID, 1, false, null), j.c(2, ConstantsKinda.INTENT_LITEAPP_PATH, 1, false, null), j.c(3, "fetch_info_id", 1, false, null), j.c(4, "request_id", 1, false, null), j.c(5, "appusername", 1, false, null), j.c(6, "version_type", 2, false, 0), j.c(7, ConstantsKinda.INTENT_LITEAPP_EXTRA_DATA, 6, false, null), j.c(8, "product_path_cookie", 1, false, null), j.c(9, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), j.c(10, "hide_default_bar", 7, false, bool), j.c(11, "hide_drag_bar", 7, false, bool), j.c(12, "launch_animation_type", 2, false, 0), j.c(13, "scene_note", 1, false, null), j.c(14, "type", 2, false, 0), j.c(15, "open_extra_data", 1, false, null), j.c(16, "half_page_custom_height", 2, false, 0), j.c(17, "out_product_id", 3, false, new Long(0L)), j.c(18, "open_popup_wording", 1, false, null), j.c(19, "open_popup_title", 1, false, null), j.c(20, "tooltip_wording", 1, false, null), j.c(21, "transit_common_ux_info", 1, false, null), j.c(22, "transparent_mode", 7, false, bool)});
        this.__printBytes = true;
    }

    public static MiniAppInfo create() {
        return new MiniAppInfo();
    }

    public final String getApp_id() {
        return getString(0);
    }

    public final String getAppusername() {
        return getString(4);
    }

    public final g getExtra_data() {
        return getByteString(6);
    }

    public final String getFetch_info_id() {
        return getString(2);
    }

    public final int getHalf_page_custom_height() {
        return getInteger(15);
    }

    public final boolean getHide_default_bar() {
        return getBoolean(9);
    }

    public final boolean getHide_drag_bar() {
        return getBoolean(10);
    }

    public final int getLaunch_animation_type() {
        return getInteger(11);
    }

    public final String getOpen_extra_data() {
        return getString(14);
    }

    public final String getOpen_popup_title() {
        return getString(18);
    }

    public final String getOpen_popup_wording() {
        return getString(17);
    }

    public final long getOut_product_id() {
        return getLong(16);
    }

    public final String getPath() {
        return getString(1);
    }

    public final String getProduct_path_cookie() {
        return getString(7);
    }

    public final String getRequest_id() {
        return getString(3);
    }

    public final int getScene() {
        return getInteger(8);
    }

    public final String getScene_note() {
        return getString(12);
    }

    public final String getTooltip_wording() {
        return getString(19);
    }

    public final String getTransit_common_ux_info() {
        return getString(20);
    }

    public final boolean getTransparent_mode() {
        return getBoolean(21);
    }

    public final int getType() {
        return getInteger(13);
    }

    public final int getVersion_type() {
        return getInteger(5);
    }

    public final MiniAppInfo setApp_id(String str) {
        set(0, str);
        return this;
    }

    public final MiniAppInfo setAppusername(String str) {
        set(4, str);
        return this;
    }

    public final MiniAppInfo setExtra_data(g gVar) {
        set(6, gVar);
        return this;
    }

    public final MiniAppInfo setFetch_info_id(String str) {
        set(2, str);
        return this;
    }

    public final MiniAppInfo setHalf_page_custom_height(int i16) {
        set(15, Integer.valueOf(i16));
        return this;
    }

    public final MiniAppInfo setHide_default_bar(boolean z16) {
        set(9, Boolean.valueOf(z16));
        return this;
    }

    public final MiniAppInfo setHide_drag_bar(boolean z16) {
        set(10, Boolean.valueOf(z16));
        return this;
    }

    public final MiniAppInfo setLaunch_animation_type(int i16) {
        set(11, Integer.valueOf(i16));
        return this;
    }

    public final MiniAppInfo setOpen_extra_data(String str) {
        set(14, str);
        return this;
    }

    public final MiniAppInfo setOpen_popup_title(String str) {
        set(18, str);
        return this;
    }

    public final MiniAppInfo setOpen_popup_wording(String str) {
        set(17, str);
        return this;
    }

    public final MiniAppInfo setOut_product_id(long j16) {
        set(16, Long.valueOf(j16));
        return this;
    }

    public final MiniAppInfo setPath(String str) {
        set(1, str);
        return this;
    }

    public final MiniAppInfo setProduct_path_cookie(String str) {
        set(7, str);
        return this;
    }

    public final MiniAppInfo setRequest_id(String str) {
        set(3, str);
        return this;
    }

    public final MiniAppInfo setScene(int i16) {
        set(8, Integer.valueOf(i16));
        return this;
    }

    public final MiniAppInfo setScene_note(String str) {
        set(12, str);
        return this;
    }

    public final MiniAppInfo setTooltip_wording(String str) {
        set(19, str);
        return this;
    }

    public final MiniAppInfo setTransit_common_ux_info(String str) {
        set(20, str);
        return this;
    }

    public final MiniAppInfo setTransparent_mode(boolean z16) {
        set(21, Boolean.valueOf(z16));
        return this;
    }

    public final MiniAppInfo setType(int i16) {
        set(13, Integer.valueOf(i16));
        return this;
    }

    public final MiniAppInfo setVersion_type(int i16) {
        set(5, Integer.valueOf(i16));
        return this;
    }
}
