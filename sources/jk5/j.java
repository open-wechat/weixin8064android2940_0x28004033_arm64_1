package jk5;

/* loaded from: classes14.dex */
public final class j implements k {
    public RuntimeException a(Throwable e16) throws Throwable {
        if (e16 == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "throwable", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$ExceptionHandlingStrategy$1", "handleException"));
        }
        kotlin.jvm.internal.o.g(e16, "e");
        throw e16;
    }
}
