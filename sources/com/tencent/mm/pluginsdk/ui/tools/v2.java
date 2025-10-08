package com.tencent.mm.pluginsdk.ui.tools;

import android.widget.AbsListView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class v2 implements AbsListView.OnScrollListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FileSelectorUI f181470d;

    public v2(FileSelectorUI fileSelectorUI) {
        this.f181470d = fileSelectorUI;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int i16, int i17, int i18) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI$onCreate$5", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        kotlin.jvm.internal.o.g(view, "view");
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI$onCreate$5", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0070  */
    @Override // android.widget.AbsListView.OnScrollListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onScrollStateChanged(android.widget.AbsListView r10, int r11) {
        /*
            r9 = this;
            java.lang.String r0 = "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI$onCreate$5"
            java.lang.String r1 = "android/widget/AbsListView$OnScrollListener"
            java.lang.String r2 = "onScrollStateChanged"
            java.lang.String r3 = "(Landroid/widget/AbsListView;I)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r10)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r11)
            r4.add(r5)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r9
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            java.lang.String r0 = "view"
            kotlin.jvm.internal.o.g(r10, r0)
            com.tencent.mm.pluginsdk.ui.tools.FileSelectorUI r10 = r9.f181470d
            boolean r0 = r10.f180939q
            java.lang.String r1 = "(Landroid/widget/AbsListView;I)V"
            java.lang.String r2 = "onScrollStateChanged"
            java.lang.String r3 = "android/widget/AbsListView$OnScrollListener"
            java.lang.String r4 = "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI$onCreate$5"
            java.lang.String r5 = "MicroMsg.FileSelectorUI"
            r6 = 0
            if (r0 == 0) goto L42
            java.lang.String r10 = "search mode, not load data"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r10, r6)
            ie0.a.h(r9, r4, r3, r2, r1)
            return
        L42:
            if (r11 != 0) goto Lc4
            android.widget.ListView r11 = r10.f180932g
            java.lang.String r0 = "listView"
            if (r11 == 0) goto Lc0
            int r7 = r11.getChildCount()
            r8 = 1
            int r7 = r7 - r8
            android.view.View r11 = r11.getChildAt(r7)
            if (r11 != 0) goto L57
            goto L70
        L57:
            android.widget.ListView r11 = r10.f180932g
            if (r11 == 0) goto Lbc
            int r11 = r11.getLastVisiblePosition()
            android.widget.ListView r7 = r10.f180932g
            if (r7 == 0) goto Lb8
            android.widget.ListAdapter r0 = r7.getAdapter()
            int r0 = r0.getCount()
            int r0 = r0 - r8
            if (r11 != r0) goto L70
            r11 = r8
            goto L71
        L70:
            r11 = 0
        L71:
            if (r11 == 0) goto Lc4
            java.lang.String r11 = "will load data when it at bottom"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r11, r6)
            com.tencent.mm.pluginsdk.ui.tools.z1 r10 = r10.f180935m
            if (r10 == 0) goto Lb2
            int r11 = r10.f181543n
            if (r11 == r8) goto La0
            r0 = 2
            if (r11 == r0) goto L8e
            r0 = 3
            if (r11 == r0) goto L88
            goto Lc4
        L88:
            com.tencent.mm.pluginsdk.ui.tools.l2 r10 = r10.f181542m
            r10.getClass()
            goto Lc4
        L8e:
            com.tencent.mm.pluginsdk.ui.tools.r1 r10 = r10.f181541i
            r10.getClass()
            rd5.u0 r11 = rd5.t0.f344539d
            com.tencent.mm.pluginsdk.ui.tools.q1 r0 = new com.tencent.mm.pluginsdk.ui.tools.q1
            r0.<init>(r10)
            rd5.t0 r11 = (rd5.t0) r11
            r11.g(r0)
            goto Lc4
        La0:
            com.tencent.mm.pluginsdk.ui.tools.n1 r10 = r10.f181540h
            r10.getClass()
            rd5.u0 r11 = rd5.t0.f344539d
            com.tencent.mm.pluginsdk.ui.tools.l1 r0 = new com.tencent.mm.pluginsdk.ui.tools.l1
            r0.<init>(r10)
            rd5.t0 r11 = (rd5.t0) r11
            r11.g(r0)
            goto Lc4
        Lb2:
            java.lang.String r10 = "adapter"
            kotlin.jvm.internal.o.o(r10)
            throw r6
        Lb8:
            kotlin.jvm.internal.o.o(r0)
            throw r6
        Lbc:
            kotlin.jvm.internal.o.o(r0)
            throw r6
        Lc0:
            kotlin.jvm.internal.o.o(r0)
            throw r6
        Lc4:
            ie0.a.h(r9, r4, r3, r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.tools.v2.onScrollStateChanged(android.widget.AbsListView, int):void");
    }
}
