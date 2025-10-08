package org.chromium.base;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.chromium.build.BuildConfig;

/* loaded from: classes14.dex */
public class LifetimeAssert {
    static TestHook sTestHook;
    private final Object mTarget;
    final WrappedReference mWrapper;

    public static class CreationException extends RuntimeException {
        public CreationException() {
            super("vvv This is where object was created. vvv");
        }
    }

    public static class LifetimeAssertException extends RuntimeException {
        public LifetimeAssertException(String str, Throwable th6) {
            super(str, th6);
        }
    }

    public interface TestHook {
        void onCleaned(WrappedReference wrappedReference, String str);
    }

    public static class WrappedReference extends PhantomReference<Object> {
        final CreationException mCreationException;
        boolean mSafeToGc;
        final Class<?> mTargetClass;
        private static ReferenceQueue<Object> sReferenceQueue = new ReferenceQueue<>();
        private static Set<WrappedReference> sActiveWrappers = Collections.synchronizedSet(new HashSet());

        static {
            new Thread("GcStateAssertQueue") { // from class: org.chromium.base.LifetimeAssert.WrappedReference.1
                {
                    setDaemon(true);
                    start();
                }

                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    while (true) {
                        try {
                            WrappedReference wrappedReference = (WrappedReference) WrappedReference.sReferenceQueue.remove();
                            if (WrappedReference.sActiveWrappers.remove(wrappedReference)) {
                                if (wrappedReference.mSafeToGc) {
                                    TestHook testHook = LifetimeAssert.sTestHook;
                                    if (testHook != null) {
                                        testHook.onCleaned(wrappedReference, null);
                                    }
                                } else {
                                    String str = String.format("Object of type %s was GC'ed without cleanup. Refer to \"Caused by\" for where object was created.", wrappedReference.mTargetClass.getName());
                                    TestHook testHook2 = LifetimeAssert.sTestHook;
                                    if (testHook2 == null) {
                                        throw new LifetimeAssertException(str, wrappedReference.mCreationException);
                                    }
                                    testHook2.onCleaned(wrappedReference, str);
                                }
                            }
                        } catch (InterruptedException e16) {
                            throw new RuntimeException(e16);
                        }
                    }
                }
            };
        }

        public WrappedReference(Object obj, CreationException creationException, boolean z16) {
            super(obj, sReferenceQueue);
            this.mCreationException = creationException;
            this.mSafeToGc = z16;
            this.mTargetClass = obj.getClass();
            sActiveWrappers.add(this);
        }
    }

    private LifetimeAssert(WrappedReference wrappedReference, Object obj) {
        this.mWrapper = wrappedReference;
        this.mTarget = obj;
    }

    public static void assertAllInstancesDestroyedForTesting() {
        if (BuildConfig.ENABLE_ASSERTS) {
            synchronized (WrappedReference.sActiveWrappers) {
                try {
                    for (WrappedReference wrappedReference : WrappedReference.sActiveWrappers) {
                        if (!wrappedReference.mSafeToGc) {
                            throw new LifetimeAssertException(String.format("Object of type %s was not destroyed after test completed. Refer to \"Caused by\" for where object was created.", wrappedReference.mTargetClass.getName()), wrappedReference.mCreationException);
                        }
                    }
                } finally {
                    WrappedReference.sActiveWrappers.clear();
                }
            }
        }
    }

    public static LifetimeAssert create(Object obj) {
        if (BuildConfig.ENABLE_ASSERTS) {
            return new LifetimeAssert(new WrappedReference(obj, new CreationException(), false), obj);
        }
        return null;
    }

    public static void resetForTesting() {
        if (BuildConfig.ENABLE_ASSERTS) {
            WrappedReference.sActiveWrappers.clear();
        }
    }

    public static void setSafeToGc(LifetimeAssert lifetimeAssert, boolean z16) {
        if (BuildConfig.ENABLE_ASSERTS) {
            synchronized (lifetimeAssert.mTarget) {
                lifetimeAssert.mWrapper.mSafeToGc = z16;
            }
        }
    }

    public static LifetimeAssert create(Object obj, boolean z16) {
        if (BuildConfig.ENABLE_ASSERTS) {
            return new LifetimeAssert(new WrappedReference(obj, new CreationException(), z16), obj);
        }
        return null;
    }
}
