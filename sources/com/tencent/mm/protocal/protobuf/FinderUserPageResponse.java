package com.tencent.mm.protocal.protobuf;

import com.tencent.map.geolocation.sapp.TencentLocationListener;
import com.tencent.mm.protobuf.e;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.protobuf.j;
import java.util.LinkedList;
import wq4.a92;
import wq4.eb2;
import wq4.gu2;
import wq4.jj2;
import wq4.kc2;
import wq4.kd;
import wq4.ls0;
import wq4.lt2;
import wq4.m71;
import wq4.mo3;
import wq4.n71;
import wq4.ni2;
import wq4.nr0;
import wq4.qf2;
import wq4.qm0;
import wq4.r61;
import wq4.rk4;
import wq4.rv1;
import wq4.s72;
import wq4.sv1;
import wq4.sw0;
import wq4.ts0;
import wq4.va1;
import wq4.vr2;
import wq4.xs2;
import wq4.yi2;
import wq4.zq4;

/* loaded from: classes2.dex */
public class FinderUserPageResponse extends e implements mo3 {
    public FinderUserPageResponse() {
        super(new j[]{j.b(1, "BaseResponse", 8, false, kd.class, null), j.b(2, "object", 8, true, FinderObject.class, null), j.c(3, "firstPageMD5", 1, false, null), j.b(5, "contact", 8, false, FinderContact.class, null), j.c(6, "feedsCount", 2, false, 0), j.c(7, "continueFlag", 2, false, 0), j.b(8, "verifyInfo", 8, false, kc2.class, null), j.c(9, "fansCount", 2, false, 0), j.c(10, "lastBuffer", 6, false, null), j.c(11, "friendFollowCount", 2, false, 0), j.c(12, "userTags", 1, true, null), j.c(13, "originalEntranceFlag", 2, false, 0), j.b(14, "entranceInfo", 8, false, zq4.class, null), j.b(15, "preloadInfo", 8, false, ni2.class, null), j.b(16, "liveObjects", 8, true, FinderObject.class, null), j.c(17, "privateLock", 2, false, 0), j.b(18, "wxaShopInfo", 8, false, gu2.class, null), j.b(19, "liveNoticeInfo", 8, false, rv1.class, null), j.b(20, "usualTopics", 8, true, vr2.class, null), j.c(22, "logout_lock", 2, false, 0), j.c(23, "acct_detail_entrance", 1, false, null), j.c(24, "loggingout_wording", 1, false, null), j.b(25, "poi_info", 8, false, xs2.class, null), j.c(26, "logout_url", 1, false, null), j.b(27, "biz_info", 8, false, nr0.class, null), j.b(28, "eventInfoList", 8, true, sw0.class, null), j.b(29, "just_watch", 8, false, m71.class, null), j.b(30, "live_notice_list_info", 8, false, sv1.class, null), j.b(31, "jump_info", 8, true, FinderJumpInfo.class, null), j.c(33, "has_acct_recommend", 7, false, Boolean.FALSE), j.b(34, "anchor_stat", 8, false, va1.class, null), j.b(35, "ip_region_info", 8, false, r61.class, null), j.b(36, "mcn_info", 8, false, s72.class, null), j.c(37, "preload_expire_time", 2, false, 0), j.c(38, "mv_object_move_flag", 2, false, 0), j.c(39, "preload_buffer", 1, false, null), j.b(40, "collection_list_info", 8, false, ts0.class, null), j.b(41, "attr_region_info", 8, false, r61.class, null), j.b(42, "club_info", 8, false, ls0.class, null), j.b(43, "original_info", 8, false, qf2.class, null), j.b(44, "product_info", 8, false, FinderJumpInfo.class, null), j.c(45, "feeds_global_fav_count", 2, false, 0), j.c(46, "feeds_fav_count", 2, false, 0), j.b(47, "layout_config", 8, false, n71.class, null), j.b(48, "profile_banner", 8, false, yi2.class, null), j.c(50, "feeds_chatroom_push_count", 2, false, 0), j.b(51, "show_info", 8, false, jj2.class, null), j.b(52, TencentLocationListener.RADIO, 8, false, eb2.class, null), j.b(53, "mile_stone", 8, false, a92.class, null), j.b(54, "feed_brief_info", 8, false, qm0.class, null), j.b(55, "ad_info", 8, false, lt2.class, null), j.c(56, "member_status", 2, false, 0), j.c(57, "feeds_like_count", 2, false, 0), j.c(58, "feeds_forward_count", 2, false, 0), j.c(59, "up_continue_flag", 2, false, 0), j.c(60, "up_lastbuffer", 6, false, null), j.c(61, "window_product_url", 1, false, null), j.b(62, "next_live_notification_button", 8, false, rk4.class, null)});
        this.__printBytes = true;
    }

