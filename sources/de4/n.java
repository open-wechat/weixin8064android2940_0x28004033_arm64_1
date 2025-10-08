package de4;

/* loaded from: classes13.dex */
public enum n implements com.tencent.mm.protobuf.h {
    MAIN_UI_INVITING(1),
    MAIN_UI_TALKING(2),
    MAIN_UI_CALL_END(3),
    MAIN_UI_INVITED(4),
    MAIN_UI_CONNECTING(5);


    /* renamed from: d, reason: collision with root package name */
    public final int f210720d;

    n(int i16) {
        this.f210720d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f210720d;
    }
}
