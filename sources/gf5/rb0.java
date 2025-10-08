package gf5;

/* loaded from: classes9.dex */
public enum rb0 implements com.tencent.mm.protobuf.h {
    TingMusicChatBizEventUnknown(0),
    TingMusicChatBizEventFirstSpeaking(1),
    TingMusicChatBizEventListeningStatusChanged(2),
    TingMusicChatBizEventIsSpeakingChanged(3),
    TingMusicChatBizEventDidStartRecordingChanged(4),
    TingMusicChatBizEventRecordTimeTooShort(5),
    TingMusicChatBizEventRecordingNotStarted(6),
    TingMusicChatBizEventDisplayTextUpdated(7);


    /* renamed from: d, reason: collision with root package name */
    public final int f243985d;

    rb0(int i16) {
        this.f243985d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f243985d;
    }
}
