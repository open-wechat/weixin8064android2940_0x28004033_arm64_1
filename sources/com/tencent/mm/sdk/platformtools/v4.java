package com.tencent.mm.sdk.platformtools;

import android.content.ContentValues;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;

/* loaded from: classes6.dex */
public abstract class v4 {
    public static ContentValues a(HashMap map) throws NoSuchMethodException, SecurityException {
        try {
            Constructor declaredConstructor = ContentValues.class.getDeclaredConstructor(HashMap.class);
            declaredConstructor.setAccessible(true);
            return (ContentValues) declaredConstructor.newInstance(map);
        } catch (IllegalAccessException e16) {
            throw new RuntimeException(e16);
        } catch (IllegalArgumentException e17) {
            throw new RuntimeException(e17);
        } catch (InstantiationException e18) {
            throw new RuntimeException(e18);
        } catch (NoSuchMethodException e19) {
            throw new RuntimeException(e19);
        } catch (InvocationTargetException e26) {
            throw new RuntimeException(e26);
        }
    }
}
