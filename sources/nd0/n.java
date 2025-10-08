package nd0;

import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* loaded from: classes12.dex */
public class n extends q {

    /* renamed from: b, reason: collision with root package name */
    public static Field f310063b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f310064c;

    /* renamed from: d, reason: collision with root package name */
    public static Constructor f310065d;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f310066e;

    /* renamed from: a, reason: collision with root package name */
    public WindowInsets f310067a;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public n() {
        /*
            r6 = this;
            r6.<init>()
            boolean r0 = nd0.n.f310064c
            java.lang.Class<android.view.WindowInsets> r1 = android.view.WindowInsets.class
            r2 = 1
            if (r0 != 0) goto L14
            java.lang.String r0 = "CONSUMED"
            java.lang.reflect.Field r0 = r1.getDeclaredField(r0)     // Catch: java.lang.ReflectiveOperationException -> L12
            nd0.n.f310063b = r0     // Catch: java.lang.ReflectiveOperationException -> L12
        L12:
            nd0.n.f310064c = r2
        L14:
            java.lang.reflect.Field r0 = nd0.n.f310063b
            r3 = 0
            if (r0 == 0) goto L28
            java.lang.Object r0 = r0.get(r3)     // Catch: java.lang.ReflectiveOperationException -> L28
            android.view.WindowInsets r0 = (android.view.WindowInsets) r0     // Catch: java.lang.ReflectiveOperationException -> L28
            if (r0 == 0) goto L28
            android.view.WindowInsets r4 = new android.view.WindowInsets     // Catch: java.lang.ReflectiveOperationException -> L28
            r4.<init>(r0)     // Catch: java.lang.ReflectiveOperationException -> L28
            r3 = r4
            goto L4f
        L28:
            boolean r0 = nd0.n.f310066e
            r4 = 0
            if (r0 != 0) goto L3b
            java.lang.Class[] r0 = new java.lang.Class[r2]     // Catch: java.lang.ReflectiveOperationException -> L39
            java.lang.Class<android.graphics.Rect> r5 = android.graphics.Rect.class
            r0[r4] = r5     // Catch: java.lang.ReflectiveOperationException -> L39
            java.lang.reflect.Constructor r0 = r1.getConstructor(r0)     // Catch: java.lang.ReflectiveOperationException -> L39
            nd0.n.f310065d = r0     // Catch: java.lang.ReflectiveOperationException -> L39
        L39:
            nd0.n.f310066e = r2
        L3b:
            java.lang.reflect.Constructor r0 = nd0.n.f310065d
            if (r0 == 0) goto L4f
            java.lang.Object[] r1 = new java.lang.Object[r2]     // Catch: java.lang.ReflectiveOperationException -> L4f
            android.graphics.Rect r2 = new android.graphics.Rect     // Catch: java.lang.ReflectiveOperationException -> L4f
            r2.<init>()     // Catch: java.lang.ReflectiveOperationException -> L4f
            r1[r4] = r2     // Catch: java.lang.ReflectiveOperationException -> L4f
            java.lang.Object r0 = r0.newInstance(r1)     // Catch: java.lang.ReflectiveOperationException -> L4f
            android.view.WindowInsets r0 = (android.view.WindowInsets) r0     // Catch: java.lang.ReflectiveOperationException -> L4f
            r3 = r0
        L4f:
            r6.f310067a = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: nd0.n.<init>():void");
    }

    @Override // nd0.q
    public x a() {
        x xVar = new x(this.f310067a);
        w wVar = xVar.f310087a;
        wVar.n(null);
        wVar.q(null);
        return xVar;
    }
}
