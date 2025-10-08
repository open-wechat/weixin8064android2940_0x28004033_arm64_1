package org.chromium.base;

import android.util.Pair;
import au0.p0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class CollectionUtil {
    private CollectionUtil() {
    }

    public static boolean[] booleanListToBooleanArray(List<Boolean> list) {
        boolean[] zArr = new boolean[list.size()];
        for (int i16 = 0; i16 < list.size(); i16++) {
            zArr[i16] = list.get(i16).booleanValue();
        }
        return zArr;
    }

    public static int[] integerCollectionToIntArray(Collection<Integer> collection) {
        int[] iArr = new int[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            iArr[i16] = it.next().intValue();
            i16++;
        }
        return iArr;
    }

    public static long[] longListToLongArray(List<Long> list) {
        long[] jArr = new long[list.size()];
        for (int i16 = 0; i16 < list.size(); i16++) {
            jArr[i16] = list.get(i16).longValue();
        }
        return jArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SafeVarargs
    public static <K, V> HashMap<K, V> newHashMap(Pair<? extends K, ? extends V>... pairArr) {
        p0 p0Var = (HashMap<K, V>) new HashMap();
        for (Pair<? extends K, ? extends V> pair : pairArr) {
            p0Var.put(pair.first, pair.second);
        }
        return p0Var;
    }

    @SafeVarargs
    public static <E> HashSet<E> newHashSet(E... eArr) {
        HashSet<E> hashSet = new HashSet<>(eArr.length);
        Collections.addAll(hashSet, eArr);
        return hashSet;
    }

    public static <T> List<T> strengthen(Collection<WeakReference<T>> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<WeakReference<T>> it = collection.iterator();
        while (it.hasNext()) {
            T t16 = it.next().get();
            if (t16 == null) {
                it.remove();
            } else {
                arrayList.add(t16);
            }
        }
        return arrayList;
    }
}
