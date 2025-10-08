package com.tencent.mm.protocal.protobuf;

import com.tencent.mm.protobuf.e;
import com.tencent.mm.protobuf.j;
import java.util.LinkedList;
import oa.b;
import wq4.a72;
import wq4.az0;
import wq4.bb2;
import wq4.bd2;
import wq4.c72;
import wq4.cr4;
import wq4.dy0;
import wq4.es0;
import wq4.ex0;
import wq4.f72;
import wq4.fc2;
import wq4.j82;
import wq4.ji1;
import wq4.my0;
import wq4.nn2;
import wq4.rn2;
import wq4.rr2;
import wq4.sf2;
import wq4.t92;
import wq4.td2;
import wq4.tq2;
import wq4.tr2;
import wq4.vt2;
import wq4.y82;
import wq4.yx0;
import wq4.z72;
import wq4.z82;

/* loaded from: classes2.dex */
public class FinderObjectDesc extends e {
    public FinderObjectDesc() {
        super(new j[]{j.c(1, "description", 1, false, null), j.b(2, "media", 8, true, FinderMedia.class, null), j.c(3, "mediaType", 2, false, 0), j.b(4, "mediaExtra", 8, false, FinderMediaExtra.class, null), j.b(5, b.LOCATION, 8, false, a72.class, null), j.b(6, "extReading", 8, false, ex0.class, null), j.b(7, "topic", 8, false, rr2.class, null), j.b(8, "mentionedUser", 8, true, z82.class, null), j.b(9, "liveDesc", 8, false, ji1.class, null), j.b(10, "feed_location", 8, false, a72.class, null), j.b(11, "mentionedMusics", 8, true, y82.class, null), j.b(12, "longVideoDesc", 8, false, c72.class, null), j.b(13, "imgFeedBgmInfo", 8, false, bb2.class, null), j.b(14, "feedBgmInfo", 8, false, bd2.class, null), j.b(15, "fromApp", 8, false, my0.class, null), j.b(16, "tmpl_info", 8, false, tq2.class, null), j.b(17, "event", 8, false, td2.class, null), j.b(18, "mvInfo", 8, false, f72.class, null), j.c(19, "draftObjectId", 3, false, new Long(0L)), j.b(20, "client_draft_ext_info", 8, false, es0.class, null), j.b(21, "musicInfo", 8, false, bb2.class, null), j.b(22, "video_tmpl_info", 8, false, vt2.class, null), j.b(23, "generalReportInfo", 8, false, az0.class, null), j.b(24, "originalsound_info", 8, false, cr4.class, null), j.b(25, "poster_location", 8, false, a72.class, null), j.b(26, "short_title", 8, true, nn2.class, null), j.b(27, "flow_card_desc", 8, false, yx0.class, null), j.b(28, "original_info_desc", 8, false, sf2.class, null), j.b(29, "finder_newlife_desc", 8, false, fc2.class, null), j.b(30, "member_qa_vo", 8, false, j82.class, null), j.b(31, "member_data", 8, false, z72.class, null), j.b(32, "hash_tag_desc", 8, false, tr2.class, null), j.b(33, "general_follow_post_info", 8, false, dy0.class, null), j.c(34, "highlight_description", 1, false, null), j.b(35, "mod_feed_info", 8, false, t92.class, null), j.b(36, "simple_topic_info", 8, false, rn2.class, null)});
        this.__printBytes = true;
    }

    public static FinderObjectDesc create() {
        return new FinderObjectDesc();
    }

    public FinderObjectDesc addElementMedia(FinderMedia finderMedia) {
        addElement(1, finderMedia);
        return this;
    }

    public FinderObjectDesc addElementMentionedMusics(y82 y82Var) {
        addElement(10, y82Var);
        return this;
    }

    public FinderObjectDesc addElementMentionedUser(z82 z82Var) {
        addElement(7, z82Var);
        return this;
    }

