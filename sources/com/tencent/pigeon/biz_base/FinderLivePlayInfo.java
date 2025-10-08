package com.tencent.pigeon.biz_base;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 '2\u00020\u0001:\u0001'BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u000bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJb\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001\u00a2\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\"\u001a\u00020#H\u00d6\u0001J\u000e\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010%J\t\u0010&\u001a\u00020\u0003H\u00d6\u0001R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0014\u0010\rR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0015\u0010\r\u00a8\u0006("}, d2 = {"Lcom/tencent/pigeon/biz_base/FinderLivePlayInfo;", "", "finder_export_id", "", "finder_object_id", "videoScrWidth", "", "videoScrHeight", "containerWidth", "containerHeight", "channelSource", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "getChannelSource", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getContainerHeight", "getContainerWidth", "getFinder_export_id", "()Ljava/lang/String;", "getFinder_object_id", "getVideoScrHeight", "getVideoScrWidth", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lcom/tencent/pigeon/biz_base/FinderLivePlayInfo;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class FinderLivePlayInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Long channelSource;
    private final Long containerHeight;
    private final Long containerWidth;
    private final String finder_export_id;
    private final String finder_object_id;
    private final Long videoScrHeight;
    private final Long videoScrWidth;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz_base/FinderLivePlayInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz_base/FinderLivePlayInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final FinderLivePlayInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            String str = (String) list.get(0);
            String str2 = (String) list.get(1);
            Object obj = list.get(2);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            Object obj2 = list.get(3);
            Long lValueOf2 = obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2;
            Object obj3 = list.get(4);
            Long lValueOf3 = obj3 instanceof Integer ? Long.valueOf(((Number) obj3).intValue()) : (Long) obj3;
            Object obj4 = list.get(5);
            Long lValueOf4 = obj4 instanceof Integer ? Long.valueOf(((Number) obj4).intValue()) : (Long) obj4;
            Object obj5 = list.get(6);
            return new FinderLivePlayInfo(str, str2, lValueOf, lValueOf2, lValueOf3, lValueOf4, obj5 instanceof Integer ? Long.valueOf(((Number) obj5).intValue()) : (Long) obj5);
        }
    }

    public FinderLivePlayInfo() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ FinderLivePlayInfo copy$default(FinderLivePlayInfo finderLivePlayInfo, String str, String str2, Long l16, Long l17, Long l18, Long l19, Long l26, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = finderLivePlayInfo.finder_export_id;
        }
        if ((i16 & 2) != 0) {
            str2 = finderLivePlayInfo.finder_object_id;
        }
        String str3 = str2;
        if ((i16 & 4) != 0) {
            l16 = finderLivePlayInfo.videoScrWidth;
        }
        Long l27 = l16;
        if ((i16 & 8) != 0) {
            l17 = finderLivePlayInfo.videoScrHeight;
        }
        Long l28 = l17;
        if ((i16 & 16) != 0) {
            l18 = finderLivePlayInfo.containerWidth;
        }
        Long l29 = l18;
        if ((i16 & 32) != 0) {
            l19 = finderLivePlayInfo.containerHeight;
        }
        Long l36 = l19;
        if ((i16 & 64) != 0) {
            l26 = finderLivePlayInfo.channelSource;
        }
        return finderLivePlayInfo.copy(str, str3, l27, l28, l29, l36, l26);
    }

    /* renamed from: component1, reason: from getter */
    public final String getFinder_export_id() {
        return this.finder_export_id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getFinder_object_id() {
        return this.finder_object_id;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getVideoScrWidth() {
        return this.videoScrWidth;
    }

    /* renamed from: component4, reason: from getter */
    public final Long getVideoScrHeight() {
        return this.videoScrHeight;
    }

    /* renamed from: component5, reason: from getter */
    public final Long getContainerWidth() {
        return this.containerWidth;
    }

    /* renamed from: component6, reason: from getter */
    public final Long getContainerHeight() {
        return this.containerHeight;
    }

    /* renamed from: component7, reason: from getter */
    public final Long getChannelSource() {
        return this.channelSource;
    }

    public final FinderLivePlayInfo copy(String finder_export_id, String finder_object_id, Long videoScrWidth, Long videoScrHeight, Long containerWidth, Long containerHeight, Long channelSource) {
        return new FinderLivePlayInfo(finder_export_id, finder_object_id, videoScrWidth, videoScrHeight, containerWidth, containerHeight, channelSource);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinderLivePlayInfo)) {
            return false;
        }
        FinderLivePlayInfo finderLivePlayInfo = (FinderLivePlayInfo) other;
        return o.b(this.finder_export_id, finderLivePlayInfo.finder_export_id) && o.b(this.finder_object_id, finderLivePlayInfo.finder_object_id) && o.b(this.videoScrWidth, finderLivePlayInfo.videoScrWidth) && o.b(this.videoScrHeight, finderLivePlayInfo.videoScrHeight) && o.b(this.containerWidth, finderLivePlayInfo.containerWidth) && o.b(this.containerHeight, finderLivePlayInfo.containerHeight) && o.b(this.channelSource, finderLivePlayInfo.channelSource);
    }

    public final Long getChannelSource() {
        return this.channelSource;
    }

    public final Long getContainerHeight() {
        return this.containerHeight;
    }

    public final Long getContainerWidth() {
        return this.containerWidth;
    }

    public final String getFinder_export_id() {
        return this.finder_export_id;
    }

    public final String getFinder_object_id() {
        return this.finder_object_id;
    }

    public final Long getVideoScrHeight() {
        return this.videoScrHeight;
    }

    public final Long getVideoScrWidth() {
        return this.videoScrWidth;
    }

    public int hashCode() {
        String str = this.finder_export_id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.finder_object_id;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l16 = this.videoScrWidth;
        int iHashCode3 = (iHashCode2 + (l16 == null ? 0 : l16.hashCode())) * 31;
        Long l17 = this.videoScrHeight;
        int iHashCode4 = (iHashCode3 + (l17 == null ? 0 : l17.hashCode())) * 31;
        Long l18 = this.containerWidth;
        int iHashCode5 = (iHashCode4 + (l18 == null ? 0 : l18.hashCode())) * 31;
        Long l19 = this.containerHeight;
        int iHashCode6 = (iHashCode5 + (l19 == null ? 0 : l19.hashCode())) * 31;
        Long l26 = this.channelSource;
        return iHashCode6 + (l26 != null ? l26.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.finder_export_id, this.finder_object_id, this.videoScrWidth, this.videoScrHeight, this.containerWidth, this.containerHeight, this.channelSource);
    }

    public String toString() {
        return "FinderLivePlayInfo(finder_export_id=" + this.finder_export_id + ", finder_object_id=" + this.finder_object_id + ", videoScrWidth=" + this.videoScrWidth + ", videoScrHeight=" + this.videoScrHeight + ", containerWidth=" + this.containerWidth + ", containerHeight=" + this.containerHeight + ", channelSource=" + this.channelSource + ')';
    }

    public FinderLivePlayInfo(String str, String str2, Long l16, Long l17, Long l18, Long l19, Long l26) {
        this.finder_export_id = str;
        this.finder_object_id = str2;
        this.videoScrWidth = l16;
        this.videoScrHeight = l17;
        this.containerWidth = l18;
        this.containerHeight = l19;
        this.channelSource = l26;
    }

    public /* synthetic */ FinderLivePlayInfo(String str, String str2, Long l16, Long l17, Long l18, Long l19, Long l26, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : str2, (i16 & 4) != 0 ? null : l16, (i16 & 8) != 0 ? null : l17, (i16 & 16) != 0 ? null : l18, (i16 & 32) != 0 ? null : l19, (i16 & 64) != 0 ? null : l26);
    }
}
