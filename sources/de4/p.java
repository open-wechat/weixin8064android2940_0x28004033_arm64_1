package de4;

/* loaded from: classes13.dex */
public enum p implements com.tencent.mm.protobuf.h {
    VoIPMP_MEMBER_SCREEN_STATUS_NONE(0),
    VoIPMP_MEMBER_SCREEN_STATUS_START(1),
    VoIPMP_MEMBER_SCREEN_STATUS_PAUSE(2),
    VoIPMP_MEMBER_SCREEN_STATUS_UNKOWN(3);


    /* renamed from: d, reason: collision with root package name */
    public final int f210735d;

    p(int i16) {
        this.f210735d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f210735d;
    }
}
