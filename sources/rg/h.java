package rg;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.view.View;
import java.lang.reflect.Field;

/* loaded from: classes10.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f345297a = new h();

    /* renamed from: b, reason: collision with root package name */
    public static Field f345298b;

    /* renamed from: c, reason: collision with root package name */
    public static Field f345299c;

    /* renamed from: d, reason: collision with root package name */
    public static Field f345300d;

    /* renamed from: e, reason: collision with root package name */
    public static Field f345301e;

    /* renamed from: f, reason: collision with root package name */
    public static Field f345302f;

    public final String a(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        if (!(animator instanceof ObjectAnimator)) {
            return null;
        }
        ObjectAnimator objectAnimator = (ObjectAnimator) animator;
        if (!(objectAnimator.getTarget() instanceof View)) {
            return null;
        }
        Object target = objectAnimator.getTarget();
        kotlin.jvm.internal.o.e(target, "null cannot be cast to non-null type android.view.View");
        return c((View) target);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String b(java.lang.Object r5) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, android.content.res.Resources.NotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rg.h.b(java.lang.Object):java.lang.String");
    }

    public final String c(View view) throws Resources.NotFoundException {
        if (view == null) {
            return null;
        }
        String name = view.getClass().getName();
        boolean z16 = false;
        if (!wk5.i0.w(name, "android.", false) && !wk5.i0.w(name, "androidx.", false) && !wk5.i0.w(name, "java.", false) && !wk5.i0.w(name, "dalvik.", false) && !wk5.i0.w(name, "$Proxy", false)) {
            z16 = true;
        }
        if (z16) {
            return "vt-".concat(name);
        }
        try {
            return "vid-" + view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception unused) {
            return null;
        }
    }
}
