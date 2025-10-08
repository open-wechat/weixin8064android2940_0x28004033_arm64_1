package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public final class rb implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xb f108079d;

    public rb(xb xbVar) {
        this.f108079d = xbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onGlobalLayout() {
        /*
            r4 = this;
            com.tencent.mm.plugin.finder.live.plugin.xb r0 = r4.f108079d
            com.tencent.mm.view.recyclerview.WxRecyclerView r1 = r0.s1()
            boolean r1 = r1.isShown()
            if (r1 == 0) goto L52
            oh5.g r1 = com.tencent.mm.plugin.finder.live.plugin.xb.B
            oh5.g r1 = com.tencent.mm.plugin.finder.live.plugin.xb.B
            r2 = r1
            oh5.n r2 = (oh5.n) r2
            java.lang.Object r2 = r2.getValue()
            android.graphics.Rect r2 = (android.graphics.Rect) r2
            int r2 = r2.right
            if (r2 <= 0) goto L52
            r2 = r1
            oh5.n r2 = (oh5.n) r2
            java.lang.Object r2 = r2.getValue()
            android.graphics.Rect r2 = (android.graphics.Rect) r2
            int r2 = r2.bottom
            if (r2 <= 0) goto L52
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            com.tencent.mm.view.recyclerview.WxRecyclerView r3 = r0.s1()
            r3.getGlobalVisibleRect(r2)
            com.tencent.mm.view.recyclerview.WxRecyclerView r3 = r0.s1()
            boolean r3 = r3.isShown()
            if (r3 == 0) goto L50
            oh5.n r1 = (oh5.n) r1
            java.lang.Object r1 = r1.getValue()
            android.graphics.Rect r1 = (android.graphics.Rect) r1
            boolean r1 = r2.intersect(r1)
            if (r1 == 0) goto L50
            r1 = 1
            goto L5a
        L50:
            r1 = 0
            goto L5a
        L52:
            com.tencent.mm.view.recyclerview.WxRecyclerView r1 = r0.s1()
            boolean r1 = r1.isShown()
        L5a:
            r0.y1(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.rb.onGlobalLayout():void");
    }
}
