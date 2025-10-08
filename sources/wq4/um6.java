package wq4;

/* loaded from: classes.dex */
public enum um6 implements com.tencent.mm.protobuf.h {
    VisibilityModeOptionStatus_Enable(1),
    VisibilityModeOptionStatus_Disable(2),
    VisibilityModeOptionStatus_Hide(0);


    /* renamed from: d, reason: collision with root package name */
    public final int f411784d;

    um6(int i16) {
        this.f411784d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f411784d;
    }
}
