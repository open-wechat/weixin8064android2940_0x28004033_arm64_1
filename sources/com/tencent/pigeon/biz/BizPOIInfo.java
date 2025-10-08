package com.tencent.pigeon.biz;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J2\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0019J\t\u0010\u001a\u001a\u00020\u0006H\u00d6\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000b\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/pigeon/biz/BizPOIInfo;", "", "latitude", "", "longitude", "cityCode", "", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)V", "getCityCode", "()Ljava/lang/String;", "getLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitude", "component1", "component2", "component3", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)Lcom/tencent/pigeon/biz/BizPOIInfo;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.dex */
public final /* data */ class BizPOIInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String cityCode;
    private final Double latitude;
    private final Double longitude;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz/BizPOIInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz/BizPOIInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BizPOIInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            return new BizPOIInfo((Double) list.get(0), (Double) list.get(1), (String) list.get(2));
        }
    }

    public BizPOIInfo() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ BizPOIInfo copy$default(BizPOIInfo bizPOIInfo, Double d16, Double d17, String str, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            d16 = bizPOIInfo.latitude;
        }
        if ((i16 & 2) != 0) {
            d17 = bizPOIInfo.longitude;
        }
        if ((i16 & 4) != 0) {
            str = bizPOIInfo.cityCode;
        }
        return bizPOIInfo.copy(d16, d17, str);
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
    public final String getCityCode() {
        return this.cityCode;
    }

    public final BizPOIInfo copy(Double latitude, Double longitude, String cityCode) {
        return new BizPOIInfo(latitude, longitude, cityCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BizPOIInfo)) {
            return false;
        }
        BizPOIInfo bizPOIInfo = (BizPOIInfo) other;
        return o.b(this.latitude, bizPOIInfo.latitude) && o.b(this.longitude, bizPOIInfo.longitude) && o.b(this.cityCode, bizPOIInfo.cityCode);
    }

    public final String getCityCode() {
        return this.cityCode;
    }

    public final Double getLatitude() {
        return this.latitude;
    }

    public final Double getLongitude() {
        return this.longitude;
    }

    public int hashCode() {
        Double d16 = this.latitude;
        int iHashCode = (d16 == null ? 0 : d16.hashCode()) * 31;
        Double d17 = this.longitude;
        int iHashCode2 = (iHashCode + (d17 == null ? 0 : d17.hashCode())) * 31;
        String str = this.cityCode;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.latitude, this.longitude, this.cityCode);
    }

    public String toString() {
        return "BizPOIInfo(latitude=" + this.latitude + ", longitude=" + this.longitude + ", cityCode=" + this.cityCode + ')';
    }

    public BizPOIInfo(Double d16, Double d17, String str) {
        this.latitude = d16;
        this.longitude = d17;
        this.cityCode = str;
    }

    public /* synthetic */ BizPOIInfo(Double d16, Double d17, String str, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : d16, (i16 & 2) != 0 ? null : d17, (i16 & 4) != 0 ? null : str);
    }
}
