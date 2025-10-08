package nj5;

/* loaded from: classes14.dex */
public enum h2 implements uj5.w {
    /* JADX INFO: Fake field, exist only in values array */
    INTERNAL(0, 0),
    /* JADX INFO: Fake field, exist only in values array */
    PRIVATE(1, 1),
    /* JADX INFO: Fake field, exist only in values array */
    PROTECTED(2, 2),
    /* JADX INFO: Fake field, exist only in values array */
    PUBLIC(3, 3),
    /* JADX INFO: Fake field, exist only in values array */
    PRIVATE_TO_THIS(4, 4),
    /* JADX INFO: Fake field, exist only in values array */
    LOCAL(5, 5);


    /* renamed from: d, reason: collision with root package name */
    public final int f312066d;

    h2(int i16, int i17) {
        this.f312066d = i17;
    }

    @Override // uj5.w
    public final int getNumber() {
        return this.f312066d;
    }
}
