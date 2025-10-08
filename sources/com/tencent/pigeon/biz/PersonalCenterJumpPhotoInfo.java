package com.tencent.pigeon.biz;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u001d\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 .2\u00020\u0001:\u0001.Be\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0002\u0010\u000eJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J\u0010\u0010 \u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J\u0010\u0010!\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0012J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\fH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0015J\u0010\u0010$\u001a\u0004\u0018\u00010\fH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0015Jn\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u00c6\u0001\u00a2\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010)\u001a\u00020*H\u00d6\u0001J\u000e\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010,J\t\u0010-\u001a\u00020\u0003H\u00d6\u0001R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\b\u0010\u0012R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\r\u001a\u0004\u0018\u00010\f\u00a2\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u001c\u0010\u0010\u00a8\u0006/"}, d2 = {"Lcom/tencent/pigeon/biz/PersonalCenterJumpPhotoInfo;", "", ConstantsKinda.INTENT_LITEAPP_PATH, "", "mimeType", "width", "", "height", "isLivePhoto", "", "livePhotoVideoPath", "latitude", "", "longitude", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)V", "getHeight", "()Ljava/lang/Long;", "Ljava/lang/Long;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLivePhotoVideoPath", "()Ljava/lang/String;", "getLongitude", "getMimeType", "getPath", "getWidth", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)Lcom/tencent/pigeon/biz/PersonalCenterJumpPhotoInfo;", "equals", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class PersonalCenterJumpPhotoInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Long height;
    private final Boolean isLivePhoto;
    private final Double latitude;
    private final String livePhotoVideoPath;
    private final Double longitude;
    private final String mimeType;
    private final String path;
    private final Long width;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz/PersonalCenterJumpPhotoInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz/PersonalCenterJumpPhotoInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final PersonalCenterJumpPhotoInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            String str = (String) list.get(0);
            String str2 = (String) list.get(1);
            Object obj = list.get(2);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            Object obj2 = list.get(3);
            return new PersonalCenterJumpPhotoInfo(str, str2, lValueOf, obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2, (Boolean) list.get(4), (String) list.get(5), (Double) list.get(6), (Double) list.get(7));
        }
    }

    public PersonalCenterJumpPhotoInfo() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* renamed from: component2, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getWidth() {
        return this.width;
    }

    /* renamed from: component4, reason: from getter */
    public final Long getHeight() {
        return this.height;
    }

    /* renamed from: component5, reason: from getter */
    public final Boolean getIsLivePhoto() {
        return this.isLivePhoto;
    }

    /* renamed from: component6, reason: from getter */
    public final String getLivePhotoVideoPath() {
        return this.livePhotoVideoPath;
    }

    /* renamed from: component7, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    /* renamed from: component8, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    public final PersonalCenterJumpPhotoInfo copy(String path, String mimeType, Long width, Long height, Boolean isLivePhoto, String livePhotoVideoPath, Double latitude, Double longitude) {
        return new PersonalCenterJumpPhotoInfo(path, mimeType, width, height, isLivePhoto, livePhotoVideoPath, latitude, longitude);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonalCenterJumpPhotoInfo)) {
            return false;
        }
        PersonalCenterJumpPhotoInfo personalCenterJumpPhotoInfo = (PersonalCenterJumpPhotoInfo) other;
        return o.b(this.path, personalCenterJumpPhotoInfo.path) && o.b(this.mimeType, personalCenterJumpPhotoInfo.mimeType) && o.b(this.width, personalCenterJumpPhotoInfo.width) && o.b(this.height, personalCenterJumpPhotoInfo.height) && o.b(this.isLivePhoto, personalCenterJumpPhotoInfo.isLivePhoto) && o.b(this.livePhotoVideoPath, personalCenterJumpPhotoInfo.livePhotoVideoPath) && o.b(this.latitude, personalCenterJumpPhotoInfo.latitude) && o.b(this.longitude, personalCenterJumpPhotoInfo.longitude);
    }

    public final Long getHeight() {
        return this.height;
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

    public final String getMimeType() {
        return this.mimeType;
    }

    public final String getPath() {
        return this.path;
    }

    public final Long getWidth() {
        return this.width;
    }

    public int hashCode() {
        String str = this.path;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mimeType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l16 = this.width;
        int iHashCode3 = (iHashCode2 + (l16 == null ? 0 : l16.hashCode())) * 31;
        Long l17 = this.height;
        int iHashCode4 = (iHashCode3 + (l17 == null ? 0 : l17.hashCode())) * 31;
        Boolean bool = this.isLivePhoto;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.livePhotoVideoPath;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Double d16 = this.latitude;
        int iHashCode7 = (iHashCode6 + (d16 == null ? 0 : d16.hashCode())) * 31;
        Double d17 = this.longitude;
        return iHashCode7 + (d17 != null ? d17.hashCode() : 0);
    }

    public final Boolean isLivePhoto() {
        return this.isLivePhoto;
    }

    public final List<Object> toList() {
        return c0.i(this.path, this.mimeType, this.width, this.height, this.isLivePhoto, this.livePhotoVideoPath, this.latitude, this.longitude);
    }

    public String toString() {
        return "PersonalCenterJumpPhotoInfo(path=" + this.path + ", mimeType=" + this.mimeType + ", width=" + this.width + ", height=" + this.height + ", isLivePhoto=" + this.isLivePhoto + ", livePhotoVideoPath=" + this.livePhotoVideoPath + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ')';
    }

    public PersonalCenterJumpPhotoInfo(String str, String str2, Long l16, Long l17, Boolean bool, String str3, Double d16, Double d17) {
        this.path = str;
        this.mimeType = str2;
        this.width = l16;
        this.height = l17;
        this.isLivePhoto = bool;
        this.livePhotoVideoPath = str3;
        this.latitude = d16;
        this.longitude = d17;
    }

    public /* synthetic */ PersonalCenterJumpPhotoInfo(String str, String str2, Long l16, Long l17, Boolean bool, String str3, Double d16, Double d17, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : str2, (i16 & 4) != 0 ? null : l16, (i16 & 8) != 0 ? null : l17, (i16 & 16) != 0 ? null : bool, (i16 & 32) != 0 ? null : str3, (i16 & 64) != 0 ? null : d16, (i16 & 128) == 0 ? d17 : null);
    }
}
