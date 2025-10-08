package gf5;

/* loaded from: classes14.dex */
public enum yu implements com.tencent.mm.protobuf.h {
    DEFAULT(0),
    WHITE(1),
    ORANGE(2),
    GREEN(3),
    LINK(4),
    GREY(5),
    FG_1(6),
    FG_0(7),
    FG_2(8),
    FG_3(9),
    NORMAL_TXT_COLOR(10);


    /* renamed from: d, reason: collision with root package name */
    public final int f246470d;

    yu(int i16) {
        this.f246470d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f246470d;
    }
}
