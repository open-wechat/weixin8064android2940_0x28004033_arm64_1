package gf5;

/* loaded from: classes9.dex */
public enum xu implements com.tencent.mm.protobuf.h {
    HybridRouterPageStateDefault(0),
    HybridRouterPageStatePageEnter(1),
    HybridRouterPageStatePageExit(2),
    HybridRouterPageStatePageAppear(3),
    HybridRouterPageStatePageDisappear(4);


    /* renamed from: d, reason: collision with root package name */
    public final int f246216d;

    xu(int i16) {
        this.f246216d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f246216d;
    }
}
