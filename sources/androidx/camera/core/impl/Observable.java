package androidx.camera.core.impl;

import java.util.concurrent.Executor;
import ma.a;

/* loaded from: classes14.dex */
public interface Observable<T> {

    public interface Observer<T> {
        void onError(Throwable th6);

        void onNewData(T t16);
    }

    void addObserver(Executor executor, Observer<? super T> observer);

    a fetchData();

    void removeObserver(Observer<? super T> observer);
}
