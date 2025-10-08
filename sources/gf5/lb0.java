package gf5;

/* loaded from: classes9.dex */
public enum lb0 implements com.tencent.mm.protobuf.h {
    TingListFetchDirectionDown(0),
    TingListFetchDirectionUp(1);


    /* renamed from: d, reason: collision with root package name */
    public final int f241956d;

    lb0(int i16) {
        this.f241956d = i16;
    }

    public static lb0 a(int i16) {
        if (i16 == 0) {
            return TingListFetchDirectionDown;
        }
        if (i16 != 1) {
            return null;
        }
        return TingListFetchDirectionUp;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f241956d;
    }
}
