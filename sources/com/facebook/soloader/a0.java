package com.facebook.soloader;

import dalvik.system.BaseDexClassLoader;

/* loaded from: classes6.dex */
public abstract class a0 {
    public static String a() throws NoSuchMethodException, SecurityException {
        ClassLoader classLoader = c0.class.getClassLoader();
        if (classLoader == null || (classLoader instanceof BaseDexClassLoader)) {
            try {
                return (String) BaseDexClassLoader.class.getMethod("getLdLibraryPath", new Class[0]).invoke((BaseDexClassLoader) classLoader, new Object[0]);
            } catch (Exception e16) {
                throw new RuntimeException("Cannot call getLdLibraryPath", e16);
            }
        }
        throw new IllegalStateException("ClassLoader " + classLoader.getClass().getName() + " should be of type BaseDexClassLoader");
    }
}
