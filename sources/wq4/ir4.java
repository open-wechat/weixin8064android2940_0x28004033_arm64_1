package wq4;

/* loaded from: classes6.dex */
public enum ir4 implements com.tencent.mm.protobuf.h {
    OutputPicJoinIrregularity(3),
    OutputPicJoinVertical(2),
    OutputPicJoinHorizontal(1),
    OutputPicFull(0);


    /* renamed from: d, reason: collision with root package name */
    public final int f401826d;

    ir4(int i16) {
        this.f401826d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f401826d;
    }
}
