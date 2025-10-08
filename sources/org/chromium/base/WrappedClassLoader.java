package org.chromium.base;

import dalvik.system.BaseDexClassLoader;

/* loaded from: classes11.dex */
public class WrappedClassLoader extends ClassLoader {
    private final ClassLoader mPrimaryClassLoader;
    private final ClassLoader mSecondaryClassLoader;

    public WrappedClassLoader(ClassLoader classLoader, ClassLoader classLoader2) {
        this.mPrimaryClassLoader = classLoader;
        this.mSecondaryClassLoader = classLoader2;
    }

    @Override // java.lang.ClassLoader
    public Class<?> findClass(String str) throws ClassNotFoundException {
        try {
            return this.mPrimaryClassLoader.loadClass(str);
        } catch (ClassNotFoundException e16) {
            try {
                return this.mSecondaryClassLoader.loadClass(str);
            } catch (ClassNotFoundException e17) {
                e16.addSuppressed(e17);
                throw e16;
            }
        }
    }

    @Override // java.lang.ClassLoader
    public String findLibrary(String str) {
        String strFindLibrary;
        ClassLoader classLoader = this.mPrimaryClassLoader;
        if (classLoader instanceof BaseDexClassLoader) {
            strFindLibrary = ((BaseDexClassLoader) classLoader).findLibrary(str);
            if (strFindLibrary != null) {
                return strFindLibrary;
            }
        } else {
            strFindLibrary = null;
        }
        ClassLoader classLoader2 = this.mSecondaryClassLoader;
        return classLoader2 instanceof BaseDexClassLoader ? ((BaseDexClassLoader) classLoader2).findLibrary(str) : strFindLibrary;
    }
}
