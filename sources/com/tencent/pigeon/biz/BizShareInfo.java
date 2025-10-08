package com.tencent.pigeon.biz;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 02\u00020\u0001:\u00010B}\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u000eJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0014J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0014J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0086\u0001\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010+\u001a\u00020,H\u00d6\u0001J\u000e\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010.J\t\u0010/\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0010\u00a8\u00061"}, d2 = {"Lcom/tencent/pigeon/biz/BizShareInfo;", "", "shareType", "", "url", "", FFmpegMetadataRetriever.METADATA_KEY_TITLE, "imgUrl", "desc", "itemShowType", "srcUsername", "displayUsername", "msgSvrId", "msgId", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDesc", "()Ljava/lang/String;", "getDisplayUsername", "getImgUrl", "getItemShowType", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getMsgId", "getMsgSvrId", "getShareType", "getSrcUsername", "getTitle", "getUrl", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/tencent/pigeon/biz/BizShareInfo;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class BizShareInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String desc;
    private final String displayUsername;
    private final String imgUrl;
    private final Long itemShowType;
    private final String msgId;
    private final String msgSvrId;
    private final Long shareType;
    private final String srcUsername;
    private final String title;
    private final String url;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz/BizShareInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz/BizShareInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BizShareInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            String str = (String) list.get(1);
            String str2 = (String) list.get(2);
            String str3 = (String) list.get(3);
            String str4 = (String) list.get(4);
            Object obj2 = list.get(5);
            return new BizShareInfo(lValueOf, str, str2, str3, str4, obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2, (String) list.get(6), (String) list.get(7), (String) list.get(8), (String) list.get(9));
        }
    }

    public BizShareInfo() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    /* renamed from: component1, reason: from getter */
    public final Long getShareType() {
        return this.shareType;
    }

    /* renamed from: component10, reason: from getter */
    public final String getMsgId() {
        return this.msgId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component4, reason: from getter */
    public final String getImgUrl() {
        return this.imgUrl;
    }

    /* renamed from: component5, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    /* renamed from: component6, reason: from getter */
    public final Long getItemShowType() {
        return this.itemShowType;
    }

    /* renamed from: component7, reason: from getter */
    public final String getSrcUsername() {
        return this.srcUsername;
    }

    /* renamed from: component8, reason: from getter */
    public final String getDisplayUsername() {
        return this.displayUsername;
    }

    /* renamed from: component9, reason: from getter */
    public final String getMsgSvrId() {
        return this.msgSvrId;
    }

    public final BizShareInfo copy(Long shareType, String url, String str, String imgUrl, String desc, Long itemShowType, String srcUsername, String displayUsername, String msgSvrId, String msgId) {
        return new BizShareInfo(shareType, url, str, imgUrl, desc, itemShowType, srcUsername, displayUsername, msgSvrId, msgId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BizShareInfo)) {
            return false;
        }
        BizShareInfo bizShareInfo = (BizShareInfo) other;
        return o.b(this.shareType, bizShareInfo.shareType) && o.b(this.url, bizShareInfo.url) && o.b(this.title, bizShareInfo.title) && o.b(this.imgUrl, bizShareInfo.imgUrl) && o.b(this.desc, bizShareInfo.desc) && o.b(this.itemShowType, bizShareInfo.itemShowType) && o.b(this.srcUsername, bizShareInfo.srcUsername) && o.b(this.displayUsername, bizShareInfo.displayUsername) && o.b(this.msgSvrId, bizShareInfo.msgSvrId) && o.b(this.msgId, bizShareInfo.msgId);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getDisplayUsername() {
        return this.displayUsername;
    }

    public final String getImgUrl() {
        return this.imgUrl;
    }

    public final Long getItemShowType() {
        return this.itemShowType;
    }

    public final String getMsgId() {
        return this.msgId;
    }

    public final String getMsgSvrId() {
        return this.msgSvrId;
    }

    public final Long getShareType() {
        return this.shareType;
    }

    public final String getSrcUsername() {
        return this.srcUsername;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        Long l16 = this.shareType;
        int iHashCode = (l16 == null ? 0 : l16.hashCode()) * 31;
        String str = this.url;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imgUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.desc;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l17 = this.itemShowType;
        int iHashCode6 = (iHashCode5 + (l17 == null ? 0 : l17.hashCode())) * 31;
        String str5 = this.srcUsername;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.displayUsername;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.msgSvrId;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.msgId;
        return iHashCode9 + (str8 != null ? str8.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.shareType, this.url, this.title, this.imgUrl, this.desc, this.itemShowType, this.srcUsername, this.displayUsername, this.msgSvrId, this.msgId);
    }

    public String toString() {
        return "BizShareInfo(shareType=" + this.shareType + ", url=" + this.url + ", title=" + this.title + ", imgUrl=" + this.imgUrl + ", desc=" + this.desc + ", itemShowType=" + this.itemShowType + ", srcUsername=" + this.srcUsername + ", displayUsername=" + this.displayUsername + ", msgSvrId=" + this.msgSvrId + ", msgId=" + this.msgId + ')';
    }

    public BizShareInfo(Long l16, String str, String str2, String str3, String str4, Long l17, String str5, String str6, String str7, String str8) {
        this.shareType = l16;
        this.url = str;
        this.title = str2;
        this.imgUrl = str3;
        this.desc = str4;
        this.itemShowType = l17;
        this.srcUsername = str5;
        this.displayUsername = str6;
        this.msgSvrId = str7;
        this.msgId = str8;
    }

    public /* synthetic */ BizShareInfo(Long l16, String str, String str2, String str3, String str4, Long l17, String str5, String str6, String str7, String str8, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : l16, (i16 & 2) != 0 ? null : str, (i16 & 4) != 0 ? null : str2, (i16 & 8) != 0 ? null : str3, (i16 & 16) != 0 ? null : str4, (i16 & 32) != 0 ? null : l17, (i16 & 64) != 0 ? null : str5, (i16 & 128) != 0 ? null : str6, (i16 & 256) != 0 ? null : str7, (i16 & 512) == 0 ? str8 : null);
    }
}
