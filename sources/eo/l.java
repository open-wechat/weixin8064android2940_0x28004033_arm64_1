package eo;

import java.util.List;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public abstract class l {
    public static final Object a(List list) {
        kotlin.jvm.internal.o.g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(0);
    }

    public static final Object b(List list) {
        kotlin.jvm.internal.o.g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(ph5.c0.h(list));
    }
}
