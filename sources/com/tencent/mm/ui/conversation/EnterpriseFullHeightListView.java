package com.tencent.mm.ui.conversation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ListView;

/* loaded from: classes4.dex */
public class EnterpriseFullHeightListView extends ListView {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f194425d;

    /* renamed from: e, reason: collision with root package name */
    public View f194426e;

    /* renamed from: f, reason: collision with root package name */
    public int f194427f;

    public EnterpriseFullHeightListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f194425d = true;
        this.f194427f = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x003e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0048 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(int r8, int r9) {
        /*
            r7 = this;
            boolean r8 = r7.f194425d
            if (r8 == 0) goto L5
            return
        L5:
            int r8 = r7.getHeaderViewsCount()
            android.widget.ListAdapter r0 = r7.getAdapter()
            int r0 = r0.getCount()
            android.view.View r1 = r7.f194426e
            if (r1 == 0) goto L17
            int r0 = r0 + (-1)
        L17:
            r1 = 0
            r2 = r1
        L19:
            r3 = 0
            if (r8 >= r0) goto L4b
            int r4 = r7.f194427f
            if (r4 > 0) goto L39
            android.widget.ListAdapter r4 = r7.getAdapter()     // Catch: java.lang.Exception -> L48
            android.view.View r4 = r4.getView(r8, r3, r7)     // Catch: java.lang.Exception -> L48
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r1)     // Catch: java.lang.Exception -> L48
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r1)     // Catch: java.lang.Exception -> L48
            r4.measure(r5, r6)     // Catch: java.lang.Exception -> L48
            int r4 = r4.getMeasuredHeight()     // Catch: java.lang.Exception -> L48
            r7.f194427f = r4     // Catch: java.lang.Exception -> L48
        L39:
            int r4 = r7.f194427f
            int r2 = r2 + r4
            if (r2 <= r9) goto L48
            android.view.View r8 = r7.f194426e
            if (r8 == 0) goto L47
            r7.removeFooterView(r8)
            r7.f194426e = r3
        L47:
            return
        L48:
            int r8 = r8 + 1
            goto L19
        L4b:
            if (r2 >= r9) goto L72
            android.view.View r8 = r7.f194426e
            if (r8 != 0) goto L5c
            android.view.View r8 = new android.view.View
            android.content.Context r0 = r7.getContext()
            r8.<init>(r0)
            r7.f194426e = r8
        L5c:
            android.view.View r8 = r7.f194426e
            r7.removeFooterView(r8)
            android.view.View r8 = r7.f194426e
            android.widget.AbsListView$LayoutParams r0 = new android.widget.AbsListView$LayoutParams
            int r9 = r9 - r2
            r2 = -1
            r0.<init>(r2, r9)
            r8.setLayoutParams(r0)
            android.view.View r8 = r7.f194426e
            r7.addFooterView(r8, r3, r1)
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.EnterpriseFullHeightListView.b(int, int):void");
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        if (this.f194425d) {
            return;
        }
        try {
            b(i16, i17);
        } catch (Exception unused) {
        }
    }

    public EnterpriseFullHeightListView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f194425d = true;
        this.f194427f = 0;
    }
}
