package com.tencent.pigeon.biz_base;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import gl.d4;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 72\u00020\u0001:\u00017B\u0089\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0002\u0010\u0011J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001aJ\u000b\u0010#\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001aJ\u000b\u0010&\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001aJ\u000b\u0010,\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\u0092\u0001\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u00c6\u0001\u00a2\u0006\u0002\u0010.J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00102\u001a\u000203H\u00d6\u0001J\u000e\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000105J\t\u00106\u001a\u00020\u0006H\u00d6\u0001R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001c\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001e\u0010\u001aR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018\u00a8\u00068"}, d2 = {"Lcom/tencent/pigeon/biz_base/BizMinimizeInfo;", "", d4.COL_LOCALID, "", "svrId", "url", "", "userName", "nickName", FFmpegMetadataRetriever.METADATA_KEY_TITLE, "coverUrl", "itemShowType", "coverImage", "", "animatedImage", "animatedImageRect", "Lcom/tencent/pigeon/biz_base/BizRect;", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;[B[BLcom/tencent/pigeon/biz_base/BizRect;)V", "getAnimatedImage", "()[B", "getAnimatedImageRect", "()Lcom/tencent/pigeon/biz_base/BizRect;", "getCoverImage", "getCoverUrl", "()Ljava/lang/String;", "getItemShowType", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLocalId", "getNickName", "getSvrId", "getTitle", "getUrl", "getUserName", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;[B[BLcom/tencent/pigeon/biz_base/BizRect;)Lcom/tencent/pigeon/biz_base/BizMinimizeInfo;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class BizMinimizeInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final byte[] animatedImage;
    private final BizRect animatedImageRect;
    private final byte[] coverImage;
    private final String coverUrl;
    private final Long itemShowType;
    private final Long localId;
    private final String nickName;
    private final Long svrId;
    private final String title;
    private final String url;
    private final String userName;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz_base/BizMinimizeInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz_base/BizMinimizeInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BizMinimizeInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            Object obj2 = list.get(1);
            Long lValueOf2 = obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2;
            String str = (String) list.get(2);
            String str2 = (String) list.get(3);
            String str3 = (String) list.get(4);
            String str4 = (String) list.get(5);
            String str5 = (String) list.get(6);
            Object obj3 = list.get(7);
            Long lValueOf3 = obj3 instanceof Integer ? Long.valueOf(((Number) obj3).intValue()) : (Long) obj3;
            byte[] bArr = (byte[]) list.get(8);
            byte[] bArr2 = (byte[]) list.get(9);
            List<? extends Object> list2 = (List) list.get(10);
            return new BizMinimizeInfo(lValueOf, lValueOf2, str, str2, str3, str4, str5, lValueOf3, bArr, bArr2, list2 != null ? BizRect.INSTANCE.fromList(list2) : null);
        }
    }

    public BizMinimizeInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    /* renamed from: component1, reason: from getter */
    public final Long getLocalId() {
        return this.localId;
    }

    /* renamed from: component10, reason: from getter */
    public final byte[] getAnimatedImage() {
        return this.animatedImage;
    }

    /* renamed from: component11, reason: from getter */
    public final BizRect getAnimatedImageRect() {
        return this.animatedImageRect;
    }

    /* renamed from: component2, reason: from getter */
    public final Long getSvrId() {
        return this.svrId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: component4, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    /* renamed from: component5, reason: from getter */
    public final String getNickName() {
        return this.nickName;
    }

    /* renamed from: component6, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component7, reason: from getter */
    public final String getCoverUrl() {
        return this.coverUrl;
    }

    /* renamed from: component8, reason: from getter */
    public final Long getItemShowType() {
        return this.itemShowType;
    }

    /* renamed from: component9, reason: from getter */
    public final byte[] getCoverImage() {
        return this.coverImage;
    }

    public final BizMinimizeInfo copy(Long localId, Long svrId, String url, String userName, String nickName, String title, String coverUrl, Long itemShowType, byte[] coverImage, byte[] animatedImage, BizRect animatedImageRect) {
        return new BizMinimizeInfo(localId, svrId, url, userName, nickName, title, coverUrl, itemShowType, coverImage, animatedImage, animatedImageRect);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BizMinimizeInfo)) {
            return false;
        }
        BizMinimizeInfo bizMinimizeInfo = (BizMinimizeInfo) other;
        return o.b(this.localId, bizMinimizeInfo.localId) && o.b(this.svrId, bizMinimizeInfo.svrId) && o.b(this.url, bizMinimizeInfo.url) && o.b(this.userName, bizMinimizeInfo.userName) && o.b(this.nickName, bizMinimizeInfo.nickName) && o.b(this.title, bizMinimizeInfo.title) && o.b(this.coverUrl, bizMinimizeInfo.coverUrl) && o.b(this.itemShowType, bizMinimizeInfo.itemShowType) && o.b(this.coverImage, bizMinimizeInfo.coverImage) && o.b(this.animatedImage, bizMinimizeInfo.animatedImage) && o.b(this.animatedImageRect, bizMinimizeInfo.animatedImageRect);
    }

    public final byte[] getAnimatedImage() {
        return this.animatedImage;
    }

    public final BizRect getAnimatedImageRect() {
        return this.animatedImageRect;
    }

    public final byte[] getCoverImage() {
        return this.coverImage;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final Long getItemShowType() {
        return this.itemShowType;
    }

    public final Long getLocalId() {
        return this.localId;
    }

    public final String getNickName() {
        return this.nickName;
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
        Long l16 = this.localId;
        int iHashCode = (l16 == null ? 0 : l16.hashCode()) * 31;
        Long l17 = this.svrId;
        int iHashCode2 = (iHashCode + (l17 == null ? 0 : l17.hashCode())) * 31;
        String str = this.url;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.userName;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.nickName;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.title;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.coverUrl;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l18 = this.itemShowType;
        int iHashCode8 = (iHashCode7 + (l18 == null ? 0 : l18.hashCode())) * 31;
        byte[] bArr = this.coverImage;
        int iHashCode9 = (iHashCode8 + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        byte[] bArr2 = this.animatedImage;
        int iHashCode10 = (iHashCode9 + (bArr2 == null ? 0 : Arrays.hashCode(bArr2))) * 31;
        BizRect bizRect = this.animatedImageRect;
        return iHashCode10 + (bizRect != null ? bizRect.hashCode() : 0);
    }

    public final List<Object> toList() {
        Object[] objArr = new Object[11];
        objArr[0] = this.localId;
        objArr[1] = this.svrId;
        objArr[2] = this.url;
        objArr[3] = this.userName;
        objArr[4] = this.nickName;
        objArr[5] = this.title;
        objArr[6] = this.coverUrl;
        objArr[7] = this.itemShowType;
        objArr[8] = this.coverImage;
        objArr[9] = this.animatedImage;
        BizRect bizRect = this.animatedImageRect;
        objArr[10] = bizRect != null ? bizRect.toList() : null;
        return c0.i(objArr);
    }

    public String toString() {
        return "BizMinimizeInfo(localId=" + this.localId + ", svrId=" + this.svrId + ", url=" + this.url + ", userName=" + this.userName + ", nickName=" + this.nickName + ", title=" + this.title + ", coverUrl=" + this.coverUrl + ", itemShowType=" + this.itemShowType + ", coverImage=" + Arrays.toString(this.coverImage) + ", animatedImage=" + Arrays.toString(this.animatedImage) + ", animatedImageRect=" + this.animatedImageRect + ')';
    }

    public BizMinimizeInfo(Long l16, Long l17, String str, String str2, String str3, String str4, String str5, Long l18, byte[] bArr, byte[] bArr2, BizRect bizRect) {
        this.localId = l16;
        this.svrId = l17;
        this.url = str;
        this.userName = str2;
        this.nickName = str3;
        this.title = str4;
        this.coverUrl = str5;
        this.itemShowType = l18;
        this.coverImage = bArr;
        this.animatedImage = bArr2;
        this.animatedImageRect = bizRect;
    }

    public /* synthetic */ BizMinimizeInfo(Long l16, Long l17, String str, String str2, String str3, String str4, String str5, Long l18, byte[] bArr, byte[] bArr2, BizRect bizRect, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : l16, (i16 & 2) != 0 ? null : l17, (i16 & 4) != 0 ? null : str, (i16 & 8) != 0 ? null : str2, (i16 & 16) != 0 ? null : str3, (i16 & 32) != 0 ? null : str4, (i16 & 64) != 0 ? null : str5, (i16 & 128) != 0 ? null : l18, (i16 & 256) != 0 ? null : bArr, (i16 & 512) != 0 ? null : bArr2, (i16 & 1024) == 0 ? bizRect : null);
    }
}
