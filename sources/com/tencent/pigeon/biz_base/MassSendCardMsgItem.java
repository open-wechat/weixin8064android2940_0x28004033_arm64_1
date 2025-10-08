package com.tencent.pigeon.biz_base;

import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b*\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 C2\u00020\u0001:\u0001CB\u00c5\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0002\u0010\u0015J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001dJ\u0010\u0010/\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001dJ\u0010\u00100\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001dJ\u0010\u00101\u001a\u0004\u0018\u00010\u0014H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001aJ\u000b\u00102\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001dJ\u000b\u00105\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001dJ\u0010\u00109\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001dJ\u00ce\u0001\u0010:\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u00c6\u0001\u00a2\u0006\u0002\u0010;J\u0013\u0010<\u001a\u00020\u00142\b\u0010=\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010>\u001a\u00020?H\u00d6\u0001J\u000e\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010AJ\t\u0010B\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0013\u0010\u001aR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001f\u0010\u001dR\u0015\u0010\f\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b \u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b#\u0010\u001dR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0017R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b(\u0010\u001dR\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b)\u0010\u001d\u00a8\u0006D"}, d2 = {"Lcom/tencent/pigeon/biz_base/MassSendCardMsgItem;", "", FFmpegMetadataRetriever.METADATA_KEY_TITLE, "", "url", "urlId", "time", "", "cover", "cover_1_1", "digest", "itemShowType", "play_length", "play_url", "player", TPReportKeys.Common.COMMON_VID, "picNum", V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_WIDTH, V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_HEIGHT, "isPaySubscribe", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)V", "getCover", "()Ljava/lang/String;", "getCover_1_1", "getDigest", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getItemShowType", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPicNum", "getPlay_length", "getPlay_url", "getPlayer", "getTime", "getTitle", "getUrl", "getUrlId", "getVid", "getVideoHeight", "getVideoWidth", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)Lcom/tencent/pigeon/biz_base/MassSendCardMsgItem;", "equals", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class MassSendCardMsgItem {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String cover;
    private final String cover_1_1;
    private final String digest;
    private final Boolean isPaySubscribe;
    private final Long itemShowType;
    private final Long picNum;
    private final Long play_length;
    private final String play_url;
    private final String player;
    private final Long time;
    private final String title;
    private final String url;
    private final String urlId;
    private final String vid;
    private final Long videoHeight;
    private final Long videoWidth;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz_base/MassSendCardMsgItem$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz_base/MassSendCardMsgItem;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final MassSendCardMsgItem fromList(List<? extends Object> list) {
            o.g(list, "list");
            String str = (String) list.get(0);
            String str2 = (String) list.get(1);
            String str3 = (String) list.get(2);
            Object obj = list.get(3);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            String str4 = (String) list.get(4);
            String str5 = (String) list.get(5);
            String str6 = (String) list.get(6);
            Object obj2 = list.get(7);
            Long lValueOf2 = obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2;
            Object obj3 = list.get(8);
            Long lValueOf3 = obj3 instanceof Integer ? Long.valueOf(((Number) obj3).intValue()) : (Long) obj3;
            String str7 = (String) list.get(9);
            String str8 = (String) list.get(10);
            String str9 = (String) list.get(11);
            Object obj4 = list.get(12);
            Long lValueOf4 = obj4 instanceof Integer ? Long.valueOf(((Number) obj4).intValue()) : (Long) obj4;
            Object obj5 = list.get(13);
            Long lValueOf5 = obj5 instanceof Integer ? Long.valueOf(((Number) obj5).intValue()) : (Long) obj5;
            Object obj6 = list.get(14);
            return new MassSendCardMsgItem(str, str2, str3, lValueOf, str4, str5, str6, lValueOf2, lValueOf3, str7, str8, str9, lValueOf4, lValueOf5, obj6 instanceof Integer ? Long.valueOf(((Number) obj6).intValue()) : (Long) obj6, (Boolean) list.get(15));
        }
    }

    public MassSendCardMsgItem() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 65535, null);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component10, reason: from getter */
    public final String getPlay_url() {
        return this.play_url;
    }

    /* renamed from: component11, reason: from getter */
    public final String getPlayer() {
        return this.player;
    }

    /* renamed from: component12, reason: from getter */
    public final String getVid() {
        return this.vid;
    }

    /* renamed from: component13, reason: from getter */
    public final Long getPicNum() {
        return this.picNum;
    }

    /* renamed from: component14, reason: from getter */
    public final Long getVideoWidth() {
        return this.videoWidth;
    }

    /* renamed from: component15, reason: from getter */
    public final Long getVideoHeight() {
        return this.videoHeight;
    }

    /* renamed from: component16, reason: from getter */
    public final Boolean getIsPaySubscribe() {
        return this.isPaySubscribe;
    }

    /* renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: component3, reason: from getter */
    public final String getUrlId() {
        return this.urlId;
    }

    /* renamed from: component4, reason: from getter */
    public final Long getTime() {
        return this.time;
    }

    /* renamed from: component5, reason: from getter */
    public final String getCover() {
        return this.cover;
    }

    /* renamed from: component6, reason: from getter */
    public final String getCover_1_1() {
        return this.cover_1_1;
    }

    /* renamed from: component7, reason: from getter */
    public final String getDigest() {
        return this.digest;
    }

    /* renamed from: component8, reason: from getter */
    public final Long getItemShowType() {
        return this.itemShowType;
    }

    /* renamed from: component9, reason: from getter */
    public final Long getPlay_length() {
        return this.play_length;
    }

    public final MassSendCardMsgItem copy(String title, String url, String urlId, Long time, String cover, String cover_1_1, String digest, Long itemShowType, Long play_length, String play_url, String player, String vid, Long picNum, Long videoWidth, Long videoHeight, Boolean isPaySubscribe) {
        return new MassSendCardMsgItem(title, url, urlId, time, cover, cover_1_1, digest, itemShowType, play_length, play_url, player, vid, picNum, videoWidth, videoHeight, isPaySubscribe);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MassSendCardMsgItem)) {
            return false;
        }
        MassSendCardMsgItem massSendCardMsgItem = (MassSendCardMsgItem) other;
        return o.b(this.title, massSendCardMsgItem.title) && o.b(this.url, massSendCardMsgItem.url) && o.b(this.urlId, massSendCardMsgItem.urlId) && o.b(this.time, massSendCardMsgItem.time) && o.b(this.cover, massSendCardMsgItem.cover) && o.b(this.cover_1_1, massSendCardMsgItem.cover_1_1) && o.b(this.digest, massSendCardMsgItem.digest) && o.b(this.itemShowType, massSendCardMsgItem.itemShowType) && o.b(this.play_length, massSendCardMsgItem.play_length) && o.b(this.play_url, massSendCardMsgItem.play_url) && o.b(this.player, massSendCardMsgItem.player) && o.b(this.vid, massSendCardMsgItem.vid) && o.b(this.picNum, massSendCardMsgItem.picNum) && o.b(this.videoWidth, massSendCardMsgItem.videoWidth) && o.b(this.videoHeight, massSendCardMsgItem.videoHeight) && o.b(this.isPaySubscribe, massSendCardMsgItem.isPaySubscribe);
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getCover_1_1() {
        return this.cover_1_1;
    }

    public final String getDigest() {
        return this.digest;
    }

    public final Long getItemShowType() {
        return this.itemShowType;
    }

    public final Long getPicNum() {
        return this.picNum;
    }

    public final Long getPlay_length() {
        return this.play_length;
    }

    public final String getPlay_url() {
        return this.play_url;
    }

    public final String getPlayer() {
        return this.player;
    }

    public final Long getTime() {
        return this.time;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getUrlId() {
        return this.urlId;
    }

    public final String getVid() {
        return this.vid;
    }

    public final Long getVideoHeight() {
        return this.videoHeight;
    }

    public final Long getVideoWidth() {
        return this.videoWidth;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.url;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.urlId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l16 = this.time;
        int iHashCode4 = (iHashCode3 + (l16 == null ? 0 : l16.hashCode())) * 31;
        String str4 = this.cover;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.cover_1_1;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.digest;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Long l17 = this.itemShowType;
        int iHashCode8 = (iHashCode7 + (l17 == null ? 0 : l17.hashCode())) * 31;
        Long l18 = this.play_length;
        int iHashCode9 = (iHashCode8 + (l18 == null ? 0 : l18.hashCode())) * 31;
        String str7 = this.play_url;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.player;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.vid;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Long l19 = this.picNum;
        int iHashCode13 = (iHashCode12 + (l19 == null ? 0 : l19.hashCode())) * 31;
        Long l26 = this.videoWidth;
        int iHashCode14 = (iHashCode13 + (l26 == null ? 0 : l26.hashCode())) * 31;
        Long l27 = this.videoHeight;
        int iHashCode15 = (iHashCode14 + (l27 == null ? 0 : l27.hashCode())) * 31;
        Boolean bool = this.isPaySubscribe;
        return iHashCode15 + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean isPaySubscribe() {
        return this.isPaySubscribe;
    }

    public final List<Object> toList() {
        return c0.i(this.title, this.url, this.urlId, this.time, this.cover, this.cover_1_1, this.digest, this.itemShowType, this.play_length, this.play_url, this.player, this.vid, this.picNum, this.videoWidth, this.videoHeight, this.isPaySubscribe);
    }

    public String toString() {
        return "MassSendCardMsgItem(title=" + this.title + ", url=" + this.url + ", urlId=" + this.urlId + ", time=" + this.time + ", cover=" + this.cover + ", cover_1_1=" + this.cover_1_1 + ", digest=" + this.digest + ", itemShowType=" + this.itemShowType + ", play_length=" + this.play_length + ", play_url=" + this.play_url + ", player=" + this.player + ", vid=" + this.vid + ", picNum=" + this.picNum + ", videoWidth=" + this.videoWidth + ", videoHeight=" + this.videoHeight + ", isPaySubscribe=" + this.isPaySubscribe + ')';
    }

    public MassSendCardMsgItem(String str, String str2, String str3, Long l16, String str4, String str5, String str6, Long l17, Long l18, String str7, String str8, String str9, Long l19, Long l26, Long l27, Boolean bool) {
        this.title = str;
        this.url = str2;
        this.urlId = str3;
        this.time = l16;
        this.cover = str4;
        this.cover_1_1 = str5;
        this.digest = str6;
        this.itemShowType = l17;
        this.play_length = l18;
        this.play_url = str7;
        this.player = str8;
        this.vid = str9;
        this.picNum = l19;
        this.videoWidth = l26;
        this.videoHeight = l27;
        this.isPaySubscribe = bool;
    }

    public /* synthetic */ MassSendCardMsgItem(String str, String str2, String str3, Long l16, String str4, String str5, String str6, Long l17, Long l18, String str7, String str8, String str9, Long l19, Long l26, Long l27, Boolean bool, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : str2, (i16 & 4) != 0 ? null : str3, (i16 & 8) != 0 ? null : l16, (i16 & 16) != 0 ? null : str4, (i16 & 32) != 0 ? null : str5, (i16 & 64) != 0 ? null : str6, (i16 & 128) != 0 ? null : l17, (i16 & 256) != 0 ? null : l18, (i16 & 512) != 0 ? null : str7, (i16 & 1024) != 0 ? null : str8, (i16 & 2048) != 0 ? null : str9, (i16 & 4096) != 0 ? null : l19, (i16 & 8192) != 0 ? null : l26, (i16 & 16384) != 0 ? null : l27, (i16 & 32768) != 0 ? null : bool);
    }
}
