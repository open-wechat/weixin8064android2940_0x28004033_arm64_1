package com.tencent.mm.ui;

import android.view.ViewTreeObserver;

/* loaded from: classes12.dex */
public class r0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f196405d;

    public r0(t0 t0Var) {
        this.f196405d = t0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGlobalLayout() {
        /*
            r11 = this;
            com.tencent.mm.ui.t0 r0 = r11.f196405d
            r0.getClass()
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            android.view.View r2 = r0.f196651d
            r2.getWindowVisibleDisplayFrame(r1)
            boolean r3 = r0.f196649b
            if (r3 == 0) goto L19
            int r3 = r1.bottom
            int r1 = r1.top
            int r3 = r3 - r1
            goto L1b
        L19:
            int r3 = r1.bottom
        L1b:
            int r1 = r0.f196652e
            if (r3 == r1) goto Lab
            android.view.View r1 = r2.getRootView()
            int r1 = r1.getHeight()
            int r4 = r1 - r3
            android.content.Context r5 = r0.f196648a
            boolean r6 = com.tencent.mm.ui.ok.f(r5)
            r7 = 0
            if (r6 == 0) goto L37
            int r5 = com.tencent.mm.ui.ok.e(r5)
            goto L38
        L37:
            r5 = r7
        L38:
            java.lang.String r6 = android.os.Build.BRAND
            boolean r8 = com.tencent.mm.sdk.platformtools.x8.K0(r6)
            r9 = 1
            if (r8 != 0) goto L5d
            java.lang.String r6 = r6.toLowerCase()
            java.lang.String r8 = "huawei"
            boolean r8 = r6.contains(r8)
            if (r8 != 0) goto L55
            java.lang.String r8 = "honor"
            boolean r6 = r6.contains(r8)
            if (r6 == 0) goto L5d
        L55:
            int r6 = android.os.Build.VERSION.SDK_INT
            r8 = 24
            if (r6 != r8) goto L5d
            r6 = r9
            goto L5e
        L5d:
            r6 = r7
        L5e:
            com.tencent.mm.ui.s0 r8 = r0.f196650c
            android.view.ViewGroup$LayoutParams r10 = r0.f196653f
            if (r6 == 0) goto L8e
            int r6 = r1 / 4
            if (r4 <= r6) goto L7e
            int r1 = r1 - r4
            float r4 = (float) r3
            int r5 = r0.f196655h
            float r5 = (float) r5
            float r4 = r4 / r5
            int r5 = r0.f196654g
            float r5 = (float) r5
            float r4 = r4 * r5
            int r4 = (int) r4
            int r1 = r1 + r4
            r10.height = r1
            if (r8 == 0) goto La6
            com.tencent.mm.plugin.sns.ui.cc r8 = (com.tencent.mm.plugin.sns.ui.cc) r8
            r8.a(r9)
            goto La6
        L7e:
            int r1 = r1 - r5
            r10.height = r1
            r0.f196655h = r3
            int r1 = r1 - r3
            r0.f196654g = r1
            if (r8 == 0) goto La6
            com.tencent.mm.plugin.sns.ui.cc r8 = (com.tencent.mm.plugin.sns.ui.cc) r8
            r8.a(r7)
            goto La6
        L8e:
            int r5 = r1 / 4
            if (r4 <= r5) goto L9d
            int r1 = r1 - r4
            r10.height = r1
            if (r8 == 0) goto La6
            com.tencent.mm.plugin.sns.ui.cc r8 = (com.tencent.mm.plugin.sns.ui.cc) r8
            r8.a(r9)
            goto La6
        L9d:
            r10.height = r3
            if (r8 == 0) goto La6
            com.tencent.mm.plugin.sns.ui.cc r8 = (com.tencent.mm.plugin.sns.ui.cc) r8
            r8.a(r7)
        La6:
            r2.requestLayout()
            r0.f196652e = r3
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.r0.onGlobalLayout():void");
    }
}
