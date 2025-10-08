package com.tencent.mm.plugin.appbrand.widget.recent;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public abstract class y {
    public static float a(Context context) {
        return is4.a.f(context, R.dimen.me) * c(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int b(android.content.Context r7, float r8) throws android.content.res.Resources.NotFoundException {
        /*
            r0 = 0
            if (r7 != 0) goto L4
            return r0
        L4:
            r1 = 2
            android.util.DisplayMetrics r2 = new android.util.DisplayMetrics     // Catch: java.lang.Exception -> L51
            r2.<init>()     // Catch: java.lang.Exception -> L51
            java.lang.String r3 = "window"
            java.lang.Object r3 = r7.getSystemService(r3)     // Catch: java.lang.Exception -> L51
            android.view.WindowManager r3 = (android.view.WindowManager) r3     // Catch: java.lang.Exception -> L51
            android.view.Display r3 = r3.getDefaultDisplay()     // Catch: java.lang.Exception -> L51
            r3.getMetrics(r2)     // Catch: java.lang.Exception -> L51
            android.content.res.Resources r3 = r7.getResources()     // Catch: java.lang.Exception -> L51
            android.content.res.Configuration r3 = r3.getConfiguration()     // Catch: java.lang.Exception -> L51
            int r3 = r3.orientation     // Catch: java.lang.Exception -> L51
            if (r3 != r1) goto L41
            boolean r3 = com.tencent.mm.ui.oj.u(r7, r0)     // Catch: java.lang.Exception -> L51
            if (r3 == 0) goto L33
            android.graphics.Point r2 = com.tencent.mm.ui.oj.h(r7)     // Catch: java.lang.Exception -> L51
            int r2 = r2.x     // Catch: java.lang.Exception -> L51
            goto L5c
        L33:
            android.content.res.Resources r3 = r7.getResources()     // Catch: java.lang.Exception -> L51
            android.content.res.Configuration r3 = r3.getConfiguration()     // Catch: java.lang.Exception -> L51
            int r3 = r3.screenHeightDp     // Catch: java.lang.Exception -> L51
            float r3 = (float) r3     // Catch: java.lang.Exception -> L51
            float r2 = r2.density     // Catch: java.lang.Exception -> L51
            goto L4e
        L41:
            android.content.res.Resources r3 = r7.getResources()     // Catch: java.lang.Exception -> L51
            android.content.res.Configuration r3 = r3.getConfiguration()     // Catch: java.lang.Exception -> L51
            int r3 = r3.screenWidthDp     // Catch: java.lang.Exception -> L51
            float r3 = (float) r3     // Catch: java.lang.Exception -> L51
            float r2 = r2.density     // Catch: java.lang.Exception -> L51
        L4e:
            float r3 = r3 * r2
            int r2 = (int) r3
            goto L5c
        L51:
            r2 = move-exception
            java.lang.Object[] r3 = new java.lang.Object[r0]
            java.lang.String r4 = "MicroMsg.AppBrandRecentSizeHelper"
            java.lang.String r5 = "getScreenWidth exception"
            com.tencent.mm.sdk.platformtools.m2.n(r4, r2, r5, r3)
            r2 = r0
        L5c:
            r3 = 2131166330(0x7f07047a, float:1.7946902E38)
            int r3 = is4.a.f(r7, r3)
            float r3 = (float) r3
            float r4 = c(r7)
            float r3 = r3 * r4
            int r3 = (int) r3
            float r4 = com.tencent.mm.plugin.appbrand.widget.recent.w.f86794a
            android.content.res.Resources r4 = r7.getResources()
            r5 = 2131166331(0x7f07047b, float:1.7946904E38)
            int r4 = r4.getDimensionPixelOffset(r5)
            float r5 = c(r7)
            is4.a.x(r7)
            r6 = 1065353216(0x3f800000, float:1.0)
            int r6 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r6 == 0) goto Lbd
            float r6 = is4.a.y(r7)
            int r6 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r6 != 0) goto L8d
            goto Lbd
        L8d:
            float r4 = is4.a.w(r7)
            int r4 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r4 == 0) goto Lb2
            float r4 = is4.a.z(r7)
            int r4 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r4 == 0) goto Lb2
            float r4 = is4.a.s(r7)
            int r4 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r4 != 0) goto La6
            goto Lb2
        La6:
            android.content.res.Resources r7 = r7.getResources()
            r4 = 2131165769(0x7f070249, float:1.7945764E38)
            int r4 = r7.getDimensionPixelOffset(r4)
            goto Lbd
        Lb2:
            android.content.res.Resources r7 = r7.getResources()
            r4 = 2131165730(0x7f070222, float:1.7945685E38)
            int r4 = r7.getDimensionPixelOffset(r4)
        Lbd:
            int r7 = r4 * 2
            int r7 = r2 - r7
            int r8 = (int) r8
            int r3 = r3 * r8
            int r7 = r7 - r3
            int r5 = r8 + (-1)
            int r5 = r5 * r1
            int r7 = r7 / r5
            if (r7 <= r4) goto Lce
            int r2 = r2 - r3
            int r8 = r8 * r1
            int r7 = r2 / r8
        Lce:
            if (r7 >= 0) goto Ld1
            goto Ld2
        Ld1:
            r0 = r7
        Ld2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.recent.y.b(android.content.Context, float):int");
    }

    public static float c(Context context) {
        float fQ = is4.a.q(context);
        return (fQ == is4.a.t(context) || fQ == is4.a.u(context) || fQ == is4.a.v(context)) ? is4.a.s(context) : fQ;
    }
}
