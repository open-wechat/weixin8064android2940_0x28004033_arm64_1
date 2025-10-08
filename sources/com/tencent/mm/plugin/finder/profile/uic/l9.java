package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;

/* loaded from: classes2.dex */
public final class l9 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ lb f117050d;

    /* renamed from: e */
    public final /* synthetic */ View f117051e;

    public l9(lb lbVar, View view) {
        this.f117050d = lbVar;
        this.f117051e = view;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0070  */
    @Override // androidx.lifecycle.k0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onChanged(java.lang.Object r15) {
        /*
            r14 = this;
            com.tencent.mm.plugin.finder.extension.reddot.j9 r15 = (com.tencent.mm.plugin.finder.extension.reddot.j9) r15
            com.tencent.mm.plugin.finder.extension.reddot.ra r0 = r15.f99559c
            r1 = 0
            if (r0 == 0) goto La
            java.lang.String r0 = r0.field_username
            goto Lb
        La:
            r0 = r1
        Lb:
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L18
            int r0 = r0.length()
            if (r0 != 0) goto L16
            goto L18
        L16:
            r0 = r3
            goto L19
        L18:
            r0 = r2
        L19:
            if (r0 == 0) goto L24
            wq4.kr2 r0 = r15.f99558b
            if (r0 == 0) goto L2e
            java.lang.String r0 = r0.f403391z
            if (r0 != 0) goto L30
            goto L2e
        L24:
            com.tencent.mm.plugin.finder.extension.reddot.ra r0 = r15.f99559c
            if (r0 == 0) goto L2b
            java.lang.String r0 = r0.field_username
            goto L2c
        L2b:
            r0 = r1
        L2c:
            if (r0 != 0) goto L30
        L2e:
            java.lang.String r0 = ""
        L30:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "[initEditLayout] redDotUsername:"
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r5 = ", username:"
            r4.append(r5)
            com.tencent.mm.plugin.finder.profile.uic.lb r5 = r14.f117050d
            java.lang.String r6 = r5.getUsername()
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            java.lang.String r6 = "Finder.FinderProfileHeaderUIC"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r4, r1)
            boolean r1 = r15.f99557a
            if (r1 != r2) goto L57
            r1 = r2
            goto L58
        L57:
            r1 = r3
        L58:
            if (r1 == 0) goto L70
            int r1 = r0.length()
            if (r1 != 0) goto L62
            r1 = r2
            goto L63
        L62:
            r1 = r3
        L63:
            if (r1 != 0) goto L71
            java.lang.String r1 = r5.getUsername()
            boolean r0 = kotlin.jvm.internal.o.b(r0, r1)
            if (r0 == 0) goto L70
            goto L71
        L70:
            r2 = r3
        L71:
            android.view.View r0 = r14.f117051e
            if (r2 == 0) goto L77
            r1 = r3
            goto L79
        L77:
            r1 = 8
        L79:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.lang.ThreadLocal r6 = je0.c.f279565a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r4.add(r1)
            java.util.Collections.reverse(r4)
            java.lang.Object[] r7 = r4.toArray()
            java.lang.String r8 = "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$initEditLayout$1"
            java.lang.String r9 = "onChanged"
            java.lang.String r10 = "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V"
            java.lang.String r11 = "android/view/View_EXEC_"
            java.lang.String r12 = "setVisibility"
            java.lang.String r13 = "(I)V"
            r6 = r0
            ie0.a.d(r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.Object r1 = r4.get(r3)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r0.setVisibility(r1)
            java.lang.String r7 = "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$initEditLayout$1"
            java.lang.String r8 = "onChanged"
            java.lang.String r9 = "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V"
            java.lang.String r10 = "android/view/View_EXEC_"
            java.lang.String r11 = "setVisibility"
            java.lang.String r12 = "(I)V"
            ie0.a.f(r6, r7, r8, r9, r10, r11, r12)
            if (r2 == 0) goto Lcc
            android.view.View r0 = r14.f117051e
            int r1 = r0.getVisibility()
            if (r1 != 0) goto Lcc
            com.tencent.mm.plugin.finder.profile.uic.k9 r1 = new com.tencent.mm.plugin.finder.profile.uic.k9
            r1.<init>(r15, r5)
            s65.a1.h(r0, r1)
        Lcc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.uic.l9.onChanged(java.lang.Object):void");
    }
}
