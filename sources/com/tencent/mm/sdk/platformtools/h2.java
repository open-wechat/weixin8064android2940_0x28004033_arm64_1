package com.tencent.mm.sdk.platformtools;

import android.app.Activity;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* loaded from: classes11.dex */
public class h2 {

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f182111b;

    /* renamed from: c, reason: collision with root package name */
    public final Class f182112c;

    /* renamed from: d, reason: collision with root package name */
    public final Field f182113d;

    /* renamed from: e, reason: collision with root package name */
    public final Throwable f182114e;

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f182110a = new WeakReference(new Object());

    /* renamed from: f, reason: collision with root package name */
    public int f182115f = 0;

    public h2(Activity activity, Field field, Throwable th6) {
        this.f182111b = new WeakReference(activity);
        this.f182112c = activity.getClass();
        this.f182113d = field;
        this.f182114e = th6;
    }

    public String a() {
        Object obj = this.f182111b.get();
        Field field = this.f182113d;
        Class cls = this.f182112c;
        if (obj == null) {
            if (field == null) {
                return "ui of class [" + cls.getName() + "] which is subclass of\n listener or callback and held by other 'Manager' class is recycled";
            }
            return "ui of class [" + cls.getName() + "] held by\n [" + b() + "] is recycled";
        }
        if (field == null) {
            return "ui of class [" + cls.getName() + "] which is subclass of\n listener or callback and held by other 'Manager' class is leaked.\n Perhaps you should remove any instance of this class from any 'Manager'";
        }
        return "ui of class [" + cls.getName() + "] held by\n [" + b() + "] is leaked.\n Perhaps you should remove the holder from any 'Manager' class when the leaked ui was destroyed.";
    }

    public final String b() {
        Field field = this.f182113d;
        if (field == null) {
            return "#null#";
        }
        Class<?> declaringClass = field.getDeclaringClass();
        if (!declaringClass.isAnonymousClass()) {
            return "field " + field.getName() + " defined in " + declaringClass.getName();
        }
        Object genericSuperclass = declaringClass.getGenericSuperclass();
        Object obj = declaringClass;
        if (Object.class.equals(genericSuperclass)) {
            obj = declaringClass.getGenericInterfaces()[0];
        } else if (genericSuperclass != null) {
            obj = genericSuperclass;
        }
        return "field " + field.getName() + " define in anonymous class of " + obj.toString().replace('<', '#').replace('>', '#');
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof h2)) {
            return false;
        }
        h2 h2Var = (h2) obj;
        Object obj2 = this.f182111b.get();
        Object obj3 = h2Var.f182111b.get();
        if (!((obj2 == null && obj3 == null) ? true : (obj2 == null || obj3 == null) ? false : obj2.equals(obj3))) {
            return false;
        }
        Field field = this.f182113d;
        Field field2 = h2Var.f182113d;
        if (!((field == null && field2 == null) ? true : (field == null || field2 == null) ? false : field.equals(field2))) {
            return false;
        }
        Throwable th6 = this.f182114e;
        Throwable th7 = h2Var.f182114e;
        if (th6 == null && th7 == null) {
            return true;
        }
        if (th6 == null || th7 == null) {
            return false;
        }
        return th6.equals(th7);
    }

    public int hashCode() {
        Object obj = this.f182111b.get();
        int iHashCode = obj != null ? obj.hashCode() : 0;
        Field field = this.f182113d;
        int iHashCode2 = field != null ? field.hashCode() : 0;
        Throwable th6 = this.f182114e;
        return iHashCode + iHashCode2 + (th6 != null ? th6.hashCode() : 0);
    }

    public String toString() throws Throwable {
        PrintWriter printWriter;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(b());
        sb6.append("@");
        StringWriter stringWriter = new StringWriter();
        try {
            printWriter = new PrintWriter(stringWriter);
        } catch (Throwable th6) {
            th = th6;
            printWriter = null;
        }
        try {
            this.f182114e.printStackTrace(printWriter);
            x8.v1(printWriter);
            sb6.append(stringWriter.toString().replace('\n', '|'));
            return sb6.toString();
        } catch (Throwable th7) {
            th = th7;
            x8.v1(printWriter);
            throw th;
        }
    }
}
