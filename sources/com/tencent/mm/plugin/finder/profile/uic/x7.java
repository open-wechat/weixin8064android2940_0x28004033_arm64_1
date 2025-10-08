package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;

/* loaded from: classes2.dex */
public final class x7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f117474d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderAuthInfo f117475e;

    public x7(lb lbVar, FinderAuthInfo finderAuthInfo) {
        this.f117474d = lbVar;
        this.f117475e = finderAuthInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onClick(android.view.View r15) throws org.json.JSONException {
        /*
            r14 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleAuthGenerator$3"
            java.lang.String r1 = "android/view/View$OnClickListener"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "(Landroid/view/View;)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r15)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r14
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            fk2.p5 r6 = fk2.p5.f230556a
            com.tencent.mm.plugin.finder.profile.uic.lb r15 = r14.f117474d
            wq4.al2 r7 = r15.getContextObj()
            java.lang.String r8 = "profile_name_banner"
            r9 = 1
            r10 = 0
            r11 = 0
            r12 = 24
            r13 = 0
            fk2.p5.e(r6, r7, r8, r9, r10, r11, r12, r13)
            com.tencent.mm.protocal.protobuf.FinderAuthInfo r0 = r14.f117475e
            com.tencent.mm.protocal.protobuf.FinderContact r1 = r0.getAuthGenerator()
            if (r1 == 0) goto L82
            java.lang.String r2 = r1.getUsername()
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L4b
            int r2 = r2.length()
            if (r2 <= 0) goto L46
            r2 = r3
            goto L47
        L46:
            r2 = r4
        L47:
            if (r2 != r3) goto L4b
            r2 = r3
            goto L4c
        L4b:
            r2 = r4
        L4c:
            if (r2 == 0) goto L57
            int r0 = r0.getVerify_status()
            r2 = 12
            if (r0 == r2) goto L57
            goto L58
        L57:
            r3 = r4
        L58:
            if (r3 == 0) goto L5b
            goto L5c
        L5b:
            r1 = 0
        L5c:
            if (r1 == 0) goto L82
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            java.lang.String r2 = "finder_username"
            java.lang.String r1 = r1.getUsername()
            r0.putExtra(r2, r1)
            androidx.appcompat.app.AppCompatActivity r1 = r15.getActivity()
            np2.c.c(r1, r0)
            java.lang.Class<com.tencent.mm.plugin.finder.assist.j0> r1 = com.tencent.mm.plugin.finder.assist.j0.class
            bv4.m r1 = bv4.n0.c(r1)
            com.tencent.mm.plugin.finder.assist.j0 r1 = (com.tencent.mm.plugin.finder.assist.j0) r1
            androidx.appcompat.app.AppCompatActivity r15 = r15.getActivity()
            r1.pe(r15, r0)
        L82:
            java.lang.String r15 = "onClick"
            java.lang.String r0 = "(Landroid/view/View;)V"
            java.lang.String r1 = "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleAuthGenerator$3"
            java.lang.String r2 = "android/view/View$OnClickListener"
            ie0.a.h(r14, r1, r2, r15, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.uic.x7.onClick(android.view.View):void");
    }
}
