package com.tencent.pigeon.biz;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0002\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\nJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bH\u00c6\u0003J>\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH\u00c6\u0001\u00a2\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\u000e\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001dJ\t\u0010\u001e\u001a\u00020\bH\u00d6\u0001R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u0005\u0010\nR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0011\u0010\r\u00a8\u0006 "}, d2 = {"Lcom/tencent/pigeon/biz/BizPhotoExtInfo;", "", "latitude", "", "longitude", "isLivePhoto", "", "livePhotoVideoPath", "", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/String;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLivePhotoVideoPath", "()Ljava/lang/String;", "getLongitude", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/tencent/pigeon/biz/BizPhotoExtInfo;", "equals", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class BizPhotoExtInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Boolean isLivePhoto;
    private final Double latitude;
    private final String livePhotoVideoPath;
    private final Double longitude;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz/BizPhotoExtInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz/BizPhotoExtInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BizPhotoExtInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            return new BizPhotoExtInfo((Double) list.get(0), (Double) list.get(1), (Boolean) list.get(2), (String) list.get(3));
        }
    }

    public BizPhotoExtInfo() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ BizPhotoExtInfo copy$default(BizPhotoExtInfo bizPhotoExtInfo, Double d16, Double d17, Boolean bool, String str, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            d16 = bizPhotoExtInfo.latitude;
        }
        if ((i16 & 2) != 0) {
            d17 = bizPhotoExtInfo.longitude;
        }
        if ((i16 & 4) != 0) {
            bool = bizPhotoExtInfo.isLivePhoto;
        }
        if ((i16 & 8) != 0) {
            str = bizPhotoExtInfo.livePhotoVideoPath;
        }
        return bizPhotoExtInfo.copy(d16, d17, bool, str);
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
    public final Boolean getIsLivePhoto() {
        return this.isLivePhoto;
    }

    /* renamed from: component4, reason: from getter */
    public final String getLivePhotoVideoPath() {
        return this.livePhotoVideoPath;
    }

    public final BizPhotoExtInfo copy(Double latitude, Double longitude, Boolean isLivePhoto, String livePhotoVideoPath) {
        return new BizPhotoExtInfo(latitude, longitude, isLivePhoto, livePhotoVideoPath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BizPhotoExtInfo)) {
            return false;
        }
        BizPhotoExtInfo bizPhotoExtInfo = (BizPhotoExtInfo) other;
        return o.b(this.latitude, bizPhotoExtInfo.latitude) && o.b(this.longitude, bizPhotoExtInfo.longitude) && o.b(this.isLivePhoto, bizPhotoExtInfo.isLivePhoto) && o.b(this.livePhotoVideoPath, bizPhotoExtInfo.livePhotoVideoPath);
    }

    public final Double getLatitude() {
        return this.latitude;
    }

    public final String getLivePhotoVideoPath() {
        return this.livePhotoVideoPath;
    }

    public final Double getLongitude() {
        return this.longitude;
    }

    public int hashCode() {
        Double d16 = this.latitude;
        int iHashCode = (d16 == null ? 0 : d16.hashCode()) * 31;
        Double d17 = this.longitude;
        int iHashCode2 = (iHashCode + (d17 == null ? 0 : d17.hashCode())) * 31;
        Boolean bool = this.isLivePhoto;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.livePhotoVideoPath;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final Boolean isLivePhoto() {
        return this.isLivePhoto;
    }

    public final List<Object> toList() {
        return c0.i(this.latitude, this.longitude, this.isLivePhoto, this.livePhotoVideoPath);
    }

    public String toString() {
        return "BizPhotoExtInfo(latitude=" + this.latitude + ", longitude=" + this.longitude + ", isLivePhoto=" + this.isLivePhoto + ", livePhotoVideoPath=" + this.livePhotoVideoPath + ')';
    }

    public BizPhotoExtInfo(Double d16, Double d17, Boolean bool, String str) {
        this.latitude = d16;
        this.longitude = d17;
        this.isLivePhoto = bool;
        this.livePhotoVideoPath = str;
    }

    public /* synthetic */ BizPhotoExtInfo(Double d16, Double d17, Boolean bool, String str, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : d16, (i16 & 2) != 0 ? null : d17, (i16 & 4) != 0 ? null : bool, (i16 & 8) != 0 ? null : str);
    }
}
