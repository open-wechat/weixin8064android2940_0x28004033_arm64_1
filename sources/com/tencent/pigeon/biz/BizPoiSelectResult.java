package com.tencent.pigeon.biz;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 12\u00020\u0001:\u00011Bq\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0002\u0010\u000fJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0015J\u0010\u0010!\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0018J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0018J\u000b\u0010#\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\nH\u00c6\u0003Jz\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\nH\u00c6\u0001\u00a2\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020\u00052\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010,\u001a\u00020-H\u00d6\u0001J\u000e\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010/J\t\u00100\u001a\u00020\nH\u00d6\u0001R\u0013\u0010\f\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001a\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e\u00a8\u00062"}, d2 = {"Lcom/tencent/pigeon/biz/BizPoiSelectResult;", "", "type", "Lcom/tencent/pigeon/biz/BizPoiSelectCallbackType;", "ignorePoi", "", "longitude", "", "latitude", "poiId", "", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "address", "districtId", "content", "(Lcom/tencent/pigeon/biz/BizPoiSelectCallbackType;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAddress", "()Ljava/lang/String;", "getContent", "getDistrictId", "getIgnorePoi", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitude", "getName", "getPoiId", "getType", "()Lcom/tencent/pigeon/biz/BizPoiSelectCallbackType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lcom/tencent/pigeon/biz/BizPoiSelectCallbackType;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/tencent/pigeon/biz/BizPoiSelectResult;", "equals", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class BizPoiSelectResult {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String address;
    private final String content;
    private final String districtId;
    private final Boolean ignorePoi;
    private final Double latitude;
    private final Double longitude;
    private final String name;
    private final String poiId;
    private final BizPoiSelectCallbackType type;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz/BizPoiSelectResult$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz/BizPoiSelectResult;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BizPoiSelectResult fromList(List<? extends Object> list) {
            BizPoiSelectCallbackType bizPoiSelectCallbackTypeOfRaw;
            o.g(list, "list");
            Integer num = (Integer) list.get(0);
            if (num != null) {
                bizPoiSelectCallbackTypeOfRaw = BizPoiSelectCallbackType.INSTANCE.ofRaw(num.intValue());
            } else {
                bizPoiSelectCallbackTypeOfRaw = null;
            }
            return new BizPoiSelectResult(bizPoiSelectCallbackTypeOfRaw, (Boolean) list.get(1), (Double) list.get(2), (Double) list.get(3), (String) list.get(4), (String) list.get(5), (String) list.get(6), (String) list.get(7), (String) list.get(8));
        }
    }

    public BizPoiSelectResult() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    /* renamed from: component1, reason: from getter */
    public final BizPoiSelectCallbackType getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final Boolean getIgnorePoi() {
        return this.ignorePoi;
    }

    /* renamed from: component3, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    /* renamed from: component4, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    /* renamed from: component5, reason: from getter */
    public final String getPoiId() {
        return this.poiId;
    }

    /* renamed from: component6, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component7, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* renamed from: component8, reason: from getter */
    public final String getDistrictId() {
        return this.districtId;
    }

    /* renamed from: component9, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    public final BizPoiSelectResult copy(BizPoiSelectCallbackType type, Boolean ignorePoi, Double longitude, Double latitude, String poiId, String name, String address, String districtId, String content) {
        return new BizPoiSelectResult(type, ignorePoi, longitude, latitude, poiId, name, address, districtId, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BizPoiSelectResult)) {
            return false;
        }
        BizPoiSelectResult bizPoiSelectResult = (BizPoiSelectResult) other;
        return this.type == bizPoiSelectResult.type && o.b(this.ignorePoi, bizPoiSelectResult.ignorePoi) && o.b(this.longitude, bizPoiSelectResult.longitude) && o.b(this.latitude, bizPoiSelectResult.latitude) && o.b(this.poiId, bizPoiSelectResult.poiId) && o.b(this.name, bizPoiSelectResult.name) && o.b(this.address, bizPoiSelectResult.address) && o.b(this.districtId, bizPoiSelectResult.districtId) && o.b(this.content, bizPoiSelectResult.content);
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getDistrictId() {
        return this.districtId;
    }

    public final Boolean getIgnorePoi() {
        return this.ignorePoi;
    }

    public final Double getLatitude() {
        return this.latitude;
    }

    public final Double getLongitude() {
        return this.longitude;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final BizPoiSelectCallbackType getType() {
        return this.type;
    }

    public int hashCode() {
        BizPoiSelectCallbackType bizPoiSelectCallbackType = this.type;
        int iHashCode = (bizPoiSelectCallbackType == null ? 0 : bizPoiSelectCallbackType.hashCode()) * 31;
        Boolean bool = this.ignorePoi;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Double d16 = this.longitude;
        int iHashCode3 = (iHashCode2 + (d16 == null ? 0 : d16.hashCode())) * 31;
        Double d17 = this.latitude;
        int iHashCode4 = (iHashCode3 + (d17 == null ? 0 : d17.hashCode())) * 31;
        String str = this.poiId;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.address;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.districtId;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.content;
        return iHashCode8 + (str5 != null ? str5.hashCode() : 0);
    }

    public final List<Object> toList() {
        Object[] objArr = new Object[9];
        BizPoiSelectCallbackType bizPoiSelectCallbackType = this.type;
        objArr[0] = bizPoiSelectCallbackType != null ? Integer.valueOf(bizPoiSelectCallbackType.getRaw()) : null;
        objArr[1] = this.ignorePoi;
        objArr[2] = this.longitude;
        objArr[3] = this.latitude;
        objArr[4] = this.poiId;
        objArr[5] = this.name;
        objArr[6] = this.address;
        objArr[7] = this.districtId;
        objArr[8] = this.content;
        return c0.i(objArr);
    }

    public String toString() {
        return "BizPoiSelectResult(type=" + this.type + ", ignorePoi=" + this.ignorePoi + ", longitude=" + this.longitude + ", latitude=" + this.latitude + ", poiId=" + this.poiId + ", name=" + this.name + ", address=" + this.address + ", districtId=" + this.districtId + ", content=" + this.content + ')';
    }

    public BizPoiSelectResult(BizPoiSelectCallbackType bizPoiSelectCallbackType, Boolean bool, Double d16, Double d17, String str, String str2, String str3, String str4, String str5) {
        this.type = bizPoiSelectCallbackType;
        this.ignorePoi = bool;
        this.longitude = d16;
        this.latitude = d17;
        this.poiId = str;
        this.name = str2;
        this.address = str3;
        this.districtId = str4;
        this.content = str5;
    }

    public /* synthetic */ BizPoiSelectResult(BizPoiSelectCallbackType bizPoiSelectCallbackType, Boolean bool, Double d16, Double d17, String str, String str2, String str3, String str4, String str5, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : bizPoiSelectCallbackType, (i16 & 2) != 0 ? null : bool, (i16 & 4) != 0 ? null : d16, (i16 & 8) != 0 ? null : d17, (i16 & 16) != 0 ? null : str, (i16 & 32) != 0 ? null : str2, (i16 & 64) != 0 ? null : str3, (i16 & 128) != 0 ? null : str4, (i16 & 256) == 0 ? str5 : null);
    }
}
