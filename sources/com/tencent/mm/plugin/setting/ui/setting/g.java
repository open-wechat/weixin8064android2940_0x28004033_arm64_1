package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import com.tencent.mm.R;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes7.dex */
public final class g implements tt.y {

    /* renamed from: a, reason: collision with root package name */
    public static final g f151584a;

    /* renamed from: b, reason: collision with root package name */
    public static final int f151585b;

    /* renamed from: c, reason: collision with root package name */
    public static volatile boolean f151586c;

    /* renamed from: d, reason: collision with root package name */
    public static volatile tt.d0 f151587d;

    /* renamed from: e, reason: collision with root package name */
    public static final Set f151588e;

    /* renamed from: f, reason: collision with root package name */
    public static final tt.z f151589f;

    static {
        g gVar = new g();
        f151584a = gVar;
        f151585b = com.tencent.mm.sdk.platformtools.a3.a(R.color.f35342m);
        f151588e = Collections.newSetFromMap(new WeakHashMap());
        bv4.m mVarC = bv4.n0.c(tt.z.class);
        ut.o1 o1Var = (ut.o1) ((tt.z) mVarC);
        synchronized (o1Var) {
            o1Var.f375511e.add(gVar);
        }
        kotlin.jvm.internal.o.f(mVarC, "also(...)");
        f151589f = (tt.z) mVarC;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0029  */
    @Override // tt.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(tt.d0 r6) {
        /*
            r5 = this;
            tt.d0 r0 = com.tencent.mm.plugin.setting.ui.setting.g.f151587d
            r1 = 0
            if (r0 == 0) goto L8
            tt.f0 r0 = r0.f366882c
            goto L9
        L8:
            r0 = r1
        L9:
            tt.f0 r2 = tt.f0.f366892i
            r3 = 1
            r4 = 0
            if (r0 != r2) goto L17
            if (r6 == 0) goto L14
            tt.f0 r0 = r6.f366882c
            goto L15
        L14:
            r0 = r1
        L15:
            if (r0 == r2) goto L29
        L17:
            tt.d0 r0 = com.tencent.mm.plugin.setting.ui.setting.g.f151587d
            if (r0 == 0) goto L1e
            tt.f0 r0 = r0.f366882c
            goto L1f
        L1e:
            r0 = r1
        L1f:
            tt.f0 r2 = tt.f0.f366894n
            if (r0 != r2) goto L2b
            if (r6 == 0) goto L27
            tt.f0 r1 = r6.f366882c
        L27:
            if (r1 != r2) goto L2b
        L29:
            r0 = r3
            goto L2c
        L2b:
            r0 = r4
        L2c:
            if (r6 == 0) goto L40
            com.tencent.mm.plugin.setting.ui.setting.g.f151587d = r6
            tt.f0 r1 = r6.f366882c
            tt.f0 r2 = tt.f0.f366890g
            if (r1 != r2) goto L38
            com.tencent.mm.plugin.setting.ui.setting.g.f151586c = r3
        L38:
            tt.f0 r1 = r6.f366882c
            tt.f0 r2 = tt.f0.f366889f
            if (r1 != r2) goto L40
            com.tencent.mm.plugin.setting.ui.setting.g.f151586c = r4
        L40:
            com.tencent.mm.plugin.setting.ui.setting.f r1 = new com.tencent.mm.plugin.setting.ui.setting.f
            r1.<init>(r0, r6)
            ue.e.e(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.g.a(tt.d0):void");
    }

    public final boolean b(b bVar) {
        tt.d0 d0Var = f151587d;
        com.tencent.mm.sdk.platformtools.m2.j("MainTabSettings", "[notifyStatusUpdate] info=" + d0Var, null);
        tt.f0 f0Var = d0Var != null ? d0Var.f366882c : null;
        switch (f0Var == null ? -1 : c.f151433a[f0Var.ordinal()]) {
            case -1:
            case 6:
                bVar.a(null);
                bVar.b(null, null);
                return false;
            case 0:
            default:
                return true;
            case 1:
            case 2:
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                oh5.l lVar = d0Var.f366882c == tt.f0.f366891h ? new oh5.l(Integer.valueOf(R.raw.spinner_16_outer_holo), Integer.valueOf(context.getColor(R.color.adg))) : new oh5.l(Integer.valueOf(R.raw.spinner_green_16_outer_holo), Integer.valueOf(f151585b));
                int iIntValue = ((Number) lVar.f319907d).intValue();
                int iIntValue2 = ((Number) lVar.f319908e).intValue();
                Drawable drawable = context.getDrawable(iIntValue);
                bVar.a(drawable != null ? new xp3.b(drawable, 0.0f, 360.0f, 0L, 8, null) : null);
                bVar.b(d0Var.f366883d, Integer.valueOf(iIntValue2));
                return true;
            case 3:
                Drawable drawable2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getDrawable(R.raw.spinner_green_16_outer_holo);
                bVar.a(drawable2 != null ? new xp3.b(drawable2, 0.0f, 360.0f, 0L, 8, null) : null);
                boolean z16 = ((ut.o1) f151589f).f375512f;
                int i16 = f151585b;
                if (z16) {
                    bVar.b(d0Var.f366883d, Integer.valueOf(i16));
                    return true;
                }
                bVar.b(d0Var.f366883d + ' ' + d0Var.f366884e + '%', Integer.valueOf(i16));
                return true;
            case 4:
                Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                Drawable drawable3 = context2.getDrawable(R.raw.spinner_16_outer_holo);
                bVar = drawable3 != null ? new xp3.b(drawable3, 0.0f, 360.0f, 0L, 8, null) : null;
                int color = context2.getColor(R.color.adg);
                bVar.a(bVar);
                if (((ut.o1) f151589f).f375512f) {
                    bVar.b(d0Var.f366883d, Integer.valueOf(color));
                    return true;
                }
                bVar.b(d0Var.f366883d + ' ' + d0Var.f366884e + '%', Integer.valueOf(color));
                return true;
            case 5:
                Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                Drawable drawable4 = context3.getDrawable(R.raw.exclamation_mark_circle_regular);
                if (drawable4 != null) {
                    drawable4.mutate();
                    drawable4.setColorFilter(new PorterDuffColorFilter(context3.getColor(R.color.Red_100), PorterDuff.Mode.SRC_ATOP));
                    bVar = drawable4;
                }
                bVar.a(bVar);
                bVar.b(d0Var.f366883d, Integer.valueOf(context3.getColor(R.color.adg)));
                return true;
        }
    }

    public final boolean c(b statusProvider) {
        boolean zB;
        kotlin.jvm.internal.o.g(statusProvider, "statusProvider");
        Set statusProviders = f151588e;
        kotlin.jvm.internal.o.f(statusProviders, "statusProviders");
        synchronized (statusProviders) {
            statusProviders.add(statusProvider);
            zB = f151584a.b(statusProvider);
        }
        return zB;
    }

    public final void d(b statusProvider) {
        kotlin.jvm.internal.o.g(statusProvider, "statusProvider");
        Set statusProviders = f151588e;
        kotlin.jvm.internal.o.f(statusProviders, "statusProviders");
        synchronized (statusProviders) {
            statusProviders.remove(statusProvider);
        }
    }
}
