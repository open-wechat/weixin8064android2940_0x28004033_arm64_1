package org.chromium.base;

@FunctionalInterface
/* loaded from: classes11.dex */
public interface Callback<T> {

    public static abstract class Helper {
        public static void onBooleanResultFromNative(Callback callback, boolean z16) {
            callback.lambda$bind$0(Boolean.valueOf(z16));
        }

        public static void onIntResultFromNative(Callback callback, int i16) {
            callback.lambda$bind$0(Integer.valueOf(i16));
        }

        public static void onLongResultFromNative(Callback callback, long j16) {
            callback.lambda$bind$0(Long.valueOf(j16));
        }

        public static void onObjectResultFromNative(Callback callback, Object obj) {
            callback.lambda$bind$0(obj);
        }

        public static void onTimeResultFromNative(Callback callback, long j16) {
            callback.lambda$bind$0(Long.valueOf(j16));
        }

        public static void runRunnable(Runnable runnable) {
            runnable.run();
        }
    }

    default Runnable bind(final T t16) {
        return new Runnable() { // from class: org.chromium.base.Callback$$a
            @Override // java.lang.Runnable
            public final void run() {
                this.f321525d.lambda$bind$0(t16);
            }
        };
    }

    /* renamed from: onResult, reason: merged with bridge method [inline-methods] */
    void lambda$bind$0(T t16);
}
