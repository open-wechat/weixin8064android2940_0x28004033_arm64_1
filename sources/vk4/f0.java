package vk4;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class f0 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Integer.valueOf(((String) obj2).length()), Integer.valueOf(((String) obj).length()));
    }
}