    public static FinderUserPageResponse create() {
        return new FinderUserPageResponse();
    }

    public FinderUserPageResponse addElementEventInfoList(sw0 sw0Var) {
        addElement(25, sw0Var);
        return this;
    }

    public FinderUserPageResponse addElementJump_info(FinderJumpInfo finderJumpInfo) {
        addElement(28, finderJumpInfo);
        return this;
    }

    public FinderUserPageResponse addElementLiveObjects(FinderObject finderObject) {
        addElement(14, finderObject);
        return this;
    }

    public FinderUserPageResponse addElementObject(FinderObject finderObject) {
        addElement(1, finderObject);
        return this;
    }

    public FinderUserPageResponse addElementUserTags(String str) {
        addElement(10, str);
        return this;
    }

    public FinderUserPageResponse addElementUsualTopics(vr2 vr2Var) {
        addElement(18, vr2Var);
        return this;
    }

    public final String getAcct_detail_entrance() {
        return getString(20);
    }

    public final lt2 getAd_info() {
        return (lt2) getCustom(50);
    }

    public final va1 getAnchor_stat() {
        return (va1) getCustom(30);
    }

    public final r61 getAttr_region_info() {
        return (r61) getCustom(37);
    }

    @Override // wq4.mo3
    public final kd getBaseResponse() {
        return (kd) getCustom(0);
    }

    public final nr0 getBiz_info() {
        return (nr0) getCustom(24);
    }

    public final ls0 getClub_info() {
        return (ls0) getCustom(38);
    }

    public final ts0 getCollection_list_info() {
        return (ts0) getCustom(36);
    }

    public final FinderContact getContact() {
        return (FinderContact) getCustom(3);
    }

    public final int getContinueFlag() {
        return getInteger(5);
    }

    public final zq4 getEntranceInfo() {
        return (zq4) getCustom(12);
    }

    public final LinkedList<sw0> getEventInfoList() {
        return getList(25);
    }

    public final int getFansCount() {
        return getInteger(7);
    }

    public final qm0 getFeed_brief_info() {
        return (qm0) getCustom(49);
    }

    public final int getFeedsCount() {
        return getInteger(4);
    }

    public final int getFeeds_chatroom_push_count() {
        return getInteger(45);
    }

    public final int getFeeds_fav_count() {
        return getInteger(42);
    }

    public final int getFeeds_forward_count() {
        return getInteger(53);
    }

    public final int getFeeds_global_fav_count() {
        return getInteger(41);
    }

    public final int getFeeds_like_count() {
        return getInteger(52);
    }

    public final String getFirstPageMD5() {
        return getString(2);
    }

    public final int getFriendFollowCount() {
        return getInteger(9);
    }

    public final boolean getHas_acct_recommend() {
        return getBoolean(29);
    }

    public final r61 getIp_region_info() {
        return (r61) getCustom(31);
    }

    public final LinkedList<FinderJumpInfo> getJump_info() {
        return getList(28);
    }

    public final m71 getJust_watch() {
        return (m71) getCustom(26);
    }

    public final g getLastBuffer() {
        return getByteString(8);
    }

    public final n71 getLayout_config() {
        return (n71) getCustom(43);
    }

    public final rv1 getLiveNoticeInfo() {
        return (rv1) getCustom(17);
    }

    public final LinkedList<FinderObject> getLiveObjects() {
        return getList(14);
    }

    public final sv1 getLive_notice_list_info() {
        return (sv1) getCustom(27);
    }

    public final String getLoggingout_wording() {
        return getString(21);
    }

    public final int getLogout_lock() {
        return getInteger(19);
    }

    public final String getLogout_url() {
        return getString(23);
    }

    public final s72 getMcn_info() {
        return (s72) getCustom(32);
    }

    public final int getMember_status() {
        return getInteger(51);
    }

    public final a92 getMile_stone() {
        return (a92) getCustom(48);
    }

    public final int getMv_object_move_flag() {
        return getInteger(34);
    }

    public final rk4 getNext_live_notification_button() {
        return (rk4) getCustom(57);
    }

    public final LinkedList<FinderObject> getObject() {
        return getList(1);
    }

    public final int getOriginalEntranceFlag() {
        return getInteger(11);
    }

    public final qf2 getOriginal_info() {
        return (qf2) getCustom(39);
    }

