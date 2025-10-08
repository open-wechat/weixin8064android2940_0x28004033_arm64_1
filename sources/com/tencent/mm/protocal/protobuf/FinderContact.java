package com.tencent.mm.protocal.protobuf;

import com.tencent.mm.protobuf.e;
import com.tencent.mm.protobuf.j;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import java.util.LinkedList;
import wq4.au0;
import wq4.du0;
import wq4.eu0;
import wq4.fu0;
import wq4.ir0;
import wq4.iz3;
import wq4.k1;
import wq4.o51;
import wq4.rv1;
import wq4.tf2;
import wq4.wt0;

/* loaded from: classes9.dex */
public class FinderContact extends e {
    public FinderContact() {
        super(new j[]{j.c(1, d4.COL_USERNAME, 1, false, null), j.c(2, "nickname", 1, false, null), j.c(3, "headUrl", 1, false, null), j.c(4, TPReportKeys.Common.COMMON_SEQ, 3, false, new Long(0L)), j.c(5, "signature", 1, false, null), j.c(6, "followFlag", 2, false, 0), j.c(7, "followTime", 2, false, 0), j.b(8, "authInfo", 8, false, FinderAuthInfo.class, null), j.c(9, "coverImgUrl", 1, false, null), j.c(10, "spamStatus", 2, false, 0), j.c(11, "extFlag", 2, false, 0), j.b(12, "extInfo", 8, false, au0.class, null), j.c(13, "originalFlag", 2, false, 0), j.b(14, "originalInfo", 8, false, tf2.class, null), j.c(15, "liveStatus", 2, false, 0), j.b(16, "msgInfo", 8, false, eu0.class, null), j.c(17, "originalEntranceFlag", 2, false, 0), j.c(18, "liveCoverImgUrl", 1, false, null), j.c(19, "foreign_user_flag", 2, false, 0), j.b(20, "live_notice_info", 8, false, rv1.class, null), j.c(21, "loggingout_wording", 1, false, null), j.b(22, "live_info", 8, false, du0.class, null), j.c(23, "friend_follow_count", 2, false, 0), j.c(24, "fans_count", 2, false, 0), j.c(25, "wx_username_v5", 1, false, null), j.c(26, "vestNickname", 1, false, null), j.c(27, "feedCount", 2, false, 0), j.c(28, "user_mode", 2, false, 0), j.b(29, "guest_info", 8, false, o51.class, null), j.b(30, "bind_info", 8, true, ir0.class, null), j.c(31, "coverUrl", 1, false, null), j.c(32, "coverEntranceFlag", 2, false, 0), j.b(33, "achievement_info", 8, false, k1.class, null), j.b(34, "menu", 8, true, FinderJumpInfo.class, null), j.c(35, "user_flag", 2, false, 0), j.c(36, "one_time_flag", 2, false, 0), j.c(38, "status", 3, false, new Long(0L)), j.b(39, "live_room_img", 8, false, iz3.class, null), j.c(40, "additionalFlag", 3, false, new Long(0L)), j.b(43, "club_info", 8, false, wt0.class, null), j.b(44, "privacy_info", 8, false, fu0.class, null)});
        this.__printBytes = true;
    }

    public static FinderContact create() {
        return new FinderContact();
    }

    public FinderContact addElementBind_info(ir0 ir0Var) {
        addElement(29, ir0Var);
        return this;
    }

    public FinderContact addElementMenu(FinderJumpInfo finderJumpInfo) {
        addElement(33, finderJumpInfo);
        return this;
    }

    public final k1 getAchievement_info() {
        return (k1) getCustom(32);
    }

    public final long getAdditionalFlag() {
        return getLong(38);
    }

    public final FinderAuthInfo getAuthInfo() {
        return (FinderAuthInfo) getCustom(7);
    }

    public final LinkedList<ir0> getBind_info() {
        return getList(29);
    }

    public final wt0 getClub_info() {
        return (wt0) getCustom(39);
    }

    public final int getCoverEntranceFlag() {
        return getInteger(31);
    }

    public final String getCoverImgUrl() {
        return getString(8);
    }

    public final String getCoverUrl() {
        return getString(30);
    }

    public final int getExtFlag() {
        return getInteger(10);
    }

    public final au0 getExtInfo() {
        return (au0) getCustom(11);
    }

    public final int getFans_count() {
        return getInteger(23);
    }

    public final int getFeedCount() {
        return getInteger(26);
    }

    public final int getFollowFlag() {
        return getInteger(5);
    }

    public final int getFollowTime() {
        return getInteger(6);
    }

    public final int getForeign_user_flag() {
        return getInteger(18);
    }

    public final int getFriend_follow_count() {
        return getInteger(22);
    }

    public final o51 getGuest_info() {
        return (o51) getCustom(28);
    }

    public final String getHeadUrl() {
        return getString(2);
    }

    public final String getLiveCoverImgUrl() {
        return getString(17);
    }

    public final int getLiveStatus() {
        return getInteger(14);
    }

    public final du0 getLive_info() {
        return (du0) getCustom(21);
    }

    public final rv1 getLive_notice_info() {
        return (rv1) getCustom(19);
    }

    public final iz3 getLive_room_img() {
        return (iz3) getCustom(37);
    }

    public final String getLoggingout_wording() {
        return getString(20);
    }

    public final LinkedList<FinderJumpInfo> getMenu() {
        return getList(33);
    }

    public final eu0 getMsgInfo() {
        return (eu0) getCustom(15);
    }

    public final String getNickname() {
        return getString(1);
    }

    public final int getOne_time_flag() {
        return getInteger(35);
    }

