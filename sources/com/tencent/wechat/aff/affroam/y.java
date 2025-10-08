package com.tencent.wechat.aff.affroam;

/* loaded from: classes11.dex */
public enum y implements com.tencent.mm.protobuf.h {
    kAffRoamDiskTypeUnknown(0),
    kAffRoamDiskTypeNas(1),
    kAffRoamDiskTypeICloud(2),
    kAffRoamDiskTypeWindows(3),
    kAffRoamDiskTypeMacOS(4),
    kAffRoamDiskTypePortableDisk(5);


    /* renamed from: d, reason: collision with root package name */
    public final int f202641d;

    y(int i16) {
        this.f202641d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f202641d;
    }
}
