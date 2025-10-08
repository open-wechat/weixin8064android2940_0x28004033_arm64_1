package com.tencent.mm.protocal.protobuf;

import com.tencent.mm.protobuf.e;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.protobuf.j;
import gl.d4;
import java.util.LinkedList;
import oa.b;
import wq4.et0;
import wq4.eu0;
import wq4.f30;
import wq4.ft0;
import wq4.gb;
import wq4.h30;
import wq4.it0;
import wq4.j30;
import wq4.jt0;
import wq4.p61;
import wq4.r61;
import wq4.z20;

/* loaded from: classes2.dex */
public class FinderCommentInfo extends e {
    public FinderCommentInfo() {
        super(new j[]{j.c(1, d4.COL_USERNAME, 1, false, null), j.c(2, "nickname", 1, false, null), j.c(3, "content", 1, false, null), j.c(4, "commentId", 3, false, new Long(0L)), j.c(5, "replyCommentId", 3, false, new Long(0L)), j.c(6, "deleteFlag", 2, false, 0), j.c(7, "headUrl", 1, false, null), j.b(8, "levelTwoComment", 8, true, FinderCommentInfo.class, null), j.c(9, "createtime", 3, false, new Long(0L)), j.c(10, "replyNickname", 1, false, null), j.c(11, "displayidDiscarded", 1, false, null), j.c(12, "likeFlag", 2, false, 0), j.c(13, "likeCount", 2, false, 0), j.c(14, "displayid", 3, false, new Long(0L)), j.c(15, "expandCommentCount", 2, false, 0), j.c(16, "lastBuffer", 6, false, null), j.c(17, "continueFlag", 2, false, 0), j.c(18, "displayFlag", 2, false, 0), j.c(19, "blacklist_flag", 2, false, 0), j.c(20, "reply_content", 1, false, null), j.c(21, "reply_username", 1, false, null), j.c(22, "client_id", 1, false, null), j.c(23, "upContinueFlag", 2, false, 0), j.c(24, "replyBlacklistFlag", 2, false, 0), j.c(25, "extFlag", 2, false, 0), j.c(26, "unreadFlag", 2, false, 0), j.b(27, "msgInfo", 8, false, eu0.class, null), j.b(28, "author_contact", 8, false, FinderContact.class, null), j.b(29, "reply_contact", 8, false, FinderContact.class, null), j.c(30, b.CONTENT_TYPE, 2, false, 0), j.b(31, "content_info", 8, false, z20.class, null), j.c(32, "report_json", 1, false, null), j.c(33, "dislike_flag", 2, false, 0), j.c(34, "dislike_count", 2, false, 0), j.b(35, "ip_region_info", 8, false, r61.class, null), j.b(36, "search_keyword_info", 8, true, ft0.class, null), j.c(37, "replaced_content", 1, false, null), j.b(38, "advertisement_info", 8, false, et0.class, null), j.c(39, "comment_type", 2, false, 0), j.c(40, "chatroom_member_nickname", 1, false, null), j.b(41, "ref_feed_jump_info", 8, false, h30.class, null), j.b(42, "mentioned_user_info", 8, true, it0.class, null), j.b(43, "ref_product_jump_info", 8, false, j30.class, null), j.b(45, "interaction_label_list", 8, true, p61.class, null), j.b(46, "promotion_info", 8, false, jt0.class, null), j.c(47, "recommend_flag", 2, false, 0), j.c(48, "recommend_count", 2, false, 0), j.b(49, "friend_recommend_list", 8, false, f30.class, null), j.b(50, "author_reaction_info", 8, false, gb.class, null), j.c(52, "thank_flag", 2, false, 0)});
        this.__printBytes = true;
    }

    public static FinderCommentInfo create() {
        return new FinderCommentInfo();
    }

    public FinderCommentInfo addElementInteraction_label_list(p61 p61Var) {
        addElement(43, p61Var);
        return this;
    }

    public FinderCommentInfo addElementLevelTwoComment(FinderCommentInfo finderCommentInfo) {
        addElement(7, finderCommentInfo);
        return this;
    }

    public FinderCommentInfo addElementMentioned_user_info(it0 it0Var) {
        addElement(41, it0Var);
        return this;
    }

    public FinderCommentInfo addElementSearch_keyword_info(ft0 ft0Var) {
        addElement(35, ft0Var);
        return this;
    }

    public final et0 getAdvertisement_info() {
        return (et0) getCustom(37);
    }

    public final FinderContact getAuthor_contact() {
        return (FinderContact) getCustom(27);
    }

    public final gb getAuthor_reaction_info() {
        return (gb) getCustom(48);
    }

    public final int getBlacklist_flag() {
        return getInteger(18);
    }

    public final String getChatroom_member_nickname() {
        return getString(39);
    }