    public final int getOriginalEntranceFlag() {
        return getInteger(16);
    }

    public final int getOriginalFlag() {
        return getInteger(12);
    }

    public final tf2 getOriginalInfo() {
        return (tf2) getCustom(13);
    }

    public final fu0 getPrivacy_info() {
        return (fu0) getCustom(40);
    }

    public final long getSeq() {
        return getLong(3);
    }

    public final String getSignature() {
        return getString(4);
    }

    public final int getSpamStatus() {
        return getInteger(9);
    }

    public final long getStatus() {
        return getLong(36);
    }

    public final int getUser_flag() {
        return getInteger(34);
    }

    public final int getUser_mode() {
        return getInteger(27);
    }

    public final String getUsername() {
        return getString(0);
    }

    public final String getVestNickname() {
        return getString(25);
    }

    public final String getWx_username_v5() {
        return getString(24);
    }

    public final FinderContact setAchievement_info(k1 k1Var) {
        set(32, k1Var);
        return this;
    }

    public final FinderContact setAdditionalFlag(long j16) {
        set(38, Long.valueOf(j16));
        return this;
    }

    public final FinderContact setAuthInfo(FinderAuthInfo finderAuthInfo) {
        set(7, finderAuthInfo);
        return this;
    }

    public final FinderContact setBind_info(LinkedList<ir0> linkedList) {
        set(29, linkedList);
        return this;
    }

    public final FinderContact setClub_info(wt0 wt0Var) {
        set(39, wt0Var);
        return this;
    }

    public final FinderContact setCoverEntranceFlag(int i16) {
        set(31, Integer.valueOf(i16));
        return this;
    }

    public final FinderContact setCoverImgUrl(String str) {
        set(8, str);
        return this;
    }

    public final FinderContact setCoverUrl(String str) {
        set(30, str);
        return this;
    }

    public final FinderContact setExtFlag(int i16) {
        set(10, Integer.valueOf(i16));
        return this;
    }

    public final FinderContact setExtInfo(au0 au0Var) {
        set(11, au0Var);
        return this;
    }

    public final FinderContact setFans_count(int i16) {
        set(23, Integer.valueOf(i16));
        return this;
    }

    public final FinderContact setFeedCount(int i16) {
        set(26, Integer.valueOf(i16));
        return this;
    }

    public final FinderContact setFollowFlag(int i16) {
        set(5, Integer.valueOf(i16));
        return this;
    }

    public final FinderContact setFollowTime(int i16) {
        set(6, Integer.valueOf(i16));
        return this;
    }

    public final FinderContact setForeign_user_flag(int i16) {
        set(18, Integer.valueOf(i16));
        return this;
    }

    public final FinderContact setFriend_follow_count(int i16) {
        set(22, Integer.valueOf(i16));
        return this;
    }

    public final FinderContact setGuest_info(o51 o51Var) {
        set(28, o51Var);
        return this;
    }

    public final FinderContact setHeadUrl(String str) {
        set(2, str);
        return this;
    }

    public final FinderContact setLiveCoverImgUrl(String str) {
        set(17, str);
        return this;
    }

    public final FinderContact setLiveStatus(int i16) {
        set(14, Integer.valueOf(i16));
        return this;
    }

    public final FinderContact setLive_info(du0 du0Var) {
        set(21, du0Var);
        return this;
    }

    public final FinderContact setLive_notice_info(rv1 rv1Var) {
        set(19, rv1Var);
        return this;
    }

    public final FinderContact setLive_room_img(iz3 iz3Var) {
        set(37, iz3Var);
        return this;
    }

    public final FinderContact setLoggingout_wording(String str) {
        set(20, str);
        return this;
    }

    public final FinderContact setMenu(LinkedList<FinderJumpInfo> linkedList) {
        set(33, linkedList);
        return this;
    }

    public final FinderContact setMsgInfo(eu0 eu0Var) {
        set(15, eu0Var);
        return this;
    }

    public final FinderContact setNickname(String str) {
        set(1, str);
        return this;
    }

    public final FinderContact setOne_time_flag(int i16) {
        set(35, Integer.valueOf(i16));
        return this;
    }

    public final FinderContact setOriginalEntranceFlag(int i16) {
        set(16, Integer.valueOf(i16));
        return this;
    }

    public final FinderContact setOriginalFlag(int i16) {
        set(12, Integer.valueOf(i16));
        return this;
    }

    public final FinderContact setOriginalInfo(tf2 tf2Var) {
        set(13, tf2Var);
        return this;
    }

    public final FinderContact setPrivacy_info(fu0 fu0Var) {
        set(40, fu0Var);
        return this;
    }

    public final FinderContact setSeq(long j16) {
        set(3, Long.valueOf(j16));
        return this;
    }

    public final FinderContact setSignature(String str) {
        set(4, str);
        return this;
    }

    public final FinderContact setSpamStatus(int i16) {
        set(9, Integer.valueOf(i16));
        return this;
    }

    public final FinderContact setStatus(long j16) {
        set(36, Long.valueOf(j16));
        return this;
    }

    public final FinderContact setUser_flag(int i16) {
        set(34, Integer.valueOf(i16));
        return this;
    }

    public final FinderContact setUser_mode(int i16) {
        set(27, Integer.valueOf(i16));
        return this;
    }

    public final FinderContact setUsername(String str) {
        set(0, str);
        return this;
    }

    public final FinderContact setVestNickname(String str) {
        set(25, str);
        return this;
    }

    public final FinderContact setWx_username_v5(String str) {
        set(24, str);
        return this;
    }
}
