package com.tencent.pigeon.biz_audio;

import com.tencent.mm.plugin.appbrand.jsapi.share.f;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b/\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 J2\u00020\u0001:\u0001JB\u00dd\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0002\u0010\u0017J\u0010\u0010/\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019J\u000b\u00100\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019J\u000b\u00104\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019J\u0010\u00106\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019J\u000b\u00107\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\u0016H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001fJ\u0010\u00109\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019J\u0010\u0010:\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019J\u0010\u0010;\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019J\u0010\u0010<\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019J\u0010\u0010=\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019J\u000b\u0010>\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u0010\u0010?\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019J\u000b\u0010@\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u00e6\u0001\u0010A\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u00c6\u0001\u00a2\u0006\u0002\u0010BJ\u0013\u0010C\u001a\u00020\u00162\b\u0010D\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010E\u001a\u00020FH\u00d6\u0001J\u000e\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010HJ\t\u0010I\u001a\u00020\nH\u00d6\u0001R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b!\u0010\u0019R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b#\u0010\u0019R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b$\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b&\u0010\u0019R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b'\u0010\u0019R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b(\u0010\u0019R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b*\u0010\u0019R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b+\u0010\u0019R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001d\u00a8\u0006K"}, d2 = {"Lcom/tencent/pigeon/biz_audio/BizAudioArticleInfo;", "", "msgId", "", "svrId", "pos", "posInCard", "openScene", "subScene", "url", "", "itemShowType", "userName", "nickName", FFmpegMetadataRetriever.METADATA_KEY_TITLE, "coverUrl", "bizFinderEnterId", "rankSessionId", "msgLocalId", "bizSessionId", "jumpPaths", f.NAME, "", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;)V", "getBizFinderEnterId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getBizSessionId", "getCoverUrl", "()Ljava/lang/String;", "getHideShareMenu", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getItemShowType", "getJumpPaths", "getMsgId", "getMsgLocalId", "getNickName", "getOpenScene", "getPos", "getPosInCard", "getRankSessionId", "getSubScene", "getSvrId", "getTitle", "getUrl", "getUserName", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/tencent/pigeon/biz_audio/BizAudioArticleInfo;", "equals", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class BizAudioArticleInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Long bizFinderEnterId;
    private final Long bizSessionId;
    private final String coverUrl;
    private final Boolean hideShareMenu;
    private final Long itemShowType;
    private final String jumpPaths;
    private final Long msgId;
    private final Long msgLocalId;
    private final String nickName;
    private final Long openScene;
    private final Long pos;
    private final Long posInCard;
    private final String rankSessionId;
    private final Long subScene;
    private final Long svrId;
    private final String title;
    private final String url;
    private final String userName;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz_audio/BizAudioArticleInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz_audio/BizAudioArticleInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BizAudioArticleInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            Object obj2 = list.get(1);
            Long lValueOf2 = obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2;
            Object obj3 = list.get(2);
            Long lValueOf3 = obj3 instanceof Integer ? Long.valueOf(((Number) obj3).intValue()) : (Long) obj3;
            Object obj4 = list.get(3);
            Long lValueOf4 = obj4 instanceof Integer ? Long.valueOf(((Number) obj4).intValue()) : (Long) obj4;
            Object obj5 = list.get(4);
            Long lValueOf5 = obj5 instanceof Integer ? Long.valueOf(((Number) obj5).intValue()) : (Long) obj5;
            Object obj6 = list.get(5);
            Long lValueOf6 = obj6 instanceof Integer ? Long.valueOf(((Number) obj6).intValue()) : (Long) obj6;
            String str = (String) list.get(6);
            Object obj7 = list.get(7);
            Long lValueOf7 = obj7 instanceof Integer ? Long.valueOf(((Number) obj7).intValue()) : (Long) obj7;
            String str2 = (String) list.get(8);
            String str3 = (String) list.get(9);
            String str4 = (String) list.get(10);
            String str5 = (String) list.get(11);
            Object obj8 = list.get(12);
            Long lValueOf8 = obj8 instanceof Integer ? Long.valueOf(((Number) obj8).intValue()) : (Long) obj8;
            String str6 = (String) list.get(13);
            Object obj9 = list.get(14);
            Long lValueOf9 = obj9 instanceof Integer ? Long.valueOf(((Number) obj9).intValue()) : (Long) obj9;
            Object obj10 = list.get(15);
            return new BizAudioArticleInfo(lValueOf, lValueOf2, lValueOf3, lValueOf4, lValueOf5, lValueOf6, str, lValueOf7, str2, str3, str4, str5, lValueOf8, str6, lValueOf9, obj10 instanceof Integer ? Long.valueOf(((Number) obj10).intValue()) : (Long) obj10, (String) list.get(16), (Boolean) list.get(17));
        }
    }

    public BizAudioArticleInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null);
    }

    /* renamed from: component1, reason: from getter */
    public final Long getMsgId() {
        return this.msgId;
    }

    /* renamed from: component10, reason: from getter */
    public final String getNickName() {
        return this.nickName;
    }

    /* renamed from: component11, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component12, reason: from getter */
    public final String getCoverUrl() {
        return this.coverUrl;
    }

    /* renamed from: component13, reason: from getter */
    public final Long getBizFinderEnterId() {
        return this.bizFinderEnterId;
    }

    /* renamed from: component14, reason: from getter */
    public final String getRankSessionId() {
        return this.rankSessionId;
    }

    /* renamed from: component15, reason: from getter */
    public final Long getMsgLocalId() {
        return this.msgLocalId;
    }

    /* renamed from: component16, reason: from getter */
    public final Long getBizSessionId() {
        return this.bizSessionId;
    }

    /* renamed from: component17, reason: from getter */
    public final String getJumpPaths() {
        return this.jumpPaths;
    }

    /* renamed from: component18, reason: from getter */
    public final Boolean getHideShareMenu() {
        return this.hideShareMenu;
    }

    /* renamed from: component2, reason: from getter */
    public final Long getSvrId() {
        return this.svrId;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getPos() {
        return this.pos;
    }

    /* renamed from: component4, reason: from getter */
    public final Long getPosInCard() {
        return this.posInCard;
    }

    /* renamed from: component5, reason: from getter */
    public final Long getOpenScene() {
        return this.openScene;
    }

    /* renamed from: component6, reason: from getter */
    public final Long getSubScene() {
        return this.subScene;
    }

    /* renamed from: component7, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: component8, reason: from getter */
    public final Long getItemShowType() {
        return this.itemShowType;
    }

    /* renamed from: component9, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    public final BizAudioArticleInfo copy(Long msgId, Long svrId, Long pos, Long posInCard, Long openScene, Long subScene, String url, Long itemShowType, String userName, String nickName, String str, String coverUrl, Long bizFinderEnterId, String rankSessionId, Long msgLocalId, Long bizSessionId, String jumpPaths, Boolean bool) {
        return new BizAudioArticleInfo(msgId, svrId, pos, posInCard, openScene, subScene, url, itemShowType, userName, nickName, str, coverUrl, bizFinderEnterId, rankSessionId, msgLocalId, bizSessionId, jumpPaths, bool);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BizAudioArticleInfo)) {
            return false;
        }
        BizAudioArticleInfo bizAudioArticleInfo = (BizAudioArticleInfo) other;
        return o.b(this.msgId, bizAudioArticleInfo.msgId) && o.b(this.svrId, bizAudioArticleInfo.svrId) && o.b(this.pos, bizAudioArticleInfo.pos) && o.b(this.posInCard, bizAudioArticleInfo.posInCard) && o.b(this.openScene, bizAudioArticleInfo.openScene) && o.b(this.subScene, bizAudioArticleInfo.subScene) && o.b(this.url, bizAudioArticleInfo.url) && o.b(this.itemShowType, bizAudioArticleInfo.itemShowType) && o.b(this.userName, bizAudioArticleInfo.userName) && o.b(this.nickName, bizAudioArticleInfo.nickName) && o.b(this.title, bizAudioArticleInfo.title) && o.b(this.coverUrl, bizAudioArticleInfo.coverUrl) && o.b(this.bizFinderEnterId, bizAudioArticleInfo.bizFinderEnterId) && o.b(this.rankSessionId, bizAudioArticleInfo.rankSessionId) && o.b(this.msgLocalId, bizAudioArticleInfo.msgLocalId) && o.b(this.bizSessionId, bizAudioArticleInfo.bizSessionId) && o.b(this.jumpPaths, bizAudioArticleInfo.jumpPaths) && o.b(this.hideShareMenu, bizAudioArticleInfo.hideShareMenu);
    }

    public final Long getBizFinderEnterId() {
        return this.bizFinderEnterId;
    }

    public final Long getBizSessionId() {
        return this.bizSessionId;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final Boolean getHideShareMenu() {
        return this.hideShareMenu;
    }

    public final Long getItemShowType() {
        return this.itemShowType;
    }

    public final String getJumpPaths() {
        return this.jumpPaths;
    }

    public final Long getMsgId() {
        return this.msgId;
    }

    public final Long getMsgLocalId() {
        return this.msgLocalId;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final Long getOpenScene() {
        return this.openScene;
    }

    public final Long getPos() {
        return this.pos;
    }

    public final Long getPosInCard() {
        return this.posInCard;
    }

    public final String getRankSessionId() {
        return this.rankSessionId;
    }

    public final Long getSubScene() {
        return this.subScene;
    }

    public final Long getSvrId() {
        return this.svrId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getUserName() {
        return this.userName;
    }

    public int hashCode() {
        Long l16 = this.msgId;
        int iHashCode = (l16 == null ? 0 : l16.hashCode()) * 31;
        Long l17 = this.svrId;
        int iHashCode2 = (iHashCode + (l17 == null ? 0 : l17.hashCode())) * 31;
        Long l18 = this.pos;
        int iHashCode3 = (iHashCode2 + (l18 == null ? 0 : l18.hashCode())) * 31;
        Long l19 = this.posInCard;
        int iHashCode4 = (iHashCode3 + (l19 == null ? 0 : l19.hashCode())) * 31;
        Long l26 = this.openScene;
        int iHashCode5 = (iHashCode4 + (l26 == null ? 0 : l26.hashCode())) * 31;
        Long l27 = this.subScene;
        int iHashCode6 = (iHashCode5 + (l27 == null ? 0 : l27.hashCode())) * 31;
        String str = this.url;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        Long l28 = this.itemShowType;
        int iHashCode8 = (iHashCode7 + (l28 == null ? 0 : l28.hashCode())) * 31;
        String str2 = this.userName;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.nickName;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.title;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.coverUrl;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l29 = this.bizFinderEnterId;
        int iHashCode13 = (iHashCode12 + (l29 == null ? 0 : l29.hashCode())) * 31;
        String str6 = this.rankSessionId;
        int iHashCode14 = (iHashCode13 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Long l36 = this.msgLocalId;
        int iHashCode15 = (iHashCode14 + (l36 == null ? 0 : l36.hashCode())) * 31;
        Long l37 = this.bizSessionId;
        int iHashCode16 = (iHashCode15 + (l37 == null ? 0 : l37.hashCode())) * 31;
        String str7 = this.jumpPaths;
        int iHashCode17 = (iHashCode16 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool = this.hideShareMenu;
        return iHashCode17 + (bool != null ? bool.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.msgId, this.svrId, this.pos, this.posInCard, this.openScene, this.subScene, this.url, this.itemShowType, this.userName, this.nickName, this.title, this.coverUrl, this.bizFinderEnterId, this.rankSessionId, this.msgLocalId, this.bizSessionId, this.jumpPaths, this.hideShareMenu);
    }

    public String toString() {
        return "BizAudioArticleInfo(msgId=" + this.msgId + ", svrId=" + this.svrId + ", pos=" + this.pos + ", posInCard=" + this.posInCard + ", openScene=" + this.openScene + ", subScene=" + this.subScene + ", url=" + this.url + ", itemShowType=" + this.itemShowType + ", userName=" + this.userName + ", nickName=" + this.nickName + ", title=" + this.title + ", coverUrl=" + this.coverUrl + ", bizFinderEnterId=" + this.bizFinderEnterId + ", rankSessionId=" + this.rankSessionId + ", msgLocalId=" + this.msgLocalId + ", bizSessionId=" + this.bizSessionId + ", jumpPaths=" + this.jumpPaths + ", hideShareMenu=" + this.hideShareMenu + ')';
    }

    public BizAudioArticleInfo(Long l16, Long l17, Long l18, Long l19, Long l26, Long l27, String str, Long l28, String str2, String str3, String str4, String str5, Long l29, String str6, Long l36, Long l37, String str7, Boolean bool) {
        this.msgId = l16;
        this.svrId = l17;
        this.pos = l18;
        this.posInCard = l19;
        this.openScene = l26;
        this.subScene = l27;
        this.url = str;
        this.itemShowType = l28;
        this.userName = str2;
        this.nickName = str3;
        this.title = str4;
        this.coverUrl = str5;
        this.bizFinderEnterId = l29;
        this.rankSessionId = str6;
        this.msgLocalId = l36;
        this.bizSessionId = l37;
        this.jumpPaths = str7;
        this.hideShareMenu = bool;
    }

    public /* synthetic */ BizAudioArticleInfo(Long l16, Long l17, Long l18, Long l19, Long l26, Long l27, String str, Long l28, String str2, String str3, String str4, String str5, Long l29, String str6, Long l36, Long l37, String str7, Boolean bool, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : l16, (i16 & 2) != 0 ? null : l17, (i16 & 4) != 0 ? null : l18, (i16 & 8) != 0 ? null : l19, (i16 & 16) != 0 ? null : l26, (i16 & 32) != 0 ? null : l27, (i16 & 64) != 0 ? null : str, (i16 & 128) != 0 ? null : l28, (i16 & 256) != 0 ? null : str2, (i16 & 512) != 0 ? null : str3, (i16 & 1024) != 0 ? null : str4, (i16 & 2048) != 0 ? null : str5, (i16 & 4096) != 0 ? null : l29, (i16 & 8192) != 0 ? null : str6, (i16 & 16384) != 0 ? null : l36, (i16 & 32768) != 0 ? null : l37, (i16 & 65536) != 0 ? null : str7, (i16 & 131072) != 0 ? null : bool);
    }
}
