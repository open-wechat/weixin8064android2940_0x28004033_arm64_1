package com.tencent.wcdb;

import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class Observable<T> {
    protected final ArrayList<T> mObservers = new ArrayList<>();

    public void registerObserver(T t16) {
        if (t16 == null) {
            throw new IllegalArgumentException("The observer is null.");
        }
        synchronized (this.mObservers) {
            if (this.mObservers.contains(t16)) {
                throw new IllegalStateException("Observer " + t16 + " is already registered.");
            }
            this.mObservers.add(t16);
        }
    }

    public void unregisterAll() {
        synchronized (this.mObservers) {
            this.mObservers.clear();
        }
    }

    public void unregisterObserver(T t16) {
        if (t16 == null) {
            throw new IllegalArgumentException("The observer is null.");
        }
        synchronized (this.mObservers) {
            int iIndexOf = this.mObservers.indexOf(t16);
            if (iIndexOf == -1) {
                throw new IllegalStateException("Observer " + t16 + " was not registered.");
            }
            this.mObservers.remove(iIndexOf);
        }
    }
}
