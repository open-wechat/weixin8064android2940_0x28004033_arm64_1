package androidx.lifecycle;

/* loaded from: classes8.dex */
public enum n {
    DESTROYED,
    INITIALIZED,
    CREATED,
    STARTED,
    RESUMED;

    public boolean a(n nVar) {
        return compareTo(nVar) >= 0;
    }
}