    public FinderObjectDesc addElementShort_title(nn2 nn2Var) {
        addElement(25, nn2Var);
        return this;
    }

    public final es0 getClient_draft_ext_info() {
        return (es0) getCustom(19);
    }

    public final String getDescription() {
        return getString(0);
    }

    public final long getDraftObjectId() {
        return getLong(18);
    }

    public final td2 getEvent() {
        return (td2) getCustom(16);
    }

    public final ex0 getExtReading() {
        return (ex0) getCustom(5);
    }

    public final bd2 getFeedBgmInfo() {
        return (bd2) getCustom(13);
    }

    public final a72 getFeed_location() {
        return (a72) getCustom(9);
    }

    public final fc2 getFinder_newlife_desc() {
        return (fc2) getCustom(28);
    }

    public final yx0 getFlow_card_desc() {
        return (yx0) getCustom(26);
    }

    public final my0 getFromApp() {
        return (my0) getCustom(14);
    }

    public final az0 getGeneralReportInfo() {
        return (az0) getCustom(22);
    }

    public final dy0 getGeneral_follow_post_info() {
        return (dy0) getCustom(32);
    }

    public final tr2 getHash_tag_desc() {
        return (tr2) getCustom(31);
    }

    public final String getHighlight_description() {
        return getString(33);
    }

    public final bb2 getImgFeedBgmInfo() {
        return (bb2) getCustom(12);
    }

    public final ji1 getLiveDesc() {
        return (ji1) getCustom(8);
    }

    public final a72 getLocation() {
        return (a72) getCustom(4);
    }

    public final c72 getLongVideoDesc() {
        return (c72) getCustom(11);
    }

    public final LinkedList<FinderMedia> getMedia() {
        return getList(1);
    }

    public final FinderMediaExtra getMediaExtra() {
        return (FinderMediaExtra) getCustom(3);
    }

    public final int getMediaType() {
        return getInteger(2);
    }

    public final z72 getMember_data() {
        return (z72) getCustom(30);
    }

    public final j82 getMember_qa_vo() {
        return (j82) getCustom(29);
    }

    public final LinkedList<y82> getMentionedMusics() {
        return getList(10);
    }

    public final LinkedList<z82> getMentionedUser() {
        return getList(7);
    }

    public final t92 getMod_feed_info() {
        return (t92) getCustom(34);
    }

    public final bb2 getMusicInfo() {
        return (bb2) getCustom(20);
    }

    public final f72 getMvInfo() {
        return (f72) getCustom(17);
    }

    public final sf2 getOriginal_info_desc() {
        return (sf2) getCustom(27);
    }

    public final cr4 getOriginalsound_info() {
        return (cr4) getCustom(23);
    }

    public final a72 getPoster_location() {
        return (a72) getCustom(24);
    }

    public final LinkedList<nn2> getShort_title() {
        return getList(25);
    }

    public final rn2 getSimple_topic_info() {
        return (rn2) getCustom(35);
    }

    public final tq2 getTmpl_info() {
        return (tq2) getCustom(15);
    }

    public final rr2 getTopic() {
        return (rr2) getCustom(6);
    }

    public final vt2 getVideo_tmpl_info() {
        return (vt2) getCustom(21);
    }

    public final FinderObjectDesc setClient_draft_ext_info(es0 es0Var) {
        set(19, es0Var);
        return this;
    }

    public final FinderObjectDesc setDescription(String str) {
        set(0, str);
        return this;
    }

    public final FinderObjectDesc setDraftObjectId(long j16) {
        set(18, Long.valueOf(j16));
        return this;
    }

    public final FinderObjectDesc setEvent(td2 td2Var) {
        set(16, td2Var);
        return this;
    }

    public final FinderObjectDesc setExtReading(ex0 ex0Var) {
        set(5, ex0Var);
        return this;
    }

    public final FinderObjectDesc setFeedBgmInfo(bd2 bd2Var) {
        set(13, bd2Var);
        return this;
    }

