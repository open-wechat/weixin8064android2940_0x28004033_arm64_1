package androidx.camera.core.impl.utils;

import f4.i;
import java.io.Serializable;

/* loaded from: classes11.dex */
public abstract class Optional<T> implements Serializable {
    private static final long serialVersionUID = 0;

    public static <T> Optional<T> absent() {
        return Absent.withType();
    }

    public static <T> Optional<T> fromNullable(T t16) {
        return t16 == null ? absent() : new Present(t16);
    }

    public static <T> Optional<T> of(T t16) {
        t16.getClass();
        return new Present(t16);
    }

    public abstract boolean equals(Object obj);

    public abstract T get();

    public abstract int hashCode();

    public abstract boolean isPresent();

    public abstract Optional<T> or(Optional<? extends T> optional);

    public abstract T or(i iVar);

    public abstract T or(T t16);

    public abstract T orNull();

    public abstract String toString();
}
