package com.tencent.mm.plugin.finder.storage;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import java.util.LinkedList;
import kotlin.Metadata;
import wq4.jp1;
import wq4.q04;
import wq4.xe2;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u0087\u00012\u00020\u0001:\u0002\u0088\u0001B\t\u00a2\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\b\u001a\u00020\u0007R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0016\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001c\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\"\u0010\u001f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001f\u0010\n\u001a\u0004\b \u0010\f\"\u0004\b!\u0010\u000eR\"\u0010\"\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\"\u0010\u0017\u001a\u0004\b#\u0010\u0019\"\u0004\b$\u0010\u001bR\"\u0010%\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b%\u0010\u0017\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001bR\"\u0010(\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b(\u0010\n\u001a\u0004\b)\u0010\f\"\u0004\b*\u0010\u000eR\"\u0010+\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b+\u0010\u0011\u001a\u0004\b,\u0010\u0013\"\u0004\b-\u0010\u0015R(\u00100\u001a\b\u0012\u0004\u0012\u00020/0.8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u00106\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b6\u0010\u0011\u001a\u0004\b7\u0010\u0013\"\u0004\b8\u0010\u0015R\"\u00109\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R(\u0010@\u001a\b\u0012\u0004\u0012\u00020?0.8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b@\u00101\u001a\u0004\bA\u00103\"\u0004\bB\u00105R\"\u0010C\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bC\u0010:\u001a\u0004\bC\u0010<\"\u0004\bD\u0010>R\"\u0010E\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bE\u0010\u0011\u001a\u0004\bF\u0010\u0013\"\u0004\bG\u0010\u0015R\"\u0010H\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bH\u0010\u0011\u001a\u0004\bI\u0010\u0013\"\u0004\bJ\u0010\u0015R\"\u0010K\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bK\u0010\u0017\u001a\u0004\bL\u0010\u0019\"\u0004\bM\u0010\u001bR\"\u0010N\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bN\u0010\u0017\u001a\u0004\bO\u0010\u0019\"\u0004\bP\u0010\u001bR\"\u0010Q\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bQ\u0010\u0011\u001a\u0004\bR\u0010\u0013\"\u0004\bS\u0010\u0015R\"\u0010T\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bT\u0010\u0011\u001a\u0004\bU\u0010\u0013\"\u0004\bV\u0010\u0015R$\u0010X\u001a\u0004\u0018\u00010W8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010^\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b^\u0010:\u001a\u0004\b_\u0010<\"\u0004\b`\u0010>R\"\u0010a\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\ba\u0010\u0011\u001a\u0004\bb\u0010\u0013\"\u0004\bc\u0010\u0015R$\u0010d\u001a\u0004\u0018\u00010?8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR*\u0010k\u001a\n\u0012\u0004\u0012\u00020j\u0018\u00010.8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bk\u00101\u001a\u0004\bl\u00103\"\u0004\bm\u00105R\"\u0010n\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bn\u0010\n\u001a\u0004\bo\u0010\f\"\u0004\bp\u0010\u000eR\"\u0010q\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bq\u0010\u0011\u001a\u0004\br\u0010\u0013\"\u0004\bs\u0010\u0015R\"\u0010t\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bt\u0010\u0011\u001a\u0004\bu\u0010\u0013\"\u0004\bv\u0010\u0015R$\u0010x\u001a\u0004\u0018\u00010w8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R)\u0010\u007f\u001a\u0004\u0018\u00010~8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001\u00a8\u0006\u0089\u0001"}, d2 = {"Lcom/tencent/mm/plugin/finder/storage/FeedData;", "", "", "getId", "getExpectId", "", "printSimpleId", "", "isLiveFeed", "feedId", "J", "getFeedId", "()J", "setFeedId", "(J)V", "", "position", "I", "getPosition", "()I", "setPosition", "(I)V", "userName", "Ljava/lang/String;", "getUserName", "()Ljava/lang/String;", "setUserName", "(Ljava/lang/String;)V", "sessionBuffer", "getSessionBuffer", "setSessionBuffer", gl.d4.COL_LOCALID, "getLocalId", "setLocalId", "nickName", "getNickName", "setNickName", "description", "getDescription", "setDescription", "timestamps", "getTimestamps", "setTimestamps", "urlValidDuration", "getUrlValidDuration", "setUrlValidDuration", "Ljava/util/LinkedList;", "Lwq4/q04;", "mediaList", "Ljava/util/LinkedList;", "getMediaList", "()Ljava/util/LinkedList;", "setMediaList", "(Ljava/util/LinkedList;)V", "mediaType", "getMediaType", "setMediaType", "hasBgmInfo", "Z", "getHasBgmInfo", "()Z", "setHasBgmInfo", "(Z)V", "Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;", "rvFeedList", "getRvFeedList", "setRvFeedList", "isLongVideo", "setLongVideo", "likeCount", "getLikeCount", "setLikeCount", "commentCount", "getCommentCount", "setCommentCount", "nonceId", "getNonceId", "setNonceId", "nickname", "getNickname", "setNickname", "anchorStatus", "getAnchorStatus", "setAnchorStatus", "vrLive", "getVrLive", "setVrLive", "Lwq4/jp1;", "liveInfo", "Lwq4/jp1;", "getLiveInfo", "()Lwq4/jp1;", "setLiveInfo", "(Lwq4/jp1;)V", "ignoreLongTerm", "getIgnoreLongTerm", "setIgnoreLongTerm", "positionType", "getPositionType", "setPositionType", "nextFeed", "Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;", "getNextFeed", "()Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;", "setNextFeed", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "Lcom/tencent/mm/protocal/protobuf/FinderCommentInfo;", "liveLikeList", "getLiveLikeList", "setLiveLikeList", "liveId", "getLiveId", "setLiveId", "liveStatus", "getLiveStatus", "setLiveStatus", "onlineNum", "getOnlineNum", "setOnlineNum", "Lb32/s1;", "contact", "Lb32/s1;", "getContact", "()Lb32/s1;", "setContact", "(Lb32/s1;)V", "Lwq4/xe2;", "dramaInfo", "Lwq4/xe2;", "getDramaInfo", "()Lwq4/xe2;", "setDramaInfo", "(Lwq4/xe2;)V", "<init>", "()V", "Companion", "com/tencent/mm/plugin/finder/storage/j", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FeedData {
    public static final j Companion = new j(null);
    private int anchorStatus;
    private int commentCount;
    private b32.s1 contact;
    private xe2 dramaInfo;
    private long feedId;
    private boolean hasBgmInfo;
    private boolean ignoreLongTerm;
    private boolean isLongVideo;
    private int likeCount;
    private long liveId;
    private jp1 liveInfo;
    private LinkedList<FinderCommentInfo> liveLikeList;
    private int liveStatus;
    private long localId;
    private int mediaType;
    private BaseFinderFeed nextFeed;
    private int onlineNum;
    private int position;
    private int positionType;
    private long timestamps;
    private int urlValidDuration;
    private int vrLive;
    private String userName = "";
    private String sessionBuffer = "";
    private String nickName = "";
    private String description = "";
    private LinkedList<q04> mediaList = new LinkedList<>();
    private LinkedList<BaseFinderFeed> rvFeedList = new LinkedList<>();
    private String nonceId = "";
    private String nickname = "";

    public final int getAnchorStatus() {
        return this.anchorStatus;
    }

    public final int getCommentCount() {
        return this.commentCount;
    }

    public final b32.s1 getContact() {
        return this.contact;
    }

    public final String getDescription() {
        return this.description;
    }

    public final xe2 getDramaInfo() {
        return this.dramaInfo;
    }

    public final long getExpectId() {
        long j16 = this.feedId;
        return j16 == 0 ? this.localId : j16;
    }

    public final long getFeedId() {
        return this.feedId;
    }

    public final boolean getHasBgmInfo() {
        return this.hasBgmInfo;
    }

    public final long getId() {
        return this.feedId;
    }

    public final boolean getIgnoreLongTerm() {
        return this.ignoreLongTerm;
    }

    public final int getLikeCount() {
        return this.likeCount;
    }

    public final long getLiveId() {
        return this.liveId;
    }

    public final jp1 getLiveInfo() {
        return this.liveInfo;
    }

    public final LinkedList<FinderCommentInfo> getLiveLikeList() {
        return this.liveLikeList;
    }

    public final int getLiveStatus() {
        return this.liveStatus;
    }

    public final long getLocalId() {
        return this.localId;
    }

    public final LinkedList<q04> getMediaList() {
        return this.mediaList;
    }

    public final int getMediaType() {
        return this.mediaType;
    }

    public final BaseFinderFeed getNextFeed() {
        return this.nextFeed;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getNonceId() {
        return this.nonceId;
    }

    public final int getOnlineNum() {
        return this.onlineNum;
    }

    public final int getPosition() {
        return this.position;
    }

    public final int getPositionType() {
        return this.positionType;
    }

    public final LinkedList<BaseFinderFeed> getRvFeedList() {
        return this.rvFeedList;
    }

    public final String getSessionBuffer() {
        return this.sessionBuffer;
    }

    public final long getTimestamps() {
        return this.timestamps;
    }

    public final int getUrlValidDuration() {
        return this.urlValidDuration;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final int getVrLive() {
        return this.vrLive;
    }

    public final boolean isLiveFeed() {
        return this.mediaType == 9;
    }

    /* renamed from: isLongVideo, reason: from getter */
    public final boolean getIsLongVideo() {
        return this.isLongVideo;
    }

    public final String printSimpleId() {
        String strValueOf = String.valueOf(getId());
        String strSubstring = strValueOf.substring(0, Math.min(strValueOf.length(), 8));
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final void setAnchorStatus(int i16) {
        this.anchorStatus = i16;
    }

    public final void setCommentCount(int i16) {
        this.commentCount = i16;
    }

    public final void setContact(b32.s1 s1Var) {
        this.contact = s1Var;
    }

    public final void setDescription(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.description = str;
    }

    public final void setDramaInfo(xe2 xe2Var) {
        this.dramaInfo = xe2Var;
    }

    public final void setFeedId(long j16) {
        this.feedId = j16;
    }

    public final void setHasBgmInfo(boolean z16) {
        this.hasBgmInfo = z16;
    }

    public final void setIgnoreLongTerm(boolean z16) {
        this.ignoreLongTerm = z16;
    }

    public final void setLikeCount(int i16) {
        this.likeCount = i16;
    }

    public final void setLiveId(long j16) {
        this.liveId = j16;
    }

    public final void setLiveInfo(jp1 jp1Var) {
        this.liveInfo = jp1Var;
    }

    public final void setLiveLikeList(LinkedList<FinderCommentInfo> linkedList) {
        this.liveLikeList = linkedList;
    }

    public final void setLiveStatus(int i16) {
        this.liveStatus = i16;
    }

    public final void setLocalId(long j16) {
        this.localId = j16;
    }

    public final void setLongVideo(boolean z16) {
        this.isLongVideo = z16;
    }

    public final void setMediaList(LinkedList<q04> linkedList) {
        kotlin.jvm.internal.o.g(linkedList, "<set-?>");
        this.mediaList = linkedList;
    }

    public final void setMediaType(int i16) {
        this.mediaType = i16;
    }

    public final void setNextFeed(BaseFinderFeed baseFinderFeed) {
        this.nextFeed = baseFinderFeed;
    }

    public final void setNickName(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.nickName = str;
    }

    public final void setNickname(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.nickname = str;
    }

    public final void setNonceId(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.nonceId = str;
    }

    public final void setOnlineNum(int i16) {
        this.onlineNum = i16;
    }

    public final void setPosition(int i16) {
        this.position = i16;
    }

    public final void setPositionType(int i16) {
        this.positionType = i16;
    }

    public final void setRvFeedList(LinkedList<BaseFinderFeed> linkedList) {
        kotlin.jvm.internal.o.g(linkedList, "<set-?>");
        this.rvFeedList = linkedList;
    }

    public final void setSessionBuffer(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.sessionBuffer = str;
    }

    public final void setTimestamps(long j16) {
        this.timestamps = j16;
    }

    public final void setUrlValidDuration(int i16) {
        this.urlValidDuration = i16;
    }

    public final void setUserName(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.userName = str;
    }

    public final void setVrLive(int i16) {
        this.vrLive = i16;
    }
}
