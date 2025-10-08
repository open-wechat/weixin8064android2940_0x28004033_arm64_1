package com.tencent.pigeon.ting;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\nJ>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\u000e\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001dJ\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0010\u0010\r\u00a8\u0006!"}, d2 = {"Lcom/tencent/pigeon/ting/TingPoiInfo;", "", "latitude", "", "longitude", "precision", "adCode", "", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Long;)V", "getAdCode", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitude", "getPrecision", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Long;)Lcom/tencent/pigeon/ting/TingPoiInfo;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final /* data */ class TingPoiInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Long adCode;
    private final Double latitude;
    private final Double longitude;
    private final Double precision;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/ting/TingPoiInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/ting/TingPoiInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final TingPoiInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            Double d16 = (Double) list.get(0);
            Double d17 = (Double) list.get(1);
            Double d18 = (Double) list.get(2);
            Object obj = list.get(3);
            return new TingPoiInfo(d16, d17, d18, obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj);
        }
    }

    public TingPoiInfo() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ TingPoiInfo copy$default(TingPoiInfo tingPoiInfo, Double d16, Double d17, Double d18, Long l16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            d16 = tingPoiInfo.latitude;
        }
        if ((i16 & 2) != 0) {
            d17 = tingPoiInfo.longitude;
        }
        if ((i16 & 4) != 0) {
            d18 = tingPoiInfo.precision;
        }
        if ((i16 & 8) != 0) {
            l16 = tingPoiInfo.adCode;
        }
        return tingPoiInfo.copy(d16, d17, d18, l16);
    }

    /* renamed from: component1, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    /* renamed from: component2, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    /* renamed from: component3, reason: from getter */
    public final Double getPrecision() {
        return this.precision;
    }

    /* renamed from: component4, reason: from getter */
    public final Long getAdCode() {
        return this.adCode;
    }

    public final TingPoiInfo copy(Double latitude, Double longitude, Double precision, Long adCode) {
        return new TingPoiInfo(latitude, longitude, precision, adCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TingPoiInfo)) {
            return false;
        }
        TingPoiInfo tingPoiInfo = (TingPoiInfo) other;
        return o.b(this.latitude, tingPoiInfo.latitude) && o.b(this.longitude, tingPoiInfo.longitude) && o.b(this.precision, tingPoiInfo.precision) && o.b(this.adCode, tingPoiInfo.adCode);
    }

    public final Long getAdCode() {
        return this.adCode;
    }

    public final Double getLatitude() {
        return this.latitude;
    }

    public final Double getLongitude() {
        return this.longitude;
    }

    public final Double getPrecision() {
        return this.precision;
    }

    public int hashCode() {
        Double d16 = this.latitude;
        int iHashCode = (d16 == null ? 0 : d16.hashCode()) * 31;
        Double d17 = this.longitude;
        int iHashCode2 = (iHashCode + (d17 == null ? 0 : d17.hashCode())) * 31;
        Double d18 = this.precision;
        int iHashCode3 = (iHashCode2 + (d18 == null ? 0 : d18.hashCode())) * 31;
        Long l16 = this.adCode;
        return iHashCode3 + (l16 != null ? l16.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.latitude, this.longitude, this.precision, this.adCode);
    }

    public String toString() {
        return "TingPoiInfo(latitude=" + this.latitude + ", longitude=" + this.longitude + ", precision=" + this.precision + ", adCode=" + this.adCode + ')';
    }

    public TingPoiInfo(Double d16, Double d17, Double d18, Long l16) {
        this.latitude = d16;
        this.longitude = d17;
        this.precision = d18;
        this.adCode = l16;
    }

    public /* synthetic */ TingPoiInfo(Double d16, Double d17, Double d18, Long l16, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : d16, (i16 & 2) != 0 ? null : d17, (i16 & 4) != 0 ? null : d18, (i16 & 8) != 0 ? null : l16);
    }
}
