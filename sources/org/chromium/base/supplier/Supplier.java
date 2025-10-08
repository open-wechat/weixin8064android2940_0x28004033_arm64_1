package org.chromium.base.supplier;

/* loaded from: classes11.dex */
public interface Supplier<T> {

    /* renamed from: org.chromium.base.supplier.Supplier$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ boolean $assertionsDisabled = false;
    }

    static {
        boolean z16 = AnonymousClass1.$assertionsDisabled;
    }

    T get();

    default boolean hasValue() {
        T t16 = get();
        if (AnonymousClass1.$assertionsDisabled || t16 == get()) {
            return t16 != null;
        }
        throw new AssertionError("Value provided by #get() must not change.");
    }
}
