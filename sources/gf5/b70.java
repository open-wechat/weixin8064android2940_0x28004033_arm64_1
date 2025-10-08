package gf5;

/* loaded from: classes2.dex */
public enum b70 implements com.tencent.mm.protobuf.h {
    PROMOTING_BUSINESS_TYPE_DEFAULT_BUY(0),
    PROMOTING_BUSINESS_TYPE_GIVE_PRESENT(1);


    /* renamed from: d, reason: collision with root package name */
    public final int f238510d;

    b70(int i16) {
        this.f238510d = i16;
    }

    public static b70 a(int i16) {
        if (i16 == 0) {
            return PROMOTING_BUSINESS_TYPE_DEFAULT_BUY;
        }
        if (i16 != 1) {
            return null;
        }
        return PROMOTING_BUSINESS_TYPE_GIVE_PRESENT;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f238510d;
    }
}
