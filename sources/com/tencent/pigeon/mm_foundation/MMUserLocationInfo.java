package com.tencent.pigeon.mm_foundation;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0018J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/pigeon/mm_foundation/MMUserLocationInfo;", "", "longitude", "", "latitude", "horizontalAccuracy", "verticalAccuracy", "(DDDD)V", "getHorizontalAccuracy", "()D", "getLatitude", "getLongitude", "getVerticalAccuracy", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class MMUserLocationInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final double horizontalAccuracy;
    private final double latitude;
    private final double longitude;
    private final double verticalAccuracy;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/mm_foundation/MMUserLocationInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/mm_foundation/MMUserLocationInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final MMUserLocationInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue = ((Double) obj).doubleValue();
            Object obj2 = list.get(1);
            o.e(obj2, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue2 = ((Double) obj2).doubleValue();
            Object obj3 = list.get(2);
            o.e(obj3, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue3 = ((Double) obj3).doubleValue();
            Object obj4 = list.get(3);
            o.e(obj4, "null cannot be cast to non-null type kotlin.Double");
            return new MMUserLocationInfo(dDoubleValue, dDoubleValue2, dDoubleValue3, ((Double) obj4).doubleValue());
        }
    }

    public MMUserLocationInfo(double d16, double d17, double d18, double d19) {
        this.longitude = d16;
        this.latitude = d17;
        this.horizontalAccuracy = d18;
        this.verticalAccuracy = d19;
    }

    /* renamed from: component1, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    /* renamed from: component2, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* renamed from: component3, reason: from getter */
    public final double getHorizontalAccuracy() {
        return this.horizontalAccuracy;
    }

    /* renamed from: component4, reason: from getter */
    public final double getVerticalAccuracy() {
        return this.verticalAccuracy;
    }

    public final MMUserLocationInfo copy(double longitude, double latitude, double horizontalAccuracy, double verticalAccuracy) {
        return new MMUserLocationInfo(longitude, latitude, horizontalAccuracy, verticalAccuracy);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MMUserLocationInfo)) {
            return false;
        }
        MMUserLocationInfo mMUserLocationInfo = (MMUserLocationInfo) other;
        return Double.compare(this.longitude, mMUserLocationInfo.longitude) == 0 && Double.compare(this.latitude, mMUserLocationInfo.latitude) == 0 && Double.compare(this.horizontalAccuracy, mMUserLocationInfo.horizontalAccuracy) == 0 && Double.compare(this.verticalAccuracy, mMUserLocationInfo.verticalAccuracy) == 0;
    }

    public final double getHorizontalAccuracy() {
        return this.horizontalAccuracy;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final double getVerticalAccuracy() {
        return this.verticalAccuracy;
    }

    public int hashCode() {
        return (((((Double.hashCode(this.longitude) * 31) + Double.hashCode(this.latitude)) * 31) + Double.hashCode(this.horizontalAccuracy)) * 31) + Double.hashCode(this.verticalAccuracy);
    }

    public final List<Object> toList() {
        return c0.i(Double.valueOf(this.longitude), Double.valueOf(this.latitude), Double.valueOf(this.horizontalAccuracy), Double.valueOf(this.verticalAccuracy));
    }

    public String toString() {
        return "MMUserLocationInfo(longitude=" + this.longitude + ", latitude=" + this.latitude + ", horizontalAccuracy=" + this.horizontalAccuracy + ", verticalAccuracy=" + this.verticalAccuracy + ')';
    }
}
