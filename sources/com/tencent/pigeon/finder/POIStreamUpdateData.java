package com.tencent.pigeon.finder;

import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0001!B9\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\u0011\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\nH\u00c6\u0003JE\u0010\u0019\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nH\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006\""}, d2 = {"Lcom/tencent/pigeon/finder/POIStreamUpdateData;", "", "finderObjectPBDataArray", "", "", "nearbyInfoPBData", "containsNearby", "", "isReload", "prefetchCount", "", "(Ljava/util/List;[BZZJ)V", "getContainsNearby", "()Z", "getFinderObjectPBDataArray", "()Ljava/util/List;", "getNearbyInfoPBData", "()[B", "getPrefetchCount", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toList", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class POIStreamUpdateData {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean containsNearby;
    private final List<byte[]> finderObjectPBDataArray;
    private final boolean isReload;
    private final byte[] nearbyInfoPBData;
    private final long prefetchCount;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/finder/POIStreamUpdateData$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/finder/POIStreamUpdateData;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final POIStreamUpdateData fromList(List<? extends Object> list) {
            long jLongValue;
            o.g(list, "list");
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.ByteArray?>");
            List list2 = (List) obj;
            byte[] bArr = (byte[]) list.get(1);
            Object obj2 = list.get(2);
            o.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            Object obj3 = list.get(3);
            o.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
            Object obj4 = list.get(4);
            if (obj4 instanceof Integer) {
                jLongValue = ((Number) obj4).intValue();
            } else {
                o.e(obj4, "null cannot be cast to non-null type kotlin.Long");
                jLongValue = ((Long) obj4).longValue();
            }
            return new POIStreamUpdateData(list2, bArr, zBooleanValue, zBooleanValue2, jLongValue);
        }
    }

    public POIStreamUpdateData(List<byte[]> finderObjectPBDataArray, byte[] bArr, boolean z16, boolean z17, long j16) {
        o.g(finderObjectPBDataArray, "finderObjectPBDataArray");
        this.finderObjectPBDataArray = finderObjectPBDataArray;
        this.nearbyInfoPBData = bArr;
        this.containsNearby = z16;
        this.isReload = z17;
        this.prefetchCount = j16;
    }

    public static /* synthetic */ POIStreamUpdateData copy$default(POIStreamUpdateData pOIStreamUpdateData, List list, byte[] bArr, boolean z16, boolean z17, long j16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            list = pOIStreamUpdateData.finderObjectPBDataArray;
        }
        if ((i16 & 2) != 0) {
            bArr = pOIStreamUpdateData.nearbyInfoPBData;
        }
        byte[] bArr2 = bArr;
        if ((i16 & 4) != 0) {
            z16 = pOIStreamUpdateData.containsNearby;
        }
        boolean z18 = z16;
        if ((i16 & 8) != 0) {
            z17 = pOIStreamUpdateData.isReload;
        }
        boolean z19 = z17;
        if ((i16 & 16) != 0) {
            j16 = pOIStreamUpdateData.prefetchCount;
        }
        return pOIStreamUpdateData.copy(list, bArr2, z18, z19, j16);
    }

    public final List<byte[]> component1() {
        return this.finderObjectPBDataArray;
    }

    /* renamed from: component2, reason: from getter */
    public final byte[] getNearbyInfoPBData() {
        return this.nearbyInfoPBData;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getContainsNearby() {
        return this.containsNearby;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsReload() {
        return this.isReload;
    }

    /* renamed from: component5, reason: from getter */
    public final long getPrefetchCount() {
        return this.prefetchCount;
    }

    public final POIStreamUpdateData copy(List<byte[]> finderObjectPBDataArray, byte[] nearbyInfoPBData, boolean containsNearby, boolean isReload, long prefetchCount) {
        o.g(finderObjectPBDataArray, "finderObjectPBDataArray");
        return new POIStreamUpdateData(finderObjectPBDataArray, nearbyInfoPBData, containsNearby, isReload, prefetchCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof POIStreamUpdateData)) {
            return false;
        }
        POIStreamUpdateData pOIStreamUpdateData = (POIStreamUpdateData) other;
        return o.b(this.finderObjectPBDataArray, pOIStreamUpdateData.finderObjectPBDataArray) && o.b(this.nearbyInfoPBData, pOIStreamUpdateData.nearbyInfoPBData) && this.containsNearby == pOIStreamUpdateData.containsNearby && this.isReload == pOIStreamUpdateData.isReload && this.prefetchCount == pOIStreamUpdateData.prefetchCount;
    }

    public final boolean getContainsNearby() {
        return this.containsNearby;
    }

    public final List<byte[]> getFinderObjectPBDataArray() {
        return this.finderObjectPBDataArray;
    }

    public final byte[] getNearbyInfoPBData() {
        return this.nearbyInfoPBData;
    }

    public final long getPrefetchCount() {
        return this.prefetchCount;
    }

    public int hashCode() {
        int iHashCode = this.finderObjectPBDataArray.hashCode() * 31;
        byte[] bArr = this.nearbyInfoPBData;
        return ((((((iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31) + Boolean.hashCode(this.containsNearby)) * 31) + Boolean.hashCode(this.isReload)) * 31) + Long.hashCode(this.prefetchCount);
    }

    public final boolean isReload() {
        return this.isReload;
    }

    public final List<Object> toList() {
        return c0.i(this.finderObjectPBDataArray, this.nearbyInfoPBData, Boolean.valueOf(this.containsNearby), Boolean.valueOf(this.isReload), Long.valueOf(this.prefetchCount));
    }

    public String toString() {
        return "POIStreamUpdateData(finderObjectPBDataArray=" + this.finderObjectPBDataArray + ", nearbyInfoPBData=" + Arrays.toString(this.nearbyInfoPBData) + ", containsNearby=" + this.containsNearby + ", isReload=" + this.isReload + ", prefetchCount=" + this.prefetchCount + ')';
    }

    public /* synthetic */ POIStreamUpdateData(List list, byte[] bArr, boolean z16, boolean z17, long j16, int i16, i iVar) {
        this(list, (i16 & 2) != 0 ? null : bArr, z16, z17, j16);
    }
}