    public final String getClient_id() {
        return getString(21);
    }

    public final long getCommentId() {
        return getLong(3);
    }

    public final int getComment_type() {
        return getInteger(38);
    }

    public final String getContent() {
        return getString(2);
    }

    public final z20 getContent_info() {
        return (z20) getCustom(30);
    }

    public final int getContent_type() {
        return getInteger(29);
    }

    public final int getContinueFlag() {
        return getInteger(16);
    }

    public final long getCreatetime() {
        return getLong(8);
    }

    public final int getDeleteFlag() {
        return getInteger(5);
    }

    public final int getDislike_count() {
        return getInteger(33);
    }

    public final int getDislike_flag() {
        return getInteger(32);
    }

    public final int getDisplayFlag() {
        return getInteger(17);
    }

    public final long getDisplayid() {
        return getLong(13);
    }

    public final String getDisplayidDiscarded() {
        return getString(10);
    }

    public final int getExpandCommentCount() {
        return getInteger(14);
    }

    public final int getExtFlag() {
        return getInteger(24);
    }

    public final f30 getFriend_recommend_list() {
        return (f30) getCustom(47);
    }

    public final String getHeadUrl() {
        return getString(6);
    }

    public final LinkedList<p61> getInteraction_label_list() {
        return getList(43);
    }

    public final r61 getIp_region_info() {
        return (r61) getCustom(34);
    }

    public final g getLastBuffer() {
        return getByteString(15);
    }

    public final LinkedList<FinderCommentInfo> getLevelTwoComment() {
        return getList(7);
    }

    public final int getLikeCount() {
        return getInteger(12);
    }

    public final int getLikeFlag() {
        return getInteger(11);
    }

    public final LinkedList<it0> getMentioned_user_info() {
        return getList(41);
    }

    public final eu0 getMsgInfo() {
        return (eu0) getCustom(26);
    }

    public final String getNickname() {
        return getString(1);
    }

    public final jt0 getPromotion_info() {
        return (jt0) getCustom(44);
    }

    public final int getRecommend_count() {
        return getInteger(46);
    }

    public final int getRecommend_flag() {
        return getInteger(45);
    }

    public final h30 getRef_feed_jump_info() {
        return (h30) getCustom(40);
    }

    public final j30 getRef_product_jump_info() {
        return (j30) getCustom(42);
    }

    public final String getReplaced_content() {
        return getString(36);
    }

    public final int getReplyBlacklistFlag() {
        return getInteger(23);
    }

    public final long getReplyCommentId() {
        return getLong(4);
    }

    public final String getReplyNickname() {
        return getString(9);
    }

    public final FinderContact getReply_contact() {
        return (FinderContact) getCustom(28);
    }

    public final String getReply_content() {
        return getString(19);
    }

    public final String getReply_username() {
        return getString(20);
    }

    public final String getReport_json() {
        return getString(31);
    }

    public final LinkedList<ft0> getSearch_keyword_info() {
        return getList(35);
    }

    public final int getThank_flag() {
        return getInteger(49);
    }

    public final int getUnreadFlag() {
        return getInteger(25);
    }

    public final int getUpContinueFlag() {
        return getInteger(22);
    }

    public final String getUsername() {
        return getString(0);
    }

    public final FinderCommentInfo setAdvertisement_info(et0 et0Var) {
        set(37, et0Var);
        return this;
    }

    public final FinderCommentInfo setAuthor_contact(FinderContact finderContact) {
        set(27, finderContact);
        return this;
    }

    public final FinderCommentInfo setAuthor_reaction_info(gb gbVar) {
        set(48, gbVar);
        return this;
    }

    public final FinderCommentInfo setBlacklist_flag(int i16) {
        set(18, Integer.valueOf(i16));
        return this;
    }

    public final FinderCommentInfo setChatroom_member_nickname(String str) {
        set(39, str);
        return this;
    }

    public final FinderCommentInfo setClient_id(String str) {
        set(21, str);
        return this;
    }

    public final FinderCommentInfo setCommentId(long j16) {
        set(3, Long.valueOf(j16));
        return this;
    }

    public final FinderCommentInfo setComment_type(int i16) {
        set(38, Integer.valueOf(i16));
        return this;
    }

    public final FinderCommentInfo setContent(String str) {
        set(2, str);
        return this;
    }

    public final FinderCommentInfo setContent_info(z20 z20Var) {
        set(30, z20Var);
        return this;
    }

    public final FinderCommentInfo setContent_type(int i16) {
        set(29, Integer.valueOf(i16));
        return this;
    }

    public final FinderCommentInfo setContinueFlag(int i16) {
        set(16, Integer.valueOf(i16));
        return this;
    }

