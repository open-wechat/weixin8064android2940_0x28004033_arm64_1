package com.tencent.mm.protocal.protobuf;

import com.tencent.mm.protobuf.e;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.protobuf.j;
import gl.d4;
import java.util.LinkedList;
import wq4.af2;
import wq4.ay0;
import wq4.bm2;
import wq4.de2;
import wq4.dj2;
import wq4.ed2;
import wq4.ee2;
import wq4.fb2;
import wq4.gf2;
import wq4.hr2;
import wq4.jp1;
import wq4.kg2;
import wq4.kj2;
import wq4.r61;
import wq4.tp0;
import wq4.yc2;
import wq4.zd2;
import wq4.zn2;

/* loaded from: classes2.dex */
public class FinderObject extends e {
    public FinderObject() {
        super(new j[]{j.c(1, d4.COL_ID, 3, false, new Long(0L)), j.c(2, "nickname", 1, false, null), j.c(3, d4.COL_USERNAME, 1, false, null), j.b(4, "objectDesc", 8, false, FinderObjectDesc.class, null), j.c(5, "createtime", 2, false, 0), j.c(6, "likeFlag", 2, false, 0), j.b(7, "likeList", 8, true, FinderCommentInfo.class, null), j.b(8, "commentList", 8, true, FinderCommentInfo.class, null), j.c(9, "forwardCount", 2, false, 0), j.b(10, "contact", 8, false, FinderContact.class, null), j.c(11, "displayidDiscarded", 1, false, null), j.c(12, "recommenderList", 1, true, null), j.c(13, "displayId", 3, false, new Long(0L)), j.c(14, "likeCount", 2, false, 0), j.c(15, "commentCount", 2, false, 0), j.c(16, "recommendReason", 1, false, null), j.c(17, "readCount", 2, false, 0), j.c(18, "deletetime", 2, false, 0), j.c(19, "commentClose", 2, false, 0), j.c(20, "refObjectFlag", 3, false, new Long(0L)), j.c(21, "refObjectId", 3, false, new Long(0L)), j.b(22, "refObjectContact", 8, false, FinderContact.class, null), j.c(23, "recommendType", 2, false, 0), j.c(24, "friendLikeCount", 2, false, 0), j.c(25, "objectNonceId", 1, false, null), j.c(26, "refObjectNonceId", 1, false, null), j.c(27, "objectStatus", 2, false, 0), j.c(28, "sendShareFavWording", 1, false, null), j.c(29, "originalFlag", 2, false, 0), j.c(30, "secondaryShowFlag", 2, false, 0), j.c(31, "tipsWording", 1, false, null), j.c(32, "orgRecommendType", 2, false, 0), j.b(33, "mentionedUserContact", 8, true, FinderContact.class, null), j.c(34, "sessionBuffer", 1, false, null), j.c(35, "warnFlag", 2, false, 0), j.c(36, "warnWording", 1, false, null), j.b(37, "liveInfo", 8, false, jp1.class, null), j.c(38, "favCount", 2, false, 0), j.c(39, "favFlag", 2, false, 0), j.c(40, "foldedFlag", 2, false, 0), j.b(41, "foldedLayout", 8, false, ay0.class, null), j.c(42, "recommendReasonType", 2, false, 0), j.c(43, "urlValidDuration", 2, false, 0), j.c(44, "forward_style", 2, false, 0), j.c(45, "posTriggerConfig", 1, false, null), j.c(46, "privateFlag", 2, false, 0), j.c(47, "msgEventFlag", 2, false, 0), j.c(48, "msgId", 1, false, null), j.c(49, "incFriendLikeCount", 2, false, 0), j.c(50, "debugMessage", 1, false, null), j.c(51, "likeBuffer", 6, false, null), j.c(52, "permissionFlag", 2, false, 0), j.c(54, "stickyTime", 2, false, 0), j.b(55, "hotTopics", 8, false, de2.class, null), j.b(56, "attachmentList", 8, false, tp0.class, null), j.c(57, "objectType", 2, false, 0), j.b(58, "snsShareInfo", 8, false, zn2.class, null), j.b(59, "web_info", 8, false, gf2.class, null), j.c(60, "follow_feed_count", 2, false, 0), j.c(61, "event_status_flag", 2, false, 0), j.c(62, "is_poi_same_city", 2, false, 0), j.c(63, "mentionedListSelected", 2, false, 0), j.c(64, "verify_info_buf", 1, false, null), j.c(65, "wx_status_ref_count", 2, false, 0), j.c(66, "wxStatusPermissionFlag", 2, false, 0), j.b(67, "adInfo", 8, false, yc2.class, null), j.b(68, "friendCommentList", 8, true, FinderCommentInfo.class, null), j.b(69, "hotWordInfo", 8, false, ee2.class, null), j.c(70, "adFlag", 2, false, 0), j.b(71, "tips_info", 8, false, hr2.class, null), j.b(72, "client_local_buffer", 8, false, ed2.class, null), j.b(73, "publisher_info", 8, false, kj2.class, null), j.c(74, "live_related_last_buffer", 6, false, null), j.c(75, "followCount", 2, false, 0), j.c(76, "cookie", 6, false, null), j.c(77, "preview_flag", 2, false, 0), j.c(78, "internal_feedback_url", 1, false, null), j.c(79, "wxa_game_export_id", 1, false, null), j.c(80, "ringtone_count", 2, false, 0), j.c(81, "wx_status_icon_id", 1, false, null), j.c(82, "friend_fav_count", 2, false, 0), j.c(83, "func_flag", 2, false, 0), j.b(85, "place_holder_info", 8, false, af2.class, null), j.b(87, "originalContact", 8, false, FinderContact.class, null), j.c(90, "inner_recommend_reason", 1, false, null), j.c(91, "block_cgi_flag", 3, false, new Long(0L)), j.b(92, "music_realtime_info", 8, false, fb2.class, null), j.c(93, "showOriginal", 7, false, Boolean.FALSE), j.b(94, "playhistory_info", 8, false, kg2.class, null), j.b(95, "finder_promotion_jumpinfo", 8, false, dj2.class, null), j.b(96, "flow_card_recommand_reason", 8, false, bm2.class, null), j.b(97, "ip_region_info", 8, false, r61.class, null), j.b(98, "object_extend", 8, false, zd2.class, null)});
        this.__printBytes = true;
    }

