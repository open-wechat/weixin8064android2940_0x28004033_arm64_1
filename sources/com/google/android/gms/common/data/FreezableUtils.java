package com.google.android.gms.common.data;

import au0.y;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class FreezableUtils {
    public static <T, E extends Freezable<T>> ArrayList<T> freeze(ArrayList<E> arrayList) {
        y yVar = (ArrayList<T>) new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            yVar.add(arrayList.get(i16).freeze());
        }
        return yVar;
    }

    public static <T, E extends Freezable<T>> ArrayList<T> freezeIterable(Iterable<E> iterable) {
        y yVar = (ArrayList<T>) new ArrayList();
        Iterator<E> it = iterable.iterator();
        while (it.hasNext()) {
            yVar.add(it.next().freeze());
        }
        return yVar;
    }

    public static <T, E extends Freezable<T>> ArrayList<T> freeze(E[] eArr) {
        y yVar = (ArrayList<T>) new ArrayList(eArr.length);
        for (E e16 : eArr) {
            yVar.add(e16.freeze());
        }
        return yVar;
    }
}
