package com.tencent.wechat.mm.biz;

import com.tencent.wechat.zidl2.ZidlBaseBridge;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;

/* loaded from: classes9.dex */
class ZIDL_fvl8 {
    public static void ZIDL_fvl8XfLk(Object obj) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ZidlBaseBridge zidlBaseBridge = (ZidlBaseBridge) obj;
        try {
            Constructor declaredConstructor = o0.f203345a.getDeclaredConstructor(new Class[0]);
            declaredConstructor.setAccessible(true);
            Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
            zidlBaseBridge.attachStub(objNewInstance);
            Objects.toString(objNewInstance);
        } catch (Exception e16) {
            e16.toString();
        }
    }

    public static void ZIDL_fvl8iIsE(Object obj) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ZidlBaseBridge zidlBaseBridge = (ZidlBaseBridge) obj;
        try {
            Constructor declaredConstructor = o0.f203346b.getDeclaredConstructor(new Class[0]);
            declaredConstructor.setAccessible(true);
            Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
            zidlBaseBridge.attachStub(objNewInstance);
            Objects.toString(objNewInstance);
        } catch (Exception e16) {
            e16.toString();
        }
    }
}
