package de4;

/* loaded from: classes10.dex */
public enum x implements com.tencent.mm.protobuf.h {
    VoIPMPSystemAuthRequestTypeUnknown(0),
    VoIPMPSystemAuthRequestTypeMicrophone(1),
    VoIPMPSystemAuthRequestTypeCamera(2);


    /* renamed from: d, reason: collision with root package name */
    public final int f210785d;

    x(int i16) {
        this.f210785d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f210785d;
    }
}
