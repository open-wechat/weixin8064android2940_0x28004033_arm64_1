package gf5;

/* loaded from: classes9.dex */
public enum b7 implements com.tencent.mm.protobuf.h {
    EmoticonDesignerListDataType_StorePack(1),
    EmoticonDesignerListDataType_SingleEmoji(2),
    EmoticonDesignerListDataType_IPSet(3);


    /* renamed from: d, reason: collision with root package name */
    public final int f238506d;

    b7(int i16) {
        this.f238506d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f238506d;
    }
}
