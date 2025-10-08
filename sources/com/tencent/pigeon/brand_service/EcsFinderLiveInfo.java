package com.tencent.pigeon.brand_service;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0007J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\fJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J2\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0019J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/pigeon/brand_service/EcsFinderLiveInfo;", "", "finderExportId", "", "liveStatus", "", "liveDesc", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "getFinderExportId", "()Ljava/lang/String;", "getLiveDesc", "getLiveStatus", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)Lcom/tencent/pigeon/brand_service/EcsFinderLiveInfo;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class EcsFinderLiveInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String finderExportId;
    private final String liveDesc;
    private final Long liveStatus;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/brand_service/EcsFinderLiveInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/brand_service/EcsFinderLiveInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final EcsFinderLiveInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            String str = (String) list.get(0);
            Object obj = list.get(1);
            return new EcsFinderLiveInfo(str, obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj, (String) list.get(2));
        }
    }

    public EcsFinderLiveInfo() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ EcsFinderLiveInfo copy$default(EcsFinderLiveInfo ecsFinderLiveInfo, String str, Long l16, String str2, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = ecsFinderLiveInfo.finderExportId;
        }
        if ((i16 & 2) != 0) {
            l16 = ecsFinderLiveInfo.liveStatus;
        }
        if ((i16 & 4) != 0) {
            str2 = ecsFinderLiveInfo.liveDesc;
        }
        return ecsFinderLiveInfo.copy(str, l16, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getFinderExportId() {
        return this.finderExportId;
    }

    /* renamed from: component2, reason: from getter */
    public final Long getLiveStatus() {
        return this.liveStatus;
    }

    /* renamed from: component3, reason: from getter */
    public final String getLiveDesc() {
        return this.liveDesc;
    }

    public final EcsFinderLiveInfo copy(String finderExportId, Long liveStatus, String liveDesc) {
        return new EcsFinderLiveInfo(finderExportId, liveStatus, liveDesc);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EcsFinderLiveInfo)) {
            return false;
        }
        EcsFinderLiveInfo ecsFinderLiveInfo = (EcsFinderLiveInfo) other;
        return o.b(this.finderExportId, ecsFinderLiveInfo.finderExportId) && o.b(this.liveStatus, ecsFinderLiveInfo.liveStatus) && o.b(this.liveDesc, ecsFinderLiveInfo.liveDesc);
    }

    public final String getFinderExportId() {
        return this.finderExportId;
    }

    public final String getLiveDesc() {
        return this.liveDesc;
    }

    public final Long getLiveStatus() {
        return this.liveStatus;
    }

    public int hashCode() {
        String str = this.finderExportId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l16 = this.liveStatus;
        int iHashCode2 = (iHashCode + (l16 == null ? 0 : l16.hashCode())) * 31;
        String str2 = this.liveDesc;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.finderExportId, this.liveStatus, this.liveDesc);
    }

    public String toString() {
        return "EcsFinderLiveInfo(finderExportId=" + this.finderExportId + ", liveStatus=" + this.liveStatus + ", liveDesc=" + this.liveDesc + ')';
    }

    public EcsFinderLiveInfo(String str, Long l16, String str2) {
        this.finderExportId = str;
        this.liveStatus = l16;
        this.liveDesc = str2;
    }

    public /* synthetic */ EcsFinderLiveInfo(String str, Long l16, String str2, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : l16, (i16 & 4) != 0 ? null : str2);
    }
}
