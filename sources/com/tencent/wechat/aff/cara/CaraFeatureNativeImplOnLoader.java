package com.tencent.wechat.aff.cara;

import com.tencent.wechat.zidl2.ZidlBaseBridge;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;

/* loaded from: classes14.dex */
public class CaraFeatureNativeImplOnLoader {
    private static CaraFeatureNativeImplOnLoader instance = new CaraFeatureNativeImplOnLoader();
    private static Class<?> caraNativeFeatureCenterRegistedClass = null;
    private static Class<?> caraNativeAccountFeatureCenterRegistedClass = null;
    private static Class<?> caraNativeDiscoverViewFeatureCenterRegistedClass = null;
    private static Class<?> caraNativeLiveFeatureCenterRegistedClass = null;
    private static Class<?> caraNativeContactFeatureCenterRegistedClass = null;
    private static Class<?> caraNativeSessionFeatureCenterRegistedClass = null;
    private static Class<?> caraNativeFinderFeatureCenterRegistedClass = null;

    public static void createCaraNativeAccountFeatureCenter(Object obj) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ZidlBaseBridge zidlBaseBridge = (ZidlBaseBridge) obj;
        try {
            Constructor<?> declaredConstructor = caraNativeAccountFeatureCenterRegistedClass.getDeclaredConstructor(new Class[0]);
            declaredConstructor.setAccessible(true);
            Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
            zidlBaseBridge.attachStub(objNewInstance);
            Objects.toString(objNewInstance);
        } catch (Exception e16) {
            e16.toString();
        }
    }

    public static void createCaraNativeContactFeatureCenter(Object obj) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ZidlBaseBridge zidlBaseBridge = (ZidlBaseBridge) obj;
        try {
            Constructor<?> declaredConstructor = caraNativeContactFeatureCenterRegistedClass.getDeclaredConstructor(new Class[0]);
            declaredConstructor.setAccessible(true);
            Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
            zidlBaseBridge.attachStub(objNewInstance);
            Objects.toString(objNewInstance);
        } catch (Exception e16) {
            e16.toString();
        }
    }

    public static void createCaraNativeDiscoverViewFeatureCenter(Object obj) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ZidlBaseBridge zidlBaseBridge = (ZidlBaseBridge) obj;
        try {
            Constructor<?> declaredConstructor = caraNativeDiscoverViewFeatureCenterRegistedClass.getDeclaredConstructor(new Class[0]);
            declaredConstructor.setAccessible(true);
            Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
            zidlBaseBridge.attachStub(objNewInstance);
            Objects.toString(objNewInstance);
        } catch (Exception e16) {
            e16.toString();
        }
    }

    public static void createCaraNativeFeatureCenter(Object obj) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ZidlBaseBridge zidlBaseBridge = (ZidlBaseBridge) obj;
        try {
            Constructor<?> declaredConstructor = caraNativeFeatureCenterRegistedClass.getDeclaredConstructor(new Class[0]);
            declaredConstructor.setAccessible(true);
            Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
            zidlBaseBridge.attachStub(objNewInstance);
            Objects.toString(objNewInstance);
        } catch (Exception e16) {
            e16.toString();
        }
    }

    public static void createCaraNativeFinderFeatureCenter(Object obj) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ZidlBaseBridge zidlBaseBridge = (ZidlBaseBridge) obj;
        try {
            Constructor<?> declaredConstructor = caraNativeFinderFeatureCenterRegistedClass.getDeclaredConstructor(new Class[0]);
            declaredConstructor.setAccessible(true);
            Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
            zidlBaseBridge.attachStub(objNewInstance);
            Objects.toString(objNewInstance);
        } catch (Exception e16) {
            e16.toString();
        }
    }

    public static void createCaraNativeLiveFeatureCenter(Object obj) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ZidlBaseBridge zidlBaseBridge = (ZidlBaseBridge) obj;
        try {
            Constructor<?> declaredConstructor = caraNativeLiveFeatureCenterRegistedClass.getDeclaredConstructor(new Class[0]);
            declaredConstructor.setAccessible(true);
            Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
            zidlBaseBridge.attachStub(objNewInstance);
            Objects.toString(objNewInstance);
        } catch (Exception e16) {
            e16.toString();
        }
    }

    public static void createCaraNativeSessionFeatureCenter(Object obj) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ZidlBaseBridge zidlBaseBridge = (ZidlBaseBridge) obj;
        try {
            Constructor<?> declaredConstructor = caraNativeSessionFeatureCenterRegistedClass.getDeclaredConstructor(new Class[0]);
            declaredConstructor.setAccessible(true);
            Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
            zidlBaseBridge.attachStub(objNewInstance);
            Objects.toString(objNewInstance);
        } catch (Exception e16) {
            e16.toString();
        }
    }

    public static CaraFeatureNativeImplOnLoader getInstance() {
        return instance;
    }

    public void onLoader() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void registerCaraNativeAccountFeatureCenter(Class<T> cls) {
        caraNativeAccountFeatureCenterRegistedClass = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void registerCaraNativeContactFeatureCenter(Class<T> cls) {
        caraNativeContactFeatureCenterRegistedClass = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void registerCaraNativeDiscoverViewFeatureCenter(Class<T> cls) {
        caraNativeDiscoverViewFeatureCenterRegistedClass = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void registerCaraNativeFeatureCenter(Class<T> cls) {
        caraNativeFeatureCenterRegistedClass = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void registerCaraNativeFinderFeatureCenter(Class<T> cls) {
        caraNativeFinderFeatureCenterRegistedClass = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void registerCaraNativeLiveFeatureCenter(Class<T> cls) {
        caraNativeLiveFeatureCenterRegistedClass = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void registerCaraNativeSessionFeatureCenter(Class<T> cls) {
        caraNativeSessionFeatureCenterRegistedClass = cls;
    }
}