    public final FinderObjectDesc setFeed_location(a72 a72Var) {
        set(9, a72Var);
        return this;
    }

    public final FinderObjectDesc setFinder_newlife_desc(fc2 fc2Var) {
        set(28, fc2Var);
        return this;
    }

    public final FinderObjectDesc setFlow_card_desc(yx0 yx0Var) {
        set(26, yx0Var);
        return this;
    }

    public final FinderObjectDesc setFromApp(my0 my0Var) {
        set(14, my0Var);
        return this;
    }

    public final FinderObjectDesc setGeneralReportInfo(az0 az0Var) {
        set(22, az0Var);
        return this;
    }

    public final FinderObjectDesc setGeneral_follow_post_info(dy0 dy0Var) {
        set(32, dy0Var);
        return this;
    }

    public final FinderObjectDesc setHash_tag_desc(tr2 tr2Var) {
        set(31, tr2Var);
        return this;
    }

    public final FinderObjectDesc setHighlight_description(String str) {
        set(33, str);
        return this;
    }

    public final FinderObjectDesc setImgFeedBgmInfo(bb2 bb2Var) {
        set(12, bb2Var);
        return this;
    }

    public final FinderObjectDesc setLiveDesc(ji1 ji1Var) {
        set(8, ji1Var);
        return this;
    }

    public final FinderObjectDesc setLocation(a72 a72Var) {
        set(4, a72Var);
        return this;
    }

    public final FinderObjectDesc setLongVideoDesc(c72 c72Var) {
        set(11, c72Var);
        return this;
    }

    public final FinderObjectDesc setMedia(LinkedList<FinderMedia> linkedList) {
        set(1, linkedList);
        return this;
    }

    public final FinderObjectDesc setMediaExtra(FinderMediaExtra finderMediaExtra) {
        set(3, finderMediaExtra);
        return this;
    }

    public final FinderObjectDesc setMediaType(int i16) {
        set(2, Integer.valueOf(i16));
        return this;
    }

    public final FinderObjectDesc setMember_data(z72 z72Var) {
        set(30, z72Var);
        return this;
    }

    public final FinderObjectDesc setMember_qa_vo(j82 j82Var) {
        set(29, j82Var);
        return this;
    }

    public final FinderObjectDesc setMentionedMusics(LinkedList<y82> linkedList) {
        set(10, linkedList);
        return this;
    }

    public final FinderObjectDesc setMentionedUser(LinkedList<z82> linkedList) {
        set(7, linkedList);
        return this;
    }

    public final FinderObjectDesc setMod_feed_info(t92 t92Var) {
        set(34, t92Var);
        return this;
    }

    public final FinderObjectDesc setMusicInfo(bb2 bb2Var) {
        set(20, bb2Var);
        return this;
    }

    public final FinderObjectDesc setMvInfo(f72 f72Var) {
        set(17, f72Var);
        return this;
    }

    public final FinderObjectDesc setOriginal_info_desc(sf2 sf2Var) {
        set(27, sf2Var);
        return this;
    }

    public final FinderObjectDesc setOriginalsound_info(cr4 cr4Var) {
        set(23, cr4Var);
        return this;
    }

    public final FinderObjectDesc setPoster_location(a72 a72Var) {
        set(24, a72Var);
        return this;
    }

    public final FinderObjectDesc setShort_title(LinkedList<nn2> linkedList) {
        set(25, linkedList);
        return this;
    }

    public final FinderObjectDesc setSimple_topic_info(rn2 rn2Var) {
        set(35, rn2Var);
        return this;
    }

    public final FinderObjectDesc setTmpl_info(tq2 tq2Var) {
        set(15, tq2Var);
        return this;
    }

    public final FinderObjectDesc setTopic(rr2 rr2Var) {
        set(6, rr2Var);
        return this;
    }

    public final FinderObjectDesc setVideo_tmpl_info(vt2 vt2Var) {
        set(21, vt2Var);
        return this;
    }
}
