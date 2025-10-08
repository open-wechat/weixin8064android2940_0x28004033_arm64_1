package androidx.camera.core.impl;

/* loaded from: classes14.dex */
public class MutableStateObservable<T> extends StateObservable<T> {
    private MutableStateObservable(Object obj, boolean z16) {
        super(obj, z16);
    }

    public static <T> MutableStateObservable<T> withInitialError(Throwable th6) {
        return new MutableStateObservable<>(th6, true);
    }

    public static <T> MutableStateObservable<T> withInitialState(T t16) {
        return new MutableStateObservable<>(t16, false);
    }

    public void setError(Throwable th6) {
        updateStateAsError(th6);
    }

    public void setState(T t16) {
        updateState(t16);
    }
}
