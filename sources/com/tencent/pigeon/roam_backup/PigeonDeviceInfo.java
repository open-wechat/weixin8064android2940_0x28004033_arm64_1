package com.tencent.pigeon.roam_backup;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 '2\u00020\u0001:\u0001'BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u000bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0012J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003Jb\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\"\u001a\u00020#H\u00d6\u0001J\u000e\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010%J\t\u0010&\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\rR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\r\u00a8\u0006("}, d2 = {"Lcom/tencent/pigeon/roam_backup/PigeonDeviceInfo;", "", "deviceId", "", "deviceType", "", "deviceNickname", "deviceRemark", "devicePath", "deviceUUID", "uriPath", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDeviceId", "()Ljava/lang/String;", "getDeviceNickname", "getDevicePath", "getDeviceRemark", "getDeviceType", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getDeviceUUID", "getUriPath", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/tencent/pigeon/roam_backup/PigeonDeviceInfo;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class PigeonDeviceInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String deviceId;
    private final String deviceNickname;
    private final String devicePath;
    private final String deviceRemark;
    private final Long deviceType;
    private final String deviceUUID;
    private final String uriPath;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/roam_backup/PigeonDeviceInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/roam_backup/PigeonDeviceInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final PigeonDeviceInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            String str = (String) list.get(0);
            Object obj = list.get(1);
            return new PigeonDeviceInfo(str, obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj, (String) list.get(2), (String) list.get(3), (String) list.get(4), (String) list.get(5), (String) list.get(6));
        }
    }

    public PigeonDeviceInfo() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ PigeonDeviceInfo copy$default(PigeonDeviceInfo pigeonDeviceInfo, String str, Long l16, String str2, String str3, String str4, String str5, String str6, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = pigeonDeviceInfo.deviceId;
        }
        if ((i16 & 2) != 0) {
            l16 = pigeonDeviceInfo.deviceType;
        }
        Long l17 = l16;
        if ((i16 & 4) != 0) {
            str2 = pigeonDeviceInfo.deviceNickname;
        }
        String str7 = str2;
        if ((i16 & 8) != 0) {
            str3 = pigeonDeviceInfo.deviceRemark;
        }
        String str8 = str3;
        if ((i16 & 16) != 0) {
            str4 = pigeonDeviceInfo.devicePath;
        }
        String str9 = str4;
        if ((i16 & 32) != 0) {
            str5 = pigeonDeviceInfo.deviceUUID;
        }
        String str10 = str5;
        if ((i16 & 64) != 0) {
            str6 = pigeonDeviceInfo.uriPath;
        }
        return pigeonDeviceInfo.copy(str, l17, str7, str8, str9, str10, str6);
    }

    /* renamed from: component1, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* renamed from: component2, reason: from getter */
    public final Long getDeviceType() {
        return this.deviceType;
    }

    /* renamed from: component3, reason: from getter */
    public final String getDeviceNickname() {
        return this.deviceNickname;
    }

    /* renamed from: component4, reason: from getter */
    public final String getDeviceRemark() {
        return this.deviceRemark;
    }

    /* renamed from: component5, reason: from getter */
    public final String getDevicePath() {
        return this.devicePath;
    }

    /* renamed from: component6, reason: from getter */
    public final String getDeviceUUID() {
        return this.deviceUUID;
    }

    /* renamed from: component7, reason: from getter */
    public final String getUriPath() {
        return this.uriPath;
    }

    public final PigeonDeviceInfo copy(String deviceId, Long deviceType, String deviceNickname, String deviceRemark, String devicePath, String deviceUUID, String uriPath) {
        return new PigeonDeviceInfo(deviceId, deviceType, deviceNickname, deviceRemark, devicePath, deviceUUID, uriPath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PigeonDeviceInfo)) {
            return false;
        }
        PigeonDeviceInfo pigeonDeviceInfo = (PigeonDeviceInfo) other;
        return o.b(this.deviceId, pigeonDeviceInfo.deviceId) && o.b(this.deviceType, pigeonDeviceInfo.deviceType) && o.b(this.deviceNickname, pigeonDeviceInfo.deviceNickname) && o.b(this.deviceRemark, pigeonDeviceInfo.deviceRemark) && o.b(this.devicePath, pigeonDeviceInfo.devicePath) && o.b(this.deviceUUID, pigeonDeviceInfo.deviceUUID) && o.b(this.uriPath, pigeonDeviceInfo.uriPath);
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getDeviceNickname() {
        return this.deviceNickname;
    }

    public final String getDevicePath() {
        return this.devicePath;
    }

    public final String getDeviceRemark() {
        return this.deviceRemark;
    }

    public final Long getDeviceType() {
        return this.deviceType;
    }

    public final String getDeviceUUID() {
        return this.deviceUUID;
    }

    public final String getUriPath() {
        return this.uriPath;
    }

    public int hashCode() {
        String str = this.deviceId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l16 = this.deviceType;
        int iHashCode2 = (iHashCode + (l16 == null ? 0 : l16.hashCode())) * 31;
        String str2 = this.deviceNickname;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deviceRemark;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.devicePath;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.deviceUUID;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.uriPath;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.deviceId, this.deviceType, this.deviceNickname, this.deviceRemark, this.devicePath, this.deviceUUID, this.uriPath);
    }

    public String toString() {
        return "PigeonDeviceInfo(deviceId=" + this.deviceId + ", deviceType=" + this.deviceType + ", deviceNickname=" + this.deviceNickname + ", deviceRemark=" + this.deviceRemark + ", devicePath=" + this.devicePath + ", deviceUUID=" + this.deviceUUID + ", uriPath=" + this.uriPath + ')';
    }

    public PigeonDeviceInfo(String str, Long l16, String str2, String str3, String str4, String str5, String str6) {
        this.deviceId = str;
        this.deviceType = l16;
        this.deviceNickname = str2;
        this.deviceRemark = str3;
        this.devicePath = str4;
        this.deviceUUID = str5;
        this.uriPath = str6;
    }

    public /* synthetic */ PigeonDeviceInfo(String str, Long l16, String str2, String str3, String str4, String str5, String str6, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : l16, (i16 & 4) != 0 ? null : str2, (i16 & 8) != 0 ? null : str3, (i16 & 16) != 0 ? null : str4, (i16 & 32) != 0 ? null : str5, (i16 & 64) != 0 ? null : str6);
    }
}
