package gf5;

/* loaded from: classes9.dex */
public enum sb0 implements com.tencent.mm.protobuf.h {
    TingMusicChatStatusIdle(0),
    TingMusicChatStatusVoiceTranslating(1),
    TingMusicChatStatusPolling(2),
    TingMusicChatStatusSpeaking(3),
    TingMusicChatStatusWaiting(4);


    /* renamed from: d, reason: collision with root package name */
    public final int f244235d;

    sb0(int i16) {
        this.f244235d = i16;
    }

    public static sb0 a(int i16) {
        if (i16 == 0) {
            return TingMusicChatStatusIdle;
        }
        if (i16 == 1) {
            return TingMusicChatStatusVoiceTranslating;
        }
        if (i16 == 2) {
            return TingMusicChatStatusPolling;
        }
        if (i16 == 3) {
            return TingMusicChatStatusSpeaking;
        }
        if (i16 != 4) {
            return null;
        }
        return TingMusicChatStatusWaiting;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f244235d;
    }
}
