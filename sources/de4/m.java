package de4;

/* loaded from: classes8.dex */
public enum m implements com.tencent.mm.protobuf.h {
    VoIPMPIlinkSDKStatTypeNotifyAction(0),
    /* JADX INFO: Fake field, exist only in values array */
    VoIPMPIlinkSDKStatTypeOnTemperatureChange(1),
    /* JADX INFO: Fake field, exist only in values array */
    VoIPMPIlinkSDKStatTypeOnBatteryChange(2),
    /* JADX INFO: Fake field, exist only in values array */
    VoIPMPIlinkSDKStatTypeOnCpuUsageChange(3);


    /* renamed from: d, reason: collision with root package name */
    public final int f210713d;

    m(int i16) {
        this.f210713d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f210713d;
    }
}
