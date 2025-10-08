package com.tencent.mm.plugin.choosemsgfile.ui;

import android.view.View;

/* loaded from: classes13.dex */
public class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChooseMsgFileListUI f90237d;

    public d(ChooseMsgFileListUI chooseMsgFileListUI) {
        this.f90237d = chooseMsgFileListUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(android.view.View r8) {
        /*
            r7 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/choosemsgfile/ui/ChooseMsgFileListUI$3"
            java.lang.String r1 = "android/view/View$OnClickListener"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "(Landroid/view/View;)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r8)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r7
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            com.tencent.mm.plugin.choosemsgfile.ui.ChooseMsgFileListUI r8 = r7.f90237d
            go1.b r0 = r8.f90191m
            monitor-enter(r0)
            java.util.Set r1 = r0.f254803d     // Catch: java.lang.Throwable -> L77
            r2 = 1
            if (r1 == 0) goto L2f
            java.util.HashSet r1 = (java.util.HashSet) r1     // Catch: java.lang.Throwable -> L77
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L77
            if (r1 <= 0) goto L2f
            r1 = r2
            goto L30
        L2f:
            r1 = 0
        L30:
            monitor-exit(r0)
            java.lang.String r0 = "(Landroid/view/View;)V"
            java.lang.String r3 = "onClick"
            java.lang.String r4 = "android/view/View$OnClickListener"
            java.lang.String r5 = "com/tencent/mm/plugin/choosemsgfile/ui/ChooseMsgFileListUI$3"
            if (r1 == 0) goto L5c
            com.tencent.mm.ui.widget.dialog.r1 r1 = new com.tencent.mm.ui.widget.dialog.r1
            r1.<init>(r8)
            r6 = 2131758663(0x7f100e47, float:1.9148296E38)
            java.lang.String r8 = r8.getString(r6)
            r1.g(r8)
            r1.a(r2)
            com.tencent.mm.plugin.choosemsgfile.ui.c r8 = new com.tencent.mm.plugin.choosemsgfile.ui.c
            r8.<init>(r7)
            r1.b(r8)
            r1.o()
            ie0.a.h(r7, r5, r4, r3, r0)
            return
        L5c:
            android.content.Intent r1 = new android.content.Intent
            r1.<init>()
            go1.b r2 = r8.f90191m
            java.util.ArrayList r2 = r2.a()
            java.lang.String r6 = "FILEPATHS"
            r1.putParcelableArrayListExtra(r6, r2)
            r2 = -1
            r8.setResult(r2, r1)
            r8.finish()
            ie0.a.h(r7, r5, r4, r3, r0)
            return
        L77:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.choosemsgfile.ui.d.onClick(android.view.View):void");
    }
}
