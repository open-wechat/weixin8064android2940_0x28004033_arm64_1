package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public final class h0 {

    /* renamed from: g */
    public static h0 f5448g;

    /* renamed from: a */
    public WeakHashMap f5456a;

    /* renamed from: b */
    public t0.o f5457b;

    /* renamed from: c */
    public final WeakHashMap f5458c = new WeakHashMap(0);

    /* renamed from: d */
    public TypedValue f5459d;

    /* renamed from: e */
    public boolean f5460e;

    /* renamed from: f */
    public static final PorterDuff.Mode f5447f = PorterDuff.Mode.SRC_IN;

    /* renamed from: h */
    public static final f0 f5449h = new f0(6);

    /* renamed from: i */
    public static final int[] f5450i = {R.drawable.bf9, R.drawable.bf7, R.drawable.be0};

    /* renamed from: j */
    public static final int[] f5451j = {R.drawable.be8, R.drawable.an, R.drawable.bec, R.drawable.be9, R.drawable.be_, R.drawable.beb, R.drawable.bea};

    /* renamed from: k */
    public static final int[] f5452k = {R.drawable.bf6, R.drawable.bf8, R.drawable.be7, R.drawable.at, R.drawable.bf0, R.drawable.bf2, R.drawable.bf4, R.drawable.bf1, R.drawable.bf3, R.drawable.bf5};

    /* renamed from: l */
    public static final int[] f5453l = {R.drawable.ber, R.drawable.a2, R.drawable.beq};

    /* renamed from: m */
    public static final int[] f5454m = {R.drawable.as, R.drawable.au};

    /* renamed from: n */
    public static final int[] f5455n = {R.drawable.y, R.drawable.a1};

    public static boolean b(int[] iArr, int i16) {
        for (int i17 : iArr) {
            if (i17 == i16) {
                return true;
            }
        }
        return false;
    }

    public static synchronized h0 f() {
        if (f5448g == null) {
            f5448g = new h0();
        }
        return f5448g;
    }

    public static synchronized PorterDuffColorFilter j(int i16, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        f0 f0Var = f5449h;
        f0Var.getClass();
        int i17 = (i16 + 31) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) f0Var.get(Integer.valueOf(mode.hashCode() + i17));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i16, mode);
            f0Var.getClass();
        }
        return porterDuffColorFilter;
    }

    public static void l(Drawable drawable, int i16, PorterDuff.Mode mode) {
        if (y0.a(drawable)) {
            drawable = drawable.mutate();
        }
        if (mode == null) {
            mode = f5447f;
        }
        drawable.setColorFilter(j(i16, mode));
    }

    public static void m(Drawable drawable, o2 o2Var, int[] iArr) {
        if (!y0.a(drawable) || drawable.mutate() == drawable) {
            boolean z16 = o2Var.f5528d;
            if (!z16 && !o2Var.f5527c) {
                drawable.clearColorFilter();
                return;
            }
            PorterDuffColorFilter porterDuffColorFilterJ = null;
            ColorStateList colorStateList = z16 ? o2Var.f5525a : null;
            PorterDuff.Mode mode = o2Var.f5527c ? o2Var.f5526b : f5447f;
            if (colorStateList != null && mode != null) {
                porterDuffColorFilterJ = j(colorStateList.getColorForState(iArr, 0), mode);
            }
            drawable.setColorFilter(porterDuffColorFilterJ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x006a A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean n(android.content.Context r7, int r8, android.graphics.drawable.Drawable r9) {
        /*
            int[] r0 = androidx.appcompat.widget.h0.f5450i
            boolean r0 = b(r0, r8)
            r1 = 1
            android.graphics.PorterDuff$Mode r2 = androidx.appcompat.widget.h0.f5447f
            r3 = 0
            r4 = -1
            if (r0 == 0) goto L13
            r8 = 2130968916(0x7f040154, float:1.75465E38)
        L10:
            r5 = r1
        L11:
            r0 = r4
            goto L4d
        L13:
            int[] r0 = androidx.appcompat.widget.h0.f5452k
            boolean r0 = b(r0, r8)
            if (r0 == 0) goto L1f
            r8 = 2130968914(0x7f040152, float:1.7546495E38)
            goto L10
        L1f:
            int[] r0 = androidx.appcompat.widget.h0.f5453l
            boolean r0 = b(r0, r8)
            r5 = 16842801(0x1010031, float:2.3693695E-38)
            if (r0 == 0) goto L30
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.MULTIPLY
        L2c:
            r0 = r4
            r8 = r5
            r5 = r1
            goto L4d
        L30:
            r0 = 2131230800(0x7f080050, float:1.8077663E38)
            if (r8 != r0) goto L44
            r8 = 1109603123(0x42233333, float:40.8)
            int r8 = java.lang.Math.round(r8)
            r0 = 16842800(0x1010030, float:2.3693693E-38)
            r5 = r1
            r6 = r0
            r0 = r8
            r8 = r6
            goto L4d
        L44:
            r0 = 2131230775(0x7f080037, float:1.8077612E38)
            if (r8 != r0) goto L4a
            goto L2c
        L4a:
            r8 = r3
            r5 = r8
            goto L11
        L4d:
            if (r5 == 0) goto L6a
            boolean r3 = androidx.appcompat.widget.y0.a(r9)
            if (r3 == 0) goto L59
            android.graphics.drawable.Drawable r9 = r9.mutate()
        L59:
            int r7 = androidx.appcompat.widget.m2.b(r7, r8)
            android.graphics.PorterDuffColorFilter r7 = j(r7, r2)
            r9.setColorFilter(r7)
            if (r0 == r4) goto L69
            r9.setAlpha(r0)
        L69:
            return r1
        L6a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.h0.n(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
    }

    public final synchronized boolean a(Context context, long j16, Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState == null) {
            return false;
        }
        t0.f fVar = (t0.f) this.f5458c.get(context);
        if (fVar == null) {
            fVar = new t0.f();
            this.f5458c.put(context, fVar);
        }
        fVar.d(j16, new WeakReference(constantState));
        return true;
    }

    public final ColorStateList c(Context context, int i16) {
        int iB = m2.b(context, R.attr.cn);
        return new ColorStateList(new int[][]{m2.f5508b, m2.f5510d, m2.f5509c, m2.f5512f}, new int[]{m2.a(context, R.attr.cl), x3.b.g(iB, i16), x3.b.g(iB, i16), i16});
    }

    public final Drawable d(Context context, int i16) throws Resources.NotFoundException {
        if (this.f5459d == null) {
            this.f5459d = new TypedValue();
        }
        TypedValue typedValue = this.f5459d;
        context.getResources().getValue(i16, typedValue, true);
        long j16 = (typedValue.assetCookie << 32) | typedValue.data;
        Drawable drawableG = g(context, j16);
        if (drawableG != null) {
            return drawableG;
        }
        if (i16 == R.drawable.a3) {
            drawableG = new LayerDrawable(new Drawable[]{h(context, R.drawable.a2), h(context, R.drawable.be7)});
        }
        if (drawableG != null) {
            drawableG.setChangingConfigurations(typedValue.changingConfigurations);
            a(context, j16, drawableG);
        }
        return drawableG;
    }

    public final ColorStateList e(Context context) {
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList colorStateListC = m2.c(context, R.attr.ct);
        if (colorStateListC == null || !colorStateListC.isStateful()) {
            iArr[0] = m2.f5508b;
            iArr2[0] = m2.a(context, R.attr.ct);
            iArr[1] = m2.f5511e;
            iArr2[1] = m2.b(context, R.attr.cm);
            iArr[2] = m2.f5512f;
            iArr2[2] = m2.b(context, R.attr.ct);
        } else {
            int[] iArr3 = m2.f5508b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListC.getColorForState(iArr3, 0);
            iArr[1] = m2.f5511e;
            iArr2[1] = m2.b(context, R.attr.cm);
            iArr[2] = m2.f5512f;
            iArr2[2] = colorStateListC.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public final synchronized Drawable g(Context context, long j16) {
        t0.f fVar = (t0.f) this.f5458c.get(context);
        if (fVar == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) fVar.c(j16, null);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            int iB = t0.e.b(fVar.f360050e, fVar.f360052g, j16);
            if (iB >= 0) {
                Object[] objArr = fVar.f360051f;
                Object obj = objArr[iB];
                Object obj2 = t0.f.f360048h;
                if (obj != obj2) {
                    objArr[iB] = obj2;
                    fVar.f360049d = true;
                }
            }
        }
        return null;
    }

    public synchronized Drawable h(Context context, int i16) {
        return i(context, i16, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x0029, code lost:
    
        if (r1 != false) goto L71;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized android.graphics.drawable.Drawable i(android.content.Context r10, int r11, boolean r12) {
        /*
            r9 = this;
            monitor-enter(r9)
            boolean r0 = r9.f5460e     // Catch: java.lang.Throwable -> Le5
            r1 = 1
            if (r0 == 0) goto L7
            goto L2b
        L7:
            r9.f5460e = r1     // Catch: java.lang.Throwable -> Le5
            r0 = 2131230847(0x7f08007f, float:1.8077758E38)
            android.graphics.drawable.Drawable r0 = r9.h(r10, r0)     // Catch: java.lang.Throwable -> Le5
            r2 = 0
            if (r0 == 0) goto Ldb
            boolean r3 = r0 instanceof o5.d     // Catch: java.lang.Throwable -> Le5
            if (r3 != 0) goto L29
            java.lang.Class r0 = r0.getClass()     // Catch: java.lang.Throwable -> Le5
            java.lang.String r0 = r0.getName()     // Catch: java.lang.Throwable -> Le5
            java.lang.String r3 = "android.graphics.drawable.VectorDrawable"
            boolean r0 = r3.equals(r0)     // Catch: java.lang.Throwable -> Le5
            if (r0 == 0) goto L28
            goto L29
        L28:
            r1 = r2
        L29:
            if (r1 == 0) goto Ldb
        L2b:
            r0 = 0
            android.graphics.drawable.Drawable r1 = r9.d(r10, r11)     // Catch: java.lang.Throwable -> Le5
            if (r1 != 0) goto L38
            java.lang.Object r1 = u3.j.f369215a     // Catch: java.lang.Throwable -> Le5
            android.graphics.drawable.Drawable r1 = u3.e.b(r10, r11)     // Catch: java.lang.Throwable -> Le5
        L38:
            if (r1 == 0) goto Ld5
            android.content.res.ColorStateList r2 = r9.k(r10, r11)     // Catch: java.lang.Throwable -> Le5
            if (r2 == 0) goto L5c
            boolean r10 = androidx.appcompat.widget.y0.a(r1)     // Catch: java.lang.Throwable -> Le5
            if (r10 == 0) goto L4a
            android.graphics.drawable.Drawable r1 = r1.mutate()     // Catch: java.lang.Throwable -> Le5
        L4a:
            y3.b.h(r1, r2)     // Catch: java.lang.Throwable -> Le5
            r10 = 2131230831(0x7f08006f, float:1.8077726E38)
            if (r11 != r10) goto L54
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY     // Catch: java.lang.Throwable -> Le5
        L54:
            if (r0 == 0) goto L59
            y3.b.i(r1, r0)     // Catch: java.lang.Throwable -> Le5
        L59:
            r0 = r1
            goto Ld4
        L5c:
            android.graphics.PorterDuff$Mode r2 = androidx.appcompat.widget.h0.f5447f     // Catch: java.lang.Throwable -> Le5
            r3 = 2131230823(0x7f080067, float:1.807771E38)
            r4 = 16908301(0x102000d, float:2.3877265E-38)
            r5 = 16908303(0x102000f, float:2.387727E-38)
            r6 = 16908288(0x1020000, float:2.387723E-38)
            r7 = 2130968914(0x7f040152, float:1.7546495E38)
            r8 = 2130968916(0x7f040154, float:1.75465E38)
            if (r11 != r3) goto L96
            r11 = r1
            android.graphics.drawable.LayerDrawable r11 = (android.graphics.drawable.LayerDrawable) r11     // Catch: java.lang.Throwable -> Le5
            android.graphics.drawable.Drawable r12 = r11.findDrawableByLayerId(r6)     // Catch: java.lang.Throwable -> Le5
            int r0 = androidx.appcompat.widget.m2.b(r10, r8)     // Catch: java.lang.Throwable -> Le5
            l(r12, r0, r2)     // Catch: java.lang.Throwable -> Le5
            android.graphics.drawable.Drawable r12 = r11.findDrawableByLayerId(r5)     // Catch: java.lang.Throwable -> Le5
            int r0 = androidx.appcompat.widget.m2.b(r10, r8)     // Catch: java.lang.Throwable -> Le5
            l(r12, r0, r2)     // Catch: java.lang.Throwable -> Le5
            android.graphics.drawable.Drawable r11 = r11.findDrawableByLayerId(r4)     // Catch: java.lang.Throwable -> Le5
            int r10 = androidx.appcompat.widget.m2.b(r10, r7)     // Catch: java.lang.Throwable -> Le5
            l(r11, r10, r2)     // Catch: java.lang.Throwable -> Le5
            goto L59
        L96:
            r3 = 2131230814(0x7f08005e, float:1.8077691E38)
            if (r11 == r3) goto Laf
            r3 = 2131230813(0x7f08005d, float:1.807769E38)
            if (r11 == r3) goto Laf
            r3 = 2131230815(0x7f08005f, float:1.8077693E38)
            if (r11 != r3) goto La6
            goto Laf
        La6:
            boolean r10 = n(r10, r11, r1)     // Catch: java.lang.Throwable -> Le5
            if (r10 != 0) goto L59
            if (r12 == 0) goto L59
            goto Ld4
        Laf:
            r11 = r1
            android.graphics.drawable.LayerDrawable r11 = (android.graphics.drawable.LayerDrawable) r11     // Catch: java.lang.Throwable -> Le5
            android.graphics.drawable.Drawable r12 = r11.findDrawableByLayerId(r6)     // Catch: java.lang.Throwable -> Le5
            int r0 = androidx.appcompat.widget.m2.a(r10, r8)     // Catch: java.lang.Throwable -> Le5
            l(r12, r0, r2)     // Catch: java.lang.Throwable -> Le5
            android.graphics.drawable.Drawable r12 = r11.findDrawableByLayerId(r5)     // Catch: java.lang.Throwable -> Le5
            int r0 = androidx.appcompat.widget.m2.b(r10, r7)     // Catch: java.lang.Throwable -> Le5
            l(r12, r0, r2)     // Catch: java.lang.Throwable -> Le5
            android.graphics.drawable.Drawable r11 = r11.findDrawableByLayerId(r4)     // Catch: java.lang.Throwable -> Le5
            int r10 = androidx.appcompat.widget.m2.b(r10, r7)     // Catch: java.lang.Throwable -> Le5
            l(r11, r10, r2)     // Catch: java.lang.Throwable -> Le5
            goto L59
        Ld4:
            r1 = r0
        Ld5:
            if (r1 == 0) goto Ld9
            android.graphics.Rect r10 = androidx.appcompat.widget.y0.f5597a     // Catch: java.lang.Throwable -> Le5
        Ld9:
            monitor-exit(r9)
            return r1
        Ldb:
            r9.f5460e = r2     // Catch: java.lang.Throwable -> Le5
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Le5
            java.lang.String r11 = "This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat."
            r10.<init>(r11)     // Catch: java.lang.Throwable -> Le5
            throw r10     // Catch: java.lang.Throwable -> Le5
        Le5:
            r10 = move-exception
            monitor-exit(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.h0.i(android.content.Context, int, boolean):android.graphics.drawable.Drawable");
    }

    public synchronized ColorStateList k(Context context, int i16) {
        ColorStateList colorStateList;
        t0.o oVar;
        try {
            WeakHashMap weakHashMap = this.f5456a;
            colorStateList = null;
            if (weakHashMap != null && (oVar = (t0.o) weakHashMap.get(context)) != null) {
                colorStateList = (ColorStateList) oVar.e(i16, null);
            }
            if (colorStateList == null) {
                if (i16 == R.drawable.a6) {
                    Object obj = h0.a.f257187a;
                    colorStateList = context.getColorStateList(R.color.bc);
                } else if (i16 == R.drawable.bey) {
                    Object obj2 = h0.a.f257187a;
                    colorStateList = context.getColorStateList(R.color.bf);
                } else if (i16 == R.drawable.ar) {
                    colorStateList = e(context);
                } else if (i16 == R.drawable.a0) {
                    colorStateList = c(context, m2.b(context, R.attr.cl));
                } else if (i16 == R.drawable.x) {
                    colorStateList = c(context, 0);
                } else if (i16 == R.drawable.z) {
                    colorStateList = c(context, m2.b(context, R.attr.cj));
                } else if (i16 == R.drawable.bex || i16 == R.drawable.aq) {
                    Object obj3 = h0.a.f257187a;
                    colorStateList = context.getColorStateList(R.color.be);
                } else if (b(f5451j, i16)) {
                    colorStateList = m2.c(context, R.attr.co);
                } else if (b(f5454m, i16)) {
                    Object obj4 = h0.a.f257187a;
                    colorStateList = context.getColorStateList(R.color.bb);
                } else if (b(f5455n, i16)) {
                    Object obj5 = h0.a.f257187a;
                    colorStateList = context.getColorStateList(R.color.ba);
                } else if (i16 == R.drawable.am) {
                    Object obj6 = h0.a.f257187a;
                    colorStateList = context.getColorStateList(R.color.bd);
                }
                if (colorStateList != null) {
                    if (this.f5456a == null) {
                        this.f5456a = new WeakHashMap();
                    }
                    t0.o oVar2 = (t0.o) this.f5456a.get(context);
                    if (oVar2 == null) {
                        oVar2 = new t0.o();
                        this.f5456a.put(context, oVar2);
                    }
                    oVar2.a(i16, colorStateList);
                }
            }
        } catch (Throwable th6) {
            throw th6;
        }
        return colorStateList;
    }
}