    public final FinderCommentInfo setCreatetime(long j16) {
        set(8, Long.valueOf(j16));
        return this;
    }

    public final FinderCommentInfo setDeleteFlag(int i16) {
        set(5, Integer.valueOf(i16));
        return this;
    }

    public final FinderCommentInfo setDislike_count(int i16) {
        set(33, Integer.valueOf(i16));
        return this;
    }

    public final FinderCommentInfo setDislike_flag(int i16) {
        set(32, Integer.valueOf(i16));
        return this;
    }

    public final FinderCommentInfo setDisplayFlag(int i16) {
        set(17, Integer.valueOf(i16));
        return this;
    }

    public final FinderCommentInfo setDisplayid(long j16) {
        set(13, Long.valueOf(j16));
        return this;
    }

    public final FinderCommentInfo setDisplayidDiscarded(String str) {
        set(10, str);
        return this;
    }

    public final FinderCommentInfo setExpandCommentCount(int i16) {
        set(14, Integer.valueOf(i16));
        return this;
    }

    public final FinderCommentInfo setExtFlag(int i16) {
        set(24, Integer.valueOf(i16));
        return this;
    }

    public final FinderCommentInfo setFriend_recommend_list(f30 f30Var) {
        set(47, f30Var);
        return this;
    }

    public final FinderCommentInfo setHeadUrl(String str) {
        set(6, str);
        return this;
    }

    public final FinderCommentInfo setInteraction_label_list(LinkedList<p61> linkedList) {
        set(43, linkedList);
        return this;
    }

    public final FinderCommentInfo setIp_region_info(r61 r61Var) {
        set(34, r61Var);
        return this;
    }

    public final FinderCommentInfo setLastBuffer(g gVar) {
        set(15, gVar);
        return this;
    }

    public final FinderCommentInfo setLevelTwoComment(LinkedList<FinderCommentInfo> linkedList) {
        set(7, linkedList);
        return this;
    }

    public final FinderCommentInfo setLikeCount(int i16) {
        set(12, Integer.valueOf(i16));
        return this;
    }

    public final FinderCommentInfo setLikeFlag(int i16) {
        set(11, Integer.valueOf(i16));
        return this;
    }

    public final FinderCommentInfo setMentioned_user_info(LinkedList<it0> linkedList) {
        set(41, linkedList);
        return this;
    }

    public final FinderCommentInfo setMsgInfo(eu0 eu0Var) {
        set(26, eu0Var);
        return this;
    }

    public final FinderCommentInfo setNickname(String str) {
        set(1, str);
        return this;
    }

    public final FinderCommentInfo setPromotion_info(jt0 jt0Var) {
        set(44, jt0Var);
        return this;
    }

    public final FinderCommentInfo setRecommend_count(int i16) {
        set(46, Integer.valueOf(i16));
        return this;
    }

    public final FinderCommentInfo setRecommend_flag(int i16) {
        set(45, Integer.valueOf(i16));
        return this;
    }

    public final FinderCommentInfo setRef_feed_jump_info(h30 h30Var) {
        set(40, h30Var);
        return this;
    }

    public final FinderCommentInfo setRef_product_jump_info(j30 j30Var) {
        set(42, j30Var);
        return this;
    }

    public final FinderCommentInfo setReplaced_content(String str) {
        set(36, str);
        return this;
    }

    public final FinderCommentInfo setReplyBlacklistFlag(int i16) {
        set(23, Integer.valueOf(i16));
        return this;
    }

    public final FinderCommentInfo setReplyCommentId(long j16) {
        set(4, Long.valueOf(j16));
        return this;
    }

    public final FinderCommentInfo setReplyNickname(String str) {
        set(9, str);
        return this;
    }

    public final FinderCommentInfo setReply_contact(FinderContact finderContact) {
        set(28, finderContact);
        return this;
    }

    public final FinderCommentInfo setReply_content(String str) {
        set(19, str);
        return this;
    }

    public final FinderCommentInfo setReply_username(String str) {
        set(20, str);
        return this;
    }

    public final FinderCommentInfo setReport_json(String str) {
        set(31, str);
        return this;
    }

    public final FinderCommentInfo setSearch_keyword_info(LinkedList<ft0> linkedList) {
        set(35, linkedList);
        return this;
    }

    public final FinderCommentInfo setThank_flag(int i16) {
        set(49, Integer.valueOf(i16));
        return this;
    }

    public final FinderCommentInfo setUnreadFlag(int i16) {
        set(25, Integer.valueOf(i16));
        return this;
    }

    public final FinderCommentInfo setUpContinueFlag(int i16) {
        set(22, Integer.valueOf(i16));
        return this;
    }

    public final FinderCommentInfo setUsername(String str) {
        set(0, str);
        return this;
    }
}
