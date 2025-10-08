package uj5;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes14.dex */
public class u {

    /* renamed from: a */
    public final h0 f373523a;

    /* renamed from: b */
    public final Object f373524b;

    /* renamed from: c */
    public final h0 f373525c;

    /* renamed from: d */
    public final t f373526d;

    /* renamed from: e */
    public final Method f373527e;

    public u(h0 h0Var, Object obj, h0 h0Var2, t tVar, Class cls) {
        if (h0Var == null) {
            throw new IllegalArgumentException("Null containingTypeDefaultInstance");
        }
        if (tVar.f373517e == g1.f373457i && h0Var2 == null) {
            throw new IllegalArgumentException("Null messageDefaultInstance");
        }
        this.f373523a = h0Var;
        this.f373524b = obj;
        this.f373525c = h0Var2;
        this.f373526d = tVar;
        if (!w.class.isAssignableFrom(cls)) {
            this.f373527e = null;
            return;
        }
        try {
            this.f373527e = cls.getMethod("valueOf", Integer.TYPE);
        } catch (NoSuchMethodException e16) {
            String name = cls.getName();
            StringBuilder sb6 = new StringBuilder(name.length() + 45 + "valueOf".length());
            sb6.append("Generated message class \"");
            sb6.append(name);
            sb6.append("\" missing method \"valueOf\".");
            throw new RuntimeException(sb6.toString(), e16);
        }
    }

    public Object a(Object obj) {
        if (this.f373526d.f373517e.f373460d != h1.ENUM) {
            return obj;
        }
        try {
            return this.f373527e.invoke(null, (Integer) obj);
        } catch (IllegalAccessException e16) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e16);
        } catch (InvocationTargetException e17) {
            Throwable cause = e17.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public Object b(Object obj) {
        return this.f373526d.f373517e.f373460d == h1.ENUM ? Integer.valueOf(((w) obj).getNumber()) : obj;
    }
}