    public final xs2 getPoi_info() {
        return (xs2) getCustom(22);
    }

    public final ni2 getPreloadInfo() {
        return (ni2) getCustom(13);
    }

    public final String getPreload_buffer() {
        return getString(35);
    }

    public final int getPreload_expire_time() {
        return getInteger(33);
    }

    public final int getPrivateLock() {
        return getInteger(15);
    }

    public final FinderJumpInfo getProduct_info() {
        return (FinderJumpInfo) getCustom(40);
    }

    public final yi2 getProfile_banner() {
        return (yi2) getCustom(44);
    }

    public final eb2 getRadio() {
        return (eb2) getCustom(47);
    }

    public final jj2 getShow_info() {
        return (jj2) getCustom(46);
    }

    public final int getUp_continue_flag() {
        return getInteger(54);
    }

    public final g getUp_lastbuffer() {
        return getByteString(55);
    }

    public final LinkedList<String> getUserTags() {
        return getList(10);
    }

    public final LinkedList<vr2> getUsualTopics() {
        return getList(18);
    }

    public final kc2 getVerifyInfo() {
        return (kc2) getCustom(6);
    }

    public final String getWindow_product_url() {
        return getString(56);
    }

    public final gu2 getWxaShopInfo() {
        return (gu2) getCustom(16);
    }

    public final FinderUserPageResponse setAcct_detail_entrance(String str) {
        set(20, str);
        return this;
    }

    public final FinderUserPageResponse setAd_info(lt2 lt2Var) {
        set(50, lt2Var);
        return this;
    }

    public final FinderUserPageResponse setAnchor_stat(va1 va1Var) {
        set(30, va1Var);
        return this;
    }

    public final FinderUserPageResponse setAttr_region_info(r61 r61Var) {
        set(37, r61Var);
        return this;
    }

    public final FinderUserPageResponse setBiz_info(nr0 nr0Var) {
        set(24, nr0Var);
        return this;
    }

    public final FinderUserPageResponse setClub_info(ls0 ls0Var) {
        set(38, ls0Var);
        return this;
    }

    public final FinderUserPageResponse setCollection_list_info(ts0 ts0Var) {
        set(36, ts0Var);
        return this;
    }

    public final FinderUserPageResponse setContact(FinderContact finderContact) {
        set(3, finderContact);
        return this;
    }

    public final FinderUserPageResponse setContinueFlag(int i16) {
        set(5, Integer.valueOf(i16));
        return this;
    }

    public final FinderUserPageResponse setEntranceInfo(zq4 zq4Var) {
        set(12, zq4Var);
        return this;
    }

    public final FinderUserPageResponse setEventInfoList(LinkedList<sw0> linkedList) {
        set(25, linkedList);
        return this;
    }

    public final FinderUserPageResponse setFansCount(int i16) {
        set(7, Integer.valueOf(i16));
        return this;
    }

    public final FinderUserPageResponse setFeed_brief_info(qm0 qm0Var) {
        set(49, qm0Var);
        return this;
    }

    public final FinderUserPageResponse setFeedsCount(int i16) {
        set(4, Integer.valueOf(i16));
        return this;
    }

    public final FinderUserPageResponse setFeeds_chatroom_push_count(int i16) {
        set(45, Integer.valueOf(i16));
        return this;
    }

    public final FinderUserPageResponse setFeeds_fav_count(int i16) {
        set(42, Integer.valueOf(i16));
        return this;
    }

    public final FinderUserPageResponse setFeeds_forward_count(int i16) {
        set(53, Integer.valueOf(i16));
        return this;
    }

    public final FinderUserPageResponse setFeeds_global_fav_count(int i16) {
        set(41, Integer.valueOf(i16));
        return this;
    }

    public final FinderUserPageResponse setFeeds_like_count(int i16) {
        set(52, Integer.valueOf(i16));
        return this;
    }

    public final FinderUserPageResponse setFirstPageMD5(String str) {
        set(2, str);
        return this;
    }

    public final FinderUserPageResponse setFriendFollowCount(int i16) {
        set(9, Integer.valueOf(i16));
        return this;
    }

    public final FinderUserPageResponse setHas_acct_recommend(boolean z16) {
        set(29, Boolean.valueOf(z16));
        return this;
    }

    public final FinderUserPageResponse setIp_region_info(r61 r61Var) {
        set(31, r61Var);
        return this;
    }

    public final FinderUserPageResponse setJump_info(LinkedList<FinderJumpInfo> linkedList) {
        set(28, linkedList);
        return this;
    }

