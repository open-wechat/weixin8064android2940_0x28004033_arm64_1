package com.tencent.pigeon.biz_base;

import gl.d4;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 &2\u00020\u0001:\u0001&BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\nH\u00c6\u0003\u00a2\u0006\u0002\u0010\rJV\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u00c6\u0001\u00a2\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010!\u001a\u00020\"H\u00d6\u0001J\u000e\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010$J\t\u0010%\u001a\u00020\u0006H\u00d6\u0001R\u0015\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0013\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006'"}, d2 = {"Lcom/tencent/pigeon/biz_base/BizFinderLiveStats;", "", "finderObjId", "", "liveId", d4.COL_USERNAME, "", "onlineCount", "liveStatus", "disableAutoPlay", "", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)V", "getDisableAutoPlay", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getFinderObjId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLiveId", "getLiveStatus", "getOnlineCount", "getUsername", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)Lcom/tencent/pigeon/biz_base/BizFinderLiveStats;", "equals", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.dex */
public final /* data */ class BizFinderLiveStats {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Boolean disableAutoPlay;
    private final Long finderObjId;
    private final Long liveId;
    private final Long liveStatus;
    private final Long onlineCount;
    private final String username;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz_base/BizFinderLiveStats$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz_base/BizFinderLiveStats;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BizFinderLiveStats fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            Object obj2 = list.get(1);
            Long lValueOf2 = obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2;
            String str = (String) list.get(2);
            Object obj3 = list.get(3);
            Long lValueOf3 = obj3 instanceof Integer ? Long.valueOf(((Number) obj3).intValue()) : (Long) obj3;
            Object obj4 = list.get(4);
            return new BizFinderLiveStats(lValueOf, lValueOf2, str, lValueOf3, obj4 instanceof Integer ? Long.valueOf(((Number) obj4).intValue()) : (Long) obj4, (Boolean) list.get(5));
        }
    }

    public BizFinderLiveStats() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ BizFinderLiveStats copy$default(BizFinderLiveStats bizFinderLiveStats, Long l16, Long l17, String str, Long l18, Long l19, Boolean bool, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            l16 = bizFinderLiveStats.finderObjId;
        }
        if ((i16 & 2) != 0) {
            l17 = bizFinderLiveStats.liveId;
        }
        Long l26 = l17;
        if ((i16 & 4) != 0) {
            str = bizFinderLiveStats.username;
        }
        String str2 = str;
        if ((i16 & 8) != 0) {
            l18 = bizFinderLiveStats.onlineCount;
        }
        Long l27 = l18;
        if ((i16 & 16) != 0) {
            l19 = bizFinderLiveStats.liveStatus;
        }
        Long l28 = l19;
        if ((i16 & 32) != 0) {
            bool = bizFinderLiveStats.disableAutoPlay;
        }
        return bizFinderLiveStats.copy(l16, l26, str2, l27, l28, bool);
    }

    /* renamed from: component1, reason: from getter */
    public final Long getFinderObjId() {
        return this.finderObjId;
    }

    /* renamed from: component2, reason: from getter */
    public final Long getLiveId() {
        return this.liveId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* renamed from: component4, reason: from getter */
    public final Long getOnlineCount() {
        return this.onlineCount;
    }

    /* renamed from: component5, reason: from getter */
    public final Long getLiveStatus() {
        return this.liveStatus;
    }

    /* renamed from: component6, reason: from getter */
    public final Boolean getDisableAutoPlay() {
        return this.disableAutoPlay;
    }

    public final BizFinderLiveStats copy(Long finderObjId, Long liveId, String username, Long onlineCount, Long liveStatus, Boolean disableAutoPlay) {
        return new BizFinderLiveStats(finderObjId, liveId, username, onlineCount, liveStatus, disableAutoPlay);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BizFinderLiveStats)) {
            return false;
        }
        BizFinderLiveStats bizFinderLiveStats = (BizFinderLiveStats) other;
        return o.b(this.finderObjId, bizFinderLiveStats.finderObjId) && o.b(this.liveId, bizFinderLiveStats.liveId) && o.b(this.username, bizFinderLiveStats.username) && o.b(this.onlineCount, bizFinderLiveStats.onlineCount) && o.b(this.liveStatus, bizFinderLiveStats.liveStatus) && o.b(this.disableAutoPlay, bizFinderLiveStats.disableAutoPlay);
    }

    public final Boolean getDisableAutoPlay() {
        return this.disableAutoPlay;
    }

    public final Long getFinderObjId() {
        return this.finderObjId;
    }

    public final Long getLiveId() {
        return this.liveId;
    }

    public final Long getLiveStatus() {
        return this.liveStatus;
    }

    public final Long getOnlineCount() {
        return this.onlineCount;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        Long l16 = this.finderObjId;
        int iHashCode = (l16 == null ? 0 : l16.hashCode()) * 31;
        Long l17 = this.liveId;
        int iHashCode2 = (iHashCode + (l17 == null ? 0 : l17.hashCode())) * 31;
        String str = this.username;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l18 = this.onlineCount;
        int iHashCode4 = (iHashCode3 + (l18 == null ? 0 : l18.hashCode())) * 31;
        Long l19 = this.liveStatus;
        int iHashCode5 = (iHashCode4 + (l19 == null ? 0 : l19.hashCode())) * 31;
        Boolean bool = this.disableAutoPlay;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.finderObjId, this.liveId, this.username, this.onlineCount, this.liveStatus, this.disableAutoPlay);
    }

    public String toString() {
        return "BizFinderLiveStats(finderObjId=" + this.finderObjId + ", liveId=" + this.liveId + ", username=" + this.username + ", onlineCount=" + this.onlineCount + ", liveStatus=" + this.liveStatus + ", disableAutoPlay=" + this.disableAutoPlay + ')';
    }

    public BizFinderLiveStats(Long l16, Long l17, String str, Long l18, Long l19, Boolean bool) {
        this.finderObjId = l16;
        this.liveId = l17;
        this.username = str;
        this.onlineCount = l18;
        this.liveStatus = l19;
        this.disableAutoPlay = bool;
    }

    public /* synthetic */ BizFinderLiveStats(Long l16, Long l17, String str, Long l18, Long l19, Boolean bool, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : l16, (i16 & 2) != 0 ? null : l17, (i16 & 4) != 0 ? null : str, (i16 & 8) != 0 ? null : l18, (i16 & 16) != 0 ? null : l19, (i16 & 32) != 0 ? null : bool);
    }
}
