package com.tencent.pigeon.mm_foundation;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 (2\u00020\u0001:\u0001(BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0002\u0010\fJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003Jb\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH\u00c6\u0001\u00a2\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010#\u001a\u00020$H\u00d6\u0001J\u000e\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010&J\t\u0010'\u001a\u00020\u000bH\u00d6\u0001R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0013\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0014\u0010\u0011R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0002\u0010\u000eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u00a8\u0006)"}, d2 = {"Lcom/tencent/pigeon/mm_foundation/ImageLoadPerformanceInfo;", "", "isNetwork", "", "startTimeStamp", "", "endTimeStamp", "downloadFail", "downloadErrorCode", "decodeFail", "url", "", "(Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/String;)V", "getDecodeFail", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDownloadErrorCode", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getDownloadFail", "getEndTimeStamp", "getStartTimeStamp", "getUrl", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/tencent/pigeon/mm_foundation/ImageLoadPerformanceInfo;", "equals", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class ImageLoadPerformanceInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Boolean decodeFail;
    private final Long downloadErrorCode;
    private final Boolean downloadFail;
    private final Long endTimeStamp;
    private final Boolean isNetwork;
    private final Long startTimeStamp;
    private final String url;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/mm_foundation/ImageLoadPerformanceInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/mm_foundation/ImageLoadPerformanceInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final ImageLoadPerformanceInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            Boolean bool = (Boolean) list.get(0);
            Object obj = list.get(1);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            Object obj2 = list.get(2);
            Long lValueOf2 = obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2;
            Boolean bool2 = (Boolean) list.get(3);
            Object obj3 = list.get(4);
            return new ImageLoadPerformanceInfo(bool, lValueOf, lValueOf2, bool2, obj3 instanceof Integer ? Long.valueOf(((Number) obj3).intValue()) : (Long) obj3, (Boolean) list.get(5), (String) list.get(6));
        }
    }

    public ImageLoadPerformanceInfo() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ ImageLoadPerformanceInfo copy$default(ImageLoadPerformanceInfo imageLoadPerformanceInfo, Boolean bool, Long l16, Long l17, Boolean bool2, Long l18, Boolean bool3, String str, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            bool = imageLoadPerformanceInfo.isNetwork;
        }
        if ((i16 & 2) != 0) {
            l16 = imageLoadPerformanceInfo.startTimeStamp;
        }
        Long l19 = l16;
        if ((i16 & 4) != 0) {
            l17 = imageLoadPerformanceInfo.endTimeStamp;
        }
        Long l26 = l17;
        if ((i16 & 8) != 0) {
            bool2 = imageLoadPerformanceInfo.downloadFail;
        }
        Boolean bool4 = bool2;
        if ((i16 & 16) != 0) {
            l18 = imageLoadPerformanceInfo.downloadErrorCode;
        }
        Long l27 = l18;
        if ((i16 & 32) != 0) {
            bool3 = imageLoadPerformanceInfo.decodeFail;
        }
        Boolean bool5 = bool3;
        if ((i16 & 64) != 0) {
            str = imageLoadPerformanceInfo.url;
        }
        return imageLoadPerformanceInfo.copy(bool, l19, l26, bool4, l27, bool5, str);
    }

    /* renamed from: component1, reason: from getter */
    public final Boolean getIsNetwork() {
        return this.isNetwork;
    }

    /* renamed from: component2, reason: from getter */
    public final Long getStartTimeStamp() {
        return this.startTimeStamp;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getEndTimeStamp() {
        return this.endTimeStamp;
    }

    /* renamed from: component4, reason: from getter */
    public final Boolean getDownloadFail() {
        return this.downloadFail;
    }

    /* renamed from: component5, reason: from getter */
    public final Long getDownloadErrorCode() {
        return this.downloadErrorCode;
    }

    /* renamed from: component6, reason: from getter */
    public final Boolean getDecodeFail() {
        return this.decodeFail;
    }

    /* renamed from: component7, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final ImageLoadPerformanceInfo copy(Boolean isNetwork, Long startTimeStamp, Long endTimeStamp, Boolean downloadFail, Long downloadErrorCode, Boolean decodeFail, String url) {
        return new ImageLoadPerformanceInfo(isNetwork, startTimeStamp, endTimeStamp, downloadFail, downloadErrorCode, decodeFail, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageLoadPerformanceInfo)) {
            return false;
        }
        ImageLoadPerformanceInfo imageLoadPerformanceInfo = (ImageLoadPerformanceInfo) other;
        return o.b(this.isNetwork, imageLoadPerformanceInfo.isNetwork) && o.b(this.startTimeStamp, imageLoadPerformanceInfo.startTimeStamp) && o.b(this.endTimeStamp, imageLoadPerformanceInfo.endTimeStamp) && o.b(this.downloadFail, imageLoadPerformanceInfo.downloadFail) && o.b(this.downloadErrorCode, imageLoadPerformanceInfo.downloadErrorCode) && o.b(this.decodeFail, imageLoadPerformanceInfo.decodeFail) && o.b(this.url, imageLoadPerformanceInfo.url);
    }

    public final Boolean getDecodeFail() {
        return this.decodeFail;
    }

    public final Long getDownloadErrorCode() {
        return this.downloadErrorCode;
    }

    public final Boolean getDownloadFail() {
        return this.downloadFail;
    }

    public final Long getEndTimeStamp() {
        return this.endTimeStamp;
    }

    public final Long getStartTimeStamp() {
        return this.startTimeStamp;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        Boolean bool = this.isNetwork;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l16 = this.startTimeStamp;
        int iHashCode2 = (iHashCode + (l16 == null ? 0 : l16.hashCode())) * 31;
        Long l17 = this.endTimeStamp;
        int iHashCode3 = (iHashCode2 + (l17 == null ? 0 : l17.hashCode())) * 31;
        Boolean bool2 = this.downloadFail;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Long l18 = this.downloadErrorCode;
        int iHashCode5 = (iHashCode4 + (l18 == null ? 0 : l18.hashCode())) * 31;
        Boolean bool3 = this.decodeFail;
        int iHashCode6 = (iHashCode5 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str = this.url;
        return iHashCode6 + (str != null ? str.hashCode() : 0);
    }

    public final Boolean isNetwork() {
        return this.isNetwork;
    }

    public final List<Object> toList() {
        return c0.i(this.isNetwork, this.startTimeStamp, this.endTimeStamp, this.downloadFail, this.downloadErrorCode, this.decodeFail, this.url);
    }

    public String toString() {
        return "ImageLoadPerformanceInfo(isNetwork=" + this.isNetwork + ", startTimeStamp=" + this.startTimeStamp + ", endTimeStamp=" + this.endTimeStamp + ", downloadFail=" + this.downloadFail + ", downloadErrorCode=" + this.downloadErrorCode + ", decodeFail=" + this.decodeFail + ", url=" + this.url + ')';
    }

    public ImageLoadPerformanceInfo(Boolean bool, Long l16, Long l17, Boolean bool2, Long l18, Boolean bool3, String str) {
        this.isNetwork = bool;
        this.startTimeStamp = l16;
        this.endTimeStamp = l17;
        this.downloadFail = bool2;
        this.downloadErrorCode = l18;
        this.decodeFail = bool3;
        this.url = str;
    }

    public /* synthetic */ ImageLoadPerformanceInfo(Boolean bool, Long l16, Long l17, Boolean bool2, Long l18, Boolean bool3, String str, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : bool, (i16 & 2) != 0 ? null : l16, (i16 & 4) != 0 ? null : l17, (i16 & 8) != 0 ? null : bool2, (i16 & 16) != 0 ? null : l18, (i16 & 32) != 0 ? null : bool3, (i16 & 64) != 0 ? null : str);
    }
}
