package wq4;

/* loaded from: classes2.dex */
public enum h47 implements com.tencent.mm.protobuf.h {
    emFinderGetCommentListSortType_Latest(1),
    emFinderGetCommentListSortType_Default(0),
    emFinderGetCommentListSortType_TopLike(2),
    emFinderGetCommentListSortType_MostInteractions(3);


    /* renamed from: d, reason: collision with root package name */
    public final int f400528d;

    h47(int i16) {
        this.f400528d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f400528d;
    }
}