    public static FinderObject create() {
        return new FinderObject();
    }

    public FinderObject addElementCommentList(FinderCommentInfo finderCommentInfo) {
        addElement(7, finderCommentInfo);
        return this;
    }

    public FinderObject addElementFriendCommentList(FinderCommentInfo finderCommentInfo) {
        addElement(66, finderCommentInfo);
        return this;
    }

    public FinderObject addElementLikeList(FinderCommentInfo finderCommentInfo) {
        addElement(6, finderCommentInfo);
        return this;
    }

    public FinderObject addElementMentionedUserContact(FinderContact finderContact) {
        addElement(32, finderContact);
        return this;
    }

    public FinderObject addElementRecommenderList(String str) {
        addElement(11, str);
        return this;
    }

    public final int getAdFlag() {
        return getInteger(68);
    }

    public final yc2 getAdInfo() {
        return (yc2) getCustom(65);
    }

    public final tp0 getAttachmentList() {
        return (tp0) getCustom(54);
    }

    public final long getBlock_cgi_flag() {
        return getLong(85);
    }

    public final ed2 getClient_local_buffer() {
        return (ed2) getCustom(70);
    }

    public final int getCommentClose() {
        return getInteger(18);
    }

    public final int getCommentCount() {
        return getInteger(14);
    }

    public final LinkedList<FinderCommentInfo> getCommentList() {
        return getList(7);
    }

    public final FinderContact getContact() {
        return (FinderContact) getCustom(9);
    }

    public final g getCookie() {
        return getByteString(74);
    }

    public final int getCreatetime() {
        return getInteger(4);
    }

    public final String getDebugMessage() {
        return getString(49);
    }

    public final int getDeletetime() {
        return getInteger(17);
    }

    public final long getDisplayId() {
        return getLong(12);
    }

    public final String getDisplayidDiscarded() {
        return getString(10);
    }

    public final int getEvent_status_flag() {
        return getInteger(59);
    }

    public final int getFavCount() {
        return getInteger(37);
    }

    public final int getFavFlag() {
        return getInteger(38);
    }

    public final dj2 getFinder_promotion_jumpinfo() {
        return (dj2) getCustom(89);
    }

    public final bm2 getFlow_card_recommand_reason() {
        return (bm2) getCustom(90);
    }

    public final int getFoldedFlag() {
        return getInteger(39);
    }

    public final ay0 getFoldedLayout() {
        return (ay0) getCustom(40);
    }

    public final int getFollowCount() {
        return getInteger(73);
    }

    public final int getFollow_feed_count() {
        return getInteger(58);
    }

