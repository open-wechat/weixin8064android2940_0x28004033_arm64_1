package com.google.gson.internal;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* loaded from: classes11.dex */
public class j implements d0 {

    /* renamed from: a */
    public final i0 f26445a;

    /* renamed from: b */
    public final /* synthetic */ Class f26446b;

    /* renamed from: c */
    public final /* synthetic */ Type f26447c;

    public j(r rVar, Class cls, Type type) throws NoSuchFieldException, NoSuchMethodException, ClassNotFoundException, SecurityException {
        i0 h0Var;
        this.f26446b = cls;
        this.f26447c = type;
        try {
            Class<?> cls2 = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls2.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            h0Var = new e0(cls2.getMethod("allocateInstance", Class.class), declaredField.get(null));
        } catch (Exception unused) {
            try {
                try {
                    Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                    declaredMethod.setAccessible(true);
                    int iIntValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                    Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                    declaredMethod2.setAccessible(true);
                    h0Var = new f0(declaredMethod2, iIntValue);
                } catch (Exception unused2) {
                    Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                    declaredMethod3.setAccessible(true);
                    h0Var = new g0(declaredMethod3);
                }
            } catch (Exception unused3) {
                h0Var = new h0();
            }
        }
        this.f26445a = h0Var;
    }

    @Override // com.google.gson.internal.d0
    public Object a() {
        try {
            return this.f26445a.b(this.f26446b);
        } catch (Exception e16) {
            throw new RuntimeException("Unable to invoke no-args constructor for " + this.f26447c + ". Registering an InstanceCreator with Gson for this type may fix this problem.", e16);
        }
    }
}