    public final FinderUserPageResponse setJust_watch(m71 m71Var) {
        set(26, m71Var);
        return this;
    }

    public final FinderUserPageResponse setLastBuffer(g gVar) {
        set(8, gVar);
        return this;
    }

    public final FinderUserPageResponse setLayout_config(n71 n71Var) {
        set(43, n71Var);
        return this;
    }

    public final FinderUserPageResponse setLiveNoticeInfo(rv1 rv1Var) {
        set(17, rv1Var);
        return this;
    }

    public final FinderUserPageResponse setLiveObjects(LinkedList<FinderObject> linkedList) {
        set(14, linkedList);
        return this;
    }

    public final FinderUserPageResponse setLive_notice_list_info(sv1 sv1Var) {
        set(27, sv1Var);
        return this;
    }

    public final FinderUserPageResponse setLoggingout_wording(String str) {
        set(21, str);
        return this;
    }

    public final FinderUserPageResponse setLogout_lock(int i16) {
        set(19, Integer.valueOf(i16));
        return this;
    }

    public final FinderUserPageResponse setLogout_url(String str) {
        set(23, str);
        return this;
    }

    public final FinderUserPageResponse setMcn_info(s72 s72Var) {
        set(32, s72Var);
        return this;
    }

    public final FinderUserPageResponse setMember_status(int i16) {
        set(51, Integer.valueOf(i16));
        return this;
    }

    public final FinderUserPageResponse setMile_stone(a92 a92Var) {
        set(48, a92Var);
        return this;
    }

    public final FinderUserPageResponse setMv_object_move_flag(int i16) {
        set(34, Integer.valueOf(i16));
        return this;
    }

    public final FinderUserPageResponse setNext_live_notification_button(rk4 rk4Var) {
        set(57, rk4Var);
        return this;
    }

    public final FinderUserPageResponse setObject(LinkedList<FinderObject> linkedList) {
        set(1, linkedList);
        return this;
    }

    public final FinderUserPageResponse setOriginalEntranceFlag(int i16) {
        set(11, Integer.valueOf(i16));
        return this;
    }

    public final FinderUserPageResponse setOriginal_info(qf2 qf2Var) {
        set(39, qf2Var);
        return this;
    }

    public final FinderUserPageResponse setPoi_info(xs2 xs2Var) {
        set(22, xs2Var);
        return this;
    }

    public final FinderUserPageResponse setPreloadInfo(ni2 ni2Var) {
        set(13, ni2Var);
        return this;
    }

    public final FinderUserPageResponse setPreload_buffer(String str) {
        set(35, str);
        return this;
    }

    public final FinderUserPageResponse setPreload_expire_time(int i16) {
        set(33, Integer.valueOf(i16));
        return this;
    }

    public final FinderUserPageResponse setPrivateLock(int i16) {
        set(15, Integer.valueOf(i16));
        return this;
    }

    public final FinderUserPageResponse setProduct_info(FinderJumpInfo finderJumpInfo) {
        set(40, finderJumpInfo);
        return this;
    }

    public final FinderUserPageResponse setProfile_banner(yi2 yi2Var) {
        set(44, yi2Var);
        return this;
    }

    public final FinderUserPageResponse setRadio(eb2 eb2Var) {
        set(47, eb2Var);
        return this;
    }

    public final FinderUserPageResponse setShow_info(jj2 jj2Var) {
        set(46, jj2Var);
        return this;
    }

    public final FinderUserPageResponse setUp_continue_flag(int i16) {
        set(54, Integer.valueOf(i16));
        return this;
    }

    public final FinderUserPageResponse setUp_lastbuffer(g gVar) {
        set(55, gVar);
        return this;
    }

    public final FinderUserPageResponse setUserTags(LinkedList<String> linkedList) {
        set(10, linkedList);
        return this;
    }

    public final FinderUserPageResponse setUsualTopics(LinkedList<vr2> linkedList) {
        set(18, linkedList);
        return this;
    }

    public final FinderUserPageResponse setVerifyInfo(kc2 kc2Var) {
        set(6, kc2Var);
        return this;
    }

    public final FinderUserPageResponse setWindow_product_url(String str) {
        set(56, str);
        return this;
    }

    public final FinderUserPageResponse setWxaShopInfo(gu2 gu2Var) {
        set(16, gu2Var);
        return this;
    }

    @Override // wq4.mo3
    public final FinderUserPageResponse setBaseResponse(kd kdVar) {
        set(0, kdVar);
        return this;
    }
}
