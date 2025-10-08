package nj5;

/* loaded from: classes14.dex */
public enum n implements uj5.w {
    CLASS(0, 0),
    INTERFACE(1, 1),
    ENUM_CLASS(2, 2),
    /* JADX INFO: Fake field, exist only in values array */
    ENUM_ENTRY(3, 3),
    ANNOTATION_CLASS(4, 4),
    /* JADX INFO: Fake field, exist only in values array */
    OBJECT(5, 5),
    COMPANION_OBJECT(6, 6);


    /* renamed from: d, reason: collision with root package name */
    public final int f312196d;

    n(int i16, int i17) {
        this.f312196d = i17;
    }

    @Override // uj5.w
    public final int getNumber() {
        return this.f312196d;
    }
}
