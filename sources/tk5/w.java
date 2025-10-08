package tk5;

/* loaded from: classes14.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f365349a;

    public w(Throwable th6, v vVar) {
        if (th6 != null) {
            this.f365349a = th6;
        } else {
            a(0);
            throw null;
        }
    }

    public static /* synthetic */ void a(int i16) {
        String str = i16 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i16 != 1 ? 3 : 2];
        if (i16 != 1) {
            objArr[0] = "throwable";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues$ThrowableWrapper";
        }
        if (i16 != 1) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues$ThrowableWrapper";
        } else {
            objArr[1] = "getThrowable";
        }
        if (i16 != 1) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i16 == 1) {
            throw new IllegalStateException(str2);
        }
    }

    public String toString() {
        return this.f365349a.toString();
    }
}
