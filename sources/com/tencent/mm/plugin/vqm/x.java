package com.tencent.mm.plugin.vqm;

/* loaded from: classes14.dex */
public enum x implements com.tencent.mm.protobuf.h {
    VQMProfileInfoNotificationSettingNull(0),
    VQMProfileInfoNotificationSettingNotSupport(10000),
    VQMProfileInfoNotificationSettingDisabled(10001),
    VQMProfileInfoNotificationSettingEnabled(10002);


    /* renamed from: d, reason: collision with root package name */
    public final int f167503d;

    x(int i16) {
        this.f167503d = i16;
    }

    public static x a(int i16) {
        if (i16 == 0) {
            return VQMProfileInfoNotificationSettingNull;
        }
        switch (i16) {
            case 10000:
                return VQMProfileInfoNotificationSettingNotSupport;
            case 10001:
                return VQMProfileInfoNotificationSettingDisabled;
            case 10002:
                return VQMProfileInfoNotificationSettingEnabled;
            default:
                return null;
        }
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f167503d;
    }
}
