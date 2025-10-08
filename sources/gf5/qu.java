package gf5;

/* loaded from: classes9.dex */
public enum qu implements com.tencent.mm.protobuf.h {
    HybridRouterBizTypeDefault(0),
    HybridRouterBizTypeTing(1),
    HybridRouterBizTypeTingMusicChat(2),
    HybridRouterBizTypeTingMusicChatroom(3),
    HybridRouterBizTypeTingQuickPlay(4);


    /* renamed from: d, reason: collision with root package name */
    public final int f243806d;

    qu(int i16) {
        this.f243806d = i16;
    }

    public static qu a(int i16) {
        if (i16 == 0) {
            return HybridRouterBizTypeDefault;
        }
        if (i16 == 1) {
            return HybridRouterBizTypeTing;
        }
        if (i16 == 2) {
            return HybridRouterBizTypeTingMusicChat;
        }
        if (i16 == 3) {
            return HybridRouterBizTypeTingMusicChatroom;
        }
        if (i16 != 4) {
            return null;
        }
        return HybridRouterBizTypeTingQuickPlay;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f243806d;
    }
}
