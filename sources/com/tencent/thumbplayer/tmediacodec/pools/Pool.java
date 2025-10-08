package com.tencent.thumbplayer.tmediacodec.pools;

/* loaded from: classes3.dex */
public interface Pool<T, Y> {
    void clear();

    boolean isEmpty();

    boolean isFull();

    T obtain(Y y16);

    void put(T t16);

    void remove(T t16);
}
