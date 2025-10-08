package com.tencent.mm.ui.tools;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public class y8 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f197531d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShowImageUI f197532e;

    public y8(ShowImageUI showImageUI, View view) {
        this.f197532e = showImageUI;
        this.f197531d = view;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0030  */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGlobalLayout() throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            android.view.View r0 = r6.f197531d
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            r0.removeOnGlobalLayoutListener(r6)
            com.tencent.mm.ui.tools.ShowImageUI r0 = r6.f197532e
            int r1 = is4.a.B(r0)
            int r2 = is4.a.k(r0)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4}
            java.lang.String r4 = "MicroMsg.ShowImageUI"
            java.lang.String r5 = "handleHorizontalUI width = %d, height = %d"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r5, r3)
            if (r1 > r2) goto L30
            int r1 = com.tencent.mm.ui.tools.ShowImageUI.f196944u
            boolean r1 = r0.P6(r0)
            if (r1 != 0) goto L3e
        L30:
            r1 = 24
            boolean r1 = eo.h.c(r1)
            if (r1 == 0) goto L42
            boolean r1 = r0.isInMultiWindowMode()
            if (r1 == 0) goto L42
        L3e:
            com.tencent.mm.ui.tools.ShowImageUI.K6(r0)
            goto L64
        L42:
            int r1 = com.tencent.mm.ui.tools.ShowImageUI.f196944u
            r0.getClass()
            r1 = 2131165498(0x7f07013a, float:1.7945215E38)
            int r1 = is4.a.f(r0, r1)
            int r2 = r0.f196949i
            r3 = 1
            if (r2 != r3) goto L64
            android.widget.RelativeLayout r0 = r0.f196956s
            r2 = 2131296476(0x7f0900dc, float:1.821087E38)
            android.view.View r0 = r0.findViewById(r2)
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            if (r0 == 0) goto L64
            r2 = 0
            r0.setPadding(r1, r2, r1, r2)
        L64:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.tools.y8.onGlobalLayout():void");
    }
}
