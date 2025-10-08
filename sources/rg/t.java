package rg;

import android.animation.Animator;
import android.animation.ValueAnimator;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;

/* loaded from: classes10.dex */
public final class t {

    /* renamed from: a */
    public static final t f345391a = new t();

    /* renamed from: b */
    public static Class f345392b;

    /* renamed from: c */
    public static Field f345393c;

    /* renamed from: d */
    public static Field f345394d;

    /* renamed from: e */
    public static int f345395e;

    public final void a(Animator animator) {
        Class cls;
        Class<?> cls2;
        Class<?> cls3;
        String name;
        Class<?> cls4;
        cls = ValueAnimator.class;
        if (animator != null) {
            try {
                cls2 = animator.getClass();
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("Matrix.battery.AnimatorTracker", th6, "hookAnimationHandlerErr " + f345395e + ": " + th6.getMessage(), new Object[0]);
                int i16 = f345395e % 10;
                if (i16 + ((((i16 ^ 10) & ((-i16) | i16)) >> 31) & 10) == 0) {
                    boolean z16 = k1.f345319n;
                    if (k1.f345319n) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Class<?>[] interfaces = (animator != null ? animator.getClass() : ValueAnimator.class).getInterfaces();
                        kotlin.jvm.internal.o.f(interfaces, "getInterfaces(...)");
                        int length = interfaces.length;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= length) {
                                cls3 = null;
                                break;
                            }
                            cls3 = interfaces[i17];
                            if (wk5.i0.l(cls3.getName(), "$AnimationFrameCallback", false)) {
                                break;
                            } else {
                                i17++;
                            }
                        }
                        if (cls3 != null) {
                            linkedHashMap.put("class", cls3.getName());
                            linkedHashMap.put("modifiers", Integer.valueOf(cls3.getModifiers()));
                            try {
                                Field declaredField = Class.class.getDeclaredField("accessFlags");
                                declaredField.setAccessible(true);
                                declaredField.setInt(cls3, (declaredField.getInt(cls3) & (-3)) | 1);
                                name = String.valueOf(declaredField.getInt(cls3));
                            } catch (Exception e16) {
                                com.tencent.mm.sdk.platformtools.m2.n("Matrix.MatrixReportUtils", e16, "modifyAndGetClassAccessFlags failed", new Object[0]);
                                String message = e16.getMessage();
                                name = message == null ? e16.getClass().getName() : message;
                            }
                            linkedHashMap.put("accessFlags", name);
                        }
                        String[] strArr = new String[3];
                        strArr[0] = "AnimationFrameCallback";
                        strArr[1] = String.valueOf(f345395e);
                        strArr[2] = animator != null ? animator.getClass().getName() : null;
                        zn.a.a(1, "errTrackAnimator", th6, linkedHashMap, strArr);
                        return;
                    }
                    return;
                }
                return;
            }
        } else {
            cls2 = cls;
        }
        Class<?>[] interfaces2 = cls2.getInterfaces();
        kotlin.jvm.internal.o.f(interfaces2, "getInterfaces(...)");
        int length2 = interfaces2.length;
        int i18 = 0;
        while (true) {
            if (i18 >= length2) {
                cls4 = null;
                break;
            }
            cls4 = interfaces2[i18];
            if (wk5.i0.l(cls4.getName(), "$AnimationFrameCallback", false)) {
                break;
            } else {
                i18++;
            }
        }
        kotlin.jvm.internal.o.d(cls4);
        f345392b = cls4;
    }
}
