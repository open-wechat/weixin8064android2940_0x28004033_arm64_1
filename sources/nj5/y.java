package nj5;

/* loaded from: classes14.dex */
public enum y implements uj5.w {
    AT_MOST_ONCE(0, 0),
    EXACTLY_ONCE(1, 1),
    AT_LEAST_ONCE(2, 2);


    /* renamed from: d, reason: collision with root package name */
    public final int f312388d;

    y(int i16, int i17) {
        this.f312388d = i17;
    }

    @Override // uj5.w
    public final int getNumber() {
        return this.f312388d;
    }
}