    public final int getForwardCount() {
        return getInteger(8);
    }

    public final int getForward_style() {
        return getInteger(43);
    }

    public final LinkedList<FinderCommentInfo> getFriendCommentList() {
        return getList(66);
    }

    public final int getFriendLikeCount() {
        return getInteger(23);
    }

    public final int getFriend_fav_count() {
        return getInteger(80);
    }

    public final int getFunc_flag() {
        return getInteger(81);
    }

    public final de2 getHotTopics() {
        return (de2) getCustom(53);
    }

    public final ee2 getHotWordInfo() {
        return (ee2) getCustom(67);
    }

    public final long getId() {
        return getLong(0);
    }

    public final int getIncFriendLikeCount() {
        return getInteger(48);
    }

    public final String getInner_recommend_reason() {
        return getString(84);
    }

    public final String getInternal_feedback_url() {
        return getString(76);
    }

    public final r61 getIp_region_info() {
        return (r61) getCustom(91);
    }

    public final int getIs_poi_same_city() {
        return getInteger(60);
    }

    public final g getLikeBuffer() {
        return getByteString(50);
    }

    public final int getLikeCount() {
        return getInteger(13);
    }

    public final int getLikeFlag() {
        return getInteger(5);
    }

    public final LinkedList<FinderCommentInfo> getLikeList() {
        return getList(6);
    }

    public final jp1 getLiveInfo() {
        return (jp1) getCustom(36);
    }

    public final g getLive_related_last_buffer() {
        return getByteString(72);
    }

    public final int getMentionedListSelected() {
        return getInteger(61);
    }

    public final LinkedList<FinderContact> getMentionedUserContact() {
        return getList(32);
    }

    public final int getMsgEventFlag() {
        return getInteger(46);
    }

    public final String getMsgId() {
        return getString(47);
    }

    public final fb2 getMusic_realtime_info() {
        return (fb2) getCustom(86);
    }

    public final String getNickname() {
        return getString(1);
    }

    public final FinderObjectDesc getObjectDesc() {
        return (FinderObjectDesc) getCustom(3);
    }

    public final String getObjectNonceId() {
        return getString(24);
    }

    public final int getObjectStatus() {
        return getInteger(26);
    }

    public final int getObjectType() {
        return getInteger(55);
    }

    public final zd2 getObject_extend() {
        return (zd2) getCustom(92);
    }

    public final int getOrgRecommendType() {
        return getInteger(31);
    }

    public final FinderContact getOriginalContact() {
        return (FinderContact) getCustom(83);
    }

    public final int getOriginalFlag() {
        return getInteger(28);
    }

    public final int getPermissionFlag() {
        return getInteger(51);
    }

    public final af2 getPlace_holder_info() {
        return (af2) getCustom(82);
    }

    public final kg2 getPlayhistory_info() {
        return (kg2) getCustom(88);
    }

    public final String getPosTriggerConfig() {
        return getString(44);
    }

    public final int getPreview_flag() {
        return getInteger(75);
    }

    public final int getPrivateFlag() {
        return getInteger(45);
    }

    public final kj2 getPublisher_info() {
        return (kj2) getCustom(71);
    }

    public final int getReadCount() {
        return getInteger(16);
    }

    public final String getRecommendReason() {
        return getString(15);
    }

    public final int getRecommendReasonType() {
        return getInteger(41);
    }

    public final int getRecommendType() {
        return getInteger(22);
    }

    public final LinkedList<String> getRecommenderList() {
        return getList(11);
    }

    public final FinderContact getRefObjectContact() {
        return (FinderContact) getCustom(21);
    }

    public final long getRefObjectFlag() {
        return getLong(19);
    }

    public final long getRefObjectId() {
        return getLong(20);
    }

    public final String getRefObjectNonceId() {
        return getString(25);
    }

    public final int getRingtone_count() {
        return getInteger(78);
    }

    public final int getSecondaryShowFlag() {
        return getInteger(29);
    }

    public final String getSendShareFavWording() {
        return getString(27);
    }

    public final String getSessionBuffer() {
        return getString(33);
    }

    public final boolean getShowOriginal() {
        return getBoolean(87);
    }

    public final zn2 getSnsShareInfo() {
        return (zn2) getCustom(56);
    }

    public final int getStickyTime() {
        return getInteger(52);
    }

    public final String getTipsWording() {
        return getString(30);
    }

    public final hr2 getTips_info() {
        return (hr2) getCustom(69);
    }

