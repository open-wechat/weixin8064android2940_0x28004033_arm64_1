package gf5;

/* loaded from: classes7.dex */
public enum e6 implements com.tencent.mm.protobuf.h {
    EcsOpenEventType_wxaExit(1),
    EcsOpenEventType_exitWithResult(2),
    EcsOpenEventType_receiveGiftPageExit(3),
    EcsOpenEventType_mpActivityPageExit(4),
    EcsOpenEventType_previewGiftCoverPageExit(5);


    /* renamed from: d, reason: collision with root package name */
    public final int f239537d;

    e6(int i16) {
        this.f239537d = i16;
    }

    public static e6 a(int i16) {
        if (i16 == 1) {
            return EcsOpenEventType_wxaExit;
        }
        if (i16 == 2) {
            return EcsOpenEventType_exitWithResult;
        }
        if (i16 == 3) {
            return EcsOpenEventType_receiveGiftPageExit;
        }
        if (i16 == 4) {
            return EcsOpenEventType_mpActivityPageExit;
        }
        if (i16 != 5) {
            return null;
        }
        return EcsOpenEventType_previewGiftCoverPageExit;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f239537d;
    }
}
