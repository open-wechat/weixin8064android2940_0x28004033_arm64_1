package ji1;

/* loaded from: classes8.dex */
public enum j0 {
    Already_Has,
    Allow,
    Refuse,
    Cancel,
    OverLimit;

    public boolean h() {
        return this == Allow || this == Already_Has;
    }
}
