package gf5;

/* loaded from: classes7.dex */
public enum f6 implements com.tencent.mm.protobuf.h {
    EcsOpenPlatform_Unknown(0),
    EcsOpenPlatform_Cpp(1),
    EcsOpenPlatform_Native(2),
    EcsOpenPlatform_Flutter(3);


    /* renamed from: d, reason: collision with root package name */
    public final int f239844d;

    f6(int i16) {
        this.f239844d = i16;
    }

    public static f6 a(int i16) {
        if (i16 == 0) {
            return EcsOpenPlatform_Unknown;
        }
        if (i16 == 1) {
            return EcsOpenPlatform_Cpp;
        }
        if (i16 == 2) {
            return EcsOpenPlatform_Native;
        }
        if (i16 != 3) {
            return null;
        }
        return EcsOpenPlatform_Flutter;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f239844d;
    }
}
