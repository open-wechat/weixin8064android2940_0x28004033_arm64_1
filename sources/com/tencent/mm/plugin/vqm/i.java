package com.tencent.mm.plugin.vqm;

/* loaded from: classes11.dex */
public enum i implements com.tencent.mm.protobuf.h {
    VQMProfileInfoAppStateNull(0),
    VQMProfileInfoAppStateActive(10000),
    VQMProfileInfoAppStateInactive(10001),
    VQMProfileInfoAppStateBackground(10002);


    /* renamed from: d, reason: collision with root package name */
    public final int f167335d;

    i(int i16) {
        this.f167335d = i16;
    }

    public static i a(int i16) {
        if (i16 == 0) {
            return VQMProfileInfoAppStateNull;
        }
        switch (i16) {
            case 10000:
                return VQMProfileInfoAppStateActive;
            case 10001:
                return VQMProfileInfoAppStateInactive;
            case 10002:
                return VQMProfileInfoAppStateBackground;
            default:
                return null;
        }
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f167335d;
    }
}
