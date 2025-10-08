package com.tencent.pigeon.biz_base;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\bJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ>\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001cJ\t\u0010\u001d\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\r\u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/pigeon/biz_base/FinderVideoPlayInfo;", "", "finder_object_nonce_id", "", "finder_object_id", "videoScrWidth", "", "videoScrHeight", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)V", "getFinder_object_id", "()Ljava/lang/String;", "getFinder_object_nonce_id", "getVideoScrHeight", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getVideoScrWidth", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)Lcom/tencent/pigeon/biz_base/FinderVideoPlayInfo;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class FinderVideoPlayInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String finder_object_id;
    private final String finder_object_nonce_id;
    private final Long videoScrHeight;
    private final Long videoScrWidth;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz_base/FinderVideoPlayInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz_base/FinderVideoPlayInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final FinderVideoPlayInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            String str = (String) list.get(0);
            String str2 = (String) list.get(1);
            Object obj = list.get(2);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            Object obj2 = list.get(3);
            return new FinderVideoPlayInfo(str, str2, lValueOf, obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2);
        }
    }

    public FinderVideoPlayInfo() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ FinderVideoPlayInfo copy$default(FinderVideoPlayInfo finderVideoPlayInfo, String str, String str2, Long l16, Long l17, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = finderVideoPlayInfo.finder_object_nonce_id;
        }
        if ((i16 & 2) != 0) {
            str2 = finderVideoPlayInfo.finder_object_id;
        }
        if ((i16 & 4) != 0) {
            l16 = finderVideoPlayInfo.videoScrWidth;
        }
        if ((i16 & 8) != 0) {
            l17 = finderVideoPlayInfo.videoScrHeight;
        }
        return finderVideoPlayInfo.copy(str, str2, l16, l17);
    }

    /* renamed from: component1, reason: from getter */
    public final String getFinder_object_nonce_id() {
        return this.finder_object_nonce_id;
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

    public final FinderVideoPlayInfo copy(String finder_object_nonce_id, String finder_object_id, Long videoScrWidth, Long videoScrHeight) {
        return new FinderVideoPlayInfo(finder_object_nonce_id, finder_object_id, videoScrWidth, videoScrHeight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinderVideoPlayInfo)) {
            return false;
        }
        FinderVideoPlayInfo finderVideoPlayInfo = (FinderVideoPlayInfo) other;
        return o.b(this.finder_object_nonce_id, finderVideoPlayInfo.finder_object_nonce_id) && o.b(this.finder_object_id, finderVideoPlayInfo.finder_object_id) && o.b(this.videoScrWidth, finderVideoPlayInfo.videoScrWidth) && o.b(this.videoScrHeight, finderVideoPlayInfo.videoScrHeight);
    }

    public final String getFinder_object_id() {
        return this.finder_object_id;
    }

    public final String getFinder_object_nonce_id() {
        return this.finder_object_nonce_id;
    }

    public final Long getVideoScrHeight() {
        return this.videoScrHeight;
    }

    public final Long getVideoScrWidth() {
        return this.videoScrWidth;
    }

    public int hashCode() {
        String str = this.finder_object_nonce_id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.finder_object_id;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l16 = this.videoScrWidth;
        int iHashCode3 = (iHashCode2 + (l16 == null ? 0 : l16.hashCode())) * 31;
        Long l17 = this.videoScrHeight;
        return iHashCode3 + (l17 != null ? l17.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.finder_object_nonce_id, this.finder_object_id, this.videoScrWidth, this.videoScrHeight);
    }

    public String toString() {
        return "FinderVideoPlayInfo(finder_object_nonce_id=" + this.finder_object_nonce_id + ", finder_object_id=" + this.finder_object_id + ", videoScrWidth=" + this.videoScrWidth + ", videoScrHeight=" + this.videoScrHeight + ')';
    }

    public FinderVideoPlayInfo(String str, String str2, Long l16, Long l17) {
        this.finder_object_nonce_id = str;
        this.finder_object_id = str2;
        this.videoScrWidth = l16;
        this.videoScrHeight = l17;
    }

    public /* synthetic */ FinderVideoPlayInfo(String str, String str2, Long l16, Long l17, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : str2, (i16 & 4) != 0 ? null : l16, (i16 & 8) != 0 ? null : l17);
    }
}
