package rg;

import android.os.Build;
import android.view.Choreographer;
import java.lang.reflect.Array;
import java.lang.reflect.Field;

/* loaded from: classes10.dex */
public final class i0 {

    /* renamed from: a */
    public static final i0 f345307a = new i0();

    /* renamed from: b */
    public static Field f345308b;

    /* renamed from: c */
    public static Field f345309c;

    /* renamed from: d */
    public static Field f345310d;

    /* renamed from: e */
    public static Field f345311e;

    public final void a(Object obj) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            if (f345310d == null) {
                Field declaredField = obj.getClass().getDeclaredField("action");
                declaredField.setAccessible(true);
                f345310d = declaredField;
            }
            Field field = f345310d;
            if (field != null) {
                kotlin.jvm.internal.o.d(field);
                Object obj2 = field.get(obj);
                if ((obj2 instanceof Choreographer.FrameCallback) && !(obj2 instanceof d0)) {
                    Field field2 = f345310d;
                    kotlin.jvm.internal.o.d(field2);
                    field2.set(obj, new d0((Choreographer.FrameCallback) obj2));
                } else if ((obj2 instanceof Runnable) && !(obj2 instanceof f0)) {
                    Field field3 = f345310d;
                    kotlin.jvm.internal.o.d(field3);
                    field3.set(obj, new f0((Runnable) obj2));
                } else if (Build.VERSION.SDK_INT >= 33 && (obj2 instanceof Choreographer.VsyncCallback) && !(obj2 instanceof h0)) {
                    Field field4 = f345310d;
                    kotlin.jvm.internal.o.d(field4);
                    field4.set(obj, new h0((Choreographer.VsyncCallback) obj2));
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Matrix.battery.ChoreographerTracker", e16, "reflect action failed", new Object[0]);
            boolean z16 = k1.f345319n;
            if (k1.f345319n) {
                zn.a.a(1, "errTrackChoreographer", e16, null, "action", e16.getMessage());
            }
        }
        try {
            if (f345311e == null) {
                Field declaredField2 = obj.getClass().getDeclaredField("next");
                declaredField2.setAccessible(true);
                f345311e = declaredField2;
            }
            Field field5 = f345311e;
            if (field5 != null) {
                kotlin.jvm.internal.o.d(field5);
                Object obj3 = field5.get(obj);
                if (obj3 != null) {
                    a(obj3);
                }
            }
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.n("Matrix.battery.ChoreographerTracker", e17, "reflect next failed", new Object[0]);
            boolean z17 = k1.f345319n;
            if (k1.f345319n) {
                zn.a.a(1, "errTrackChoreographer", e17, null, "next", e17.getMessage());
            }
        }
    }

    public final void b(Choreographer choreographer) throws IllegalAccessException, NoSuchFieldException, SecurityException, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        kotlin.jvm.internal.o.g(choreographer, "choreographer");
        try {
            if (f345308b == null) {
                Field declaredField = Choreographer.class.getDeclaredField("mCallbackQueues");
                declaredField.setAccessible(true);
                f345308b = declaredField;
            }
            Field field = f345308b;
            if (field != null) {
                kotlin.jvm.internal.o.d(field);
                Object obj = field.get(choreographer);
                if (obj != null) {
                    int length = Array.getLength(obj);
                    for (int i16 = 0; i16 < length; i16++) {
                        Object obj2 = Array.get(obj, i16);
                        if (obj2 != null) {
                            try {
                                if (f345309c == null) {
                                    Field declaredField2 = obj2.getClass().getDeclaredField("mHead");
                                    declaredField2.setAccessible(true);
                                    f345309c = declaredField2;
                                }
                                Field field2 = f345309c;
                                if (field2 != null) {
                                    kotlin.jvm.internal.o.d(field2);
                                    Object obj3 = field2.get(obj2);
                                    if (obj3 != null) {
                                        a(obj3);
                                    }
                                }
                            } catch (Exception e16) {
                                com.tencent.mm.sdk.platformtools.m2.n("Matrix.battery.ChoreographerTracker", e16, "reflect mHead failed", new Object[0]);
                                boolean z16 = k1.f345319n;
                                if (k1.f345319n) {
                                    zn.a.a(1, "errTrackChoreographer", e16, null, "mHead", e16.getMessage());
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.n("Matrix.battery.ChoreographerTracker", e17, "reflect mCallbackQueues failed", new Object[0]);
            boolean z17 = k1.f345319n;
            if (k1.f345319n) {
                zn.a.a(1, "errTrackChoreographer", e17, null, "mCallbackQueues", e17.getMessage());
            }
        }
    }
}