    public final int getUrlValidDuration() {
        return getInteger(42);
    }

    public final String getUsername() {
        return getString(2);
    }

    public final String getVerify_info_buf() {
        return getString(62);
    }

    public final int getWarnFlag() {
        return getInteger(34);
    }

    public final String getWarnWording() {
        return getString(35);
    }

    public final gf2 getWeb_info() {
        return (gf2) getCustom(57);
    }

    public final int getWxStatusPermissionFlag() {
        return getInteger(64);
    }

    public final String getWx_status_icon_id() {
        return getString(79);
    }

    public final int getWx_status_ref_count() {
        return getInteger(63);
    }

    public final String getWxa_game_export_id() {
        return getString(77);
    }

    public final FinderObject setAdFlag(int i16) {
        set(68, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setAdInfo(yc2 yc2Var) {
        set(65, yc2Var);
        return this;
    }

    public final FinderObject setAttachmentList(tp0 tp0Var) {
        set(54, tp0Var);
        return this;
    }

    public final FinderObject setBlock_cgi_flag(long j16) {
        set(85, Long.valueOf(j16));
        return this;
    }

    public final FinderObject setClient_local_buffer(ed2 ed2Var) {
        set(70, ed2Var);
        return this;
    }

    public final FinderObject setCommentClose(int i16) {
        set(18, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setCommentCount(int i16) {
        set(14, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setCommentList(LinkedList<FinderCommentInfo> linkedList) {
        set(7, linkedList);
        return this;
    }

    public final FinderObject setContact(FinderContact finderContact) {
        set(9, finderContact);
        return this;
    }

    public final FinderObject setCookie(g gVar) {
        set(74, gVar);
        return this;
    }

    public final FinderObject setCreatetime(int i16) {
        set(4, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setDebugMessage(String str) {
        set(49, str);
        return this;
    }

    public final FinderObject setDeletetime(int i16) {
        set(17, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setDisplayId(long j16) {
        set(12, Long.valueOf(j16));
        return this;
    }

    public final FinderObject setDisplayidDiscarded(String str) {
        set(10, str);
        return this;
    }

    public final FinderObject setEvent_status_flag(int i16) {
        set(59, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setFavCount(int i16) {
        set(37, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setFavFlag(int i16) {
        set(38, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setFinder_promotion_jumpinfo(dj2 dj2Var) {
        set(89, dj2Var);
        return this;
    }

    public final FinderObject setFlow_card_recommand_reason(bm2 bm2Var) {
        set(90, bm2Var);
        return this;
    }

    public final FinderObject setFoldedFlag(int i16) {
        set(39, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setFoldedLayout(ay0 ay0Var) {
        set(40, ay0Var);
        return this;
    }

    public final FinderObject setFollowCount(int i16) {
        set(73, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setFollow_feed_count(int i16) {
        set(58, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setForwardCount(int i16) {
        set(8, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setForward_style(int i16) {
        set(43, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setFriendCommentList(LinkedList<FinderCommentInfo> linkedList) {
        set(66, linkedList);
        return this;
    }

    public final FinderObject setFriendLikeCount(int i16) {
        set(23, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setFriend_fav_count(int i16) {
        set(80, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setFunc_flag(int i16) {
        set(81, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setHotTopics(de2 de2Var) {
        set(53, de2Var);
        return this;
    }

    public final FinderObject setHotWordInfo(ee2 ee2Var) {
        set(67, ee2Var);
        return this;
    }

    public final FinderObject setId(long j16) {
        set(0, Long.valueOf(j16));
        return this;
    }

    public final FinderObject setIncFriendLikeCount(int i16) {
        set(48, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setInner_recommend_reason(String str) {
        set(84, str);
        return this;
    }

    public final FinderObject setInternal_feedback_url(String str) {
        set(76, str);
        return this;
    }

    public final FinderObject setIp_region_info(r61 r61Var) {
        set(91, r61Var);
        return this;
    }

    public final FinderObject setIs_poi_same_city(int i16) {
        set(60, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setLikeBuffer(g gVar) {
        set(50, gVar);
        return this;
    }

    public final FinderObject setLikeCount(int i16) {
        set(13, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setLikeFlag(int i16) {
        set(5, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setLikeList(LinkedList<FinderCommentInfo> linkedList) {
        set(6, linkedList);
        return this;
    }

    public final FinderObject setLiveInfo(jp1 jp1Var) {
        set(36, jp1Var);
        return this;
    }

    public final FinderObject setLive_related_last_buffer(g gVar) {
        set(72, gVar);
        return this;
    }

    public final FinderObject setMentionedListSelected(int i16) {
        set(61, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setMentionedUserContact(LinkedList<FinderContact> linkedList) {
        set(32, linkedList);
        return this;
    }

    public final FinderObject setMsgEventFlag(int i16) {
        set(46, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setMsgId(String str) {
        set(47, str);
        return this;
    }

    public final FinderObject setMusic_realtime_info(fb2 fb2Var) {
        set(86, fb2Var);
        return this;
    }

    public final FinderObject setNickname(String str) {
        set(1, str);
        return this;
    }

    public final FinderObject setObjectDesc(FinderObjectDesc finderObjectDesc) {
        set(3, finderObjectDesc);
        return this;
    }

    public final FinderObject setObjectNonceId(String str) {
        set(24, str);
        return this;
    }

    public final FinderObject setObjectStatus(int i16) {
        set(26, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setObjectType(int i16) {
        set(55, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setObject_extend(zd2 zd2Var) {
        set(92, zd2Var);
        return this;
    }

    public final FinderObject setOrgRecommendType(int i16) {
        set(31, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setOriginalContact(FinderContact finderContact) {
        set(83, finderContact);
        return this;
    }

    public final FinderObject setOriginalFlag(int i16) {
        set(28, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setPermissionFlag(int i16) {
        set(51, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setPlace_holder_info(af2 af2Var) {
        set(82, af2Var);
        return this;
    }

    public final FinderObject setPlayhistory_info(kg2 kg2Var) {
        set(88, kg2Var);
        return this;
    }

    public final FinderObject setPosTriggerConfig(String str) {
        set(44, str);
        return this;
    }

    public final FinderObject setPreview_flag(int i16) {
        set(75, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setPrivateFlag(int i16) {
        set(45, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setPublisher_info(kj2 kj2Var) {
        set(71, kj2Var);
        return this;
    }

    public final FinderObject setReadCount(int i16) {
        set(16, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setRecommendReason(String str) {
        set(15, str);
        return this;
    }

    public final FinderObject setRecommendReasonType(int i16) {
        set(41, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setRecommendType(int i16) {
        set(22, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setRecommenderList(LinkedList<String> linkedList) {
        set(11, linkedList);
        return this;
    }

    public final FinderObject setRefObjectContact(FinderContact finderContact) {
        set(21, finderContact);
        return this;
    }

    public final FinderObject setRefObjectFlag(long j16) {
        set(19, Long.valueOf(j16));
        return this;
    }

    public final FinderObject setRefObjectId(long j16) {
        set(20, Long.valueOf(j16));
        return this;
    }

    public final FinderObject setRefObjectNonceId(String str) {
        set(25, str);
        return this;
    }

    public final FinderObject setRingtone_count(int i16) {
        set(78, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setSecondaryShowFlag(int i16) {
        set(29, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setSendShareFavWording(String str) {
        set(27, str);
        return this;
    }

    public final FinderObject setSessionBuffer(String str) {
        set(33, str);
        return this;
    }

    public final FinderObject setShowOriginal(boolean z16) {
        set(87, Boolean.valueOf(z16));
        return this;
    }

    public final FinderObject setSnsShareInfo(zn2 zn2Var) {
        set(56, zn2Var);
        return this;
    }

    public final FinderObject setStickyTime(int i16) {
        set(52, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setTipsWording(String str) {
        set(30, str);
        return this;
    }

    public final FinderObject setTips_info(hr2 hr2Var) {
        set(69, hr2Var);
        return this;
    }

    public final FinderObject setUrlValidDuration(int i16) {
        set(42, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setUsername(String str) {
        set(2, str);
        return this;
    }

    public final FinderObject setVerify_info_buf(String str) {
        set(62, str);
        return this;
    }

    public final FinderObject setWarnFlag(int i16) {
        set(34, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setWarnWording(String str) {
        set(35, str);
        return this;
    }

    public final FinderObject setWeb_info(gf2 gf2Var) {
        set(57, gf2Var);
        return this;
    }

    public final FinderObject setWxStatusPermissionFlag(int i16) {
        set(64, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setWx_status_icon_id(String str) {
        set(79, str);
        return this;
    }

    public final FinderObject setWx_status_ref_count(int i16) {
        set(63, Integer.valueOf(i16));
        return this;
    }

    public final FinderObject setWxa_game_export_id(String str) {
        set(77, str);
        return this;
    }
}
