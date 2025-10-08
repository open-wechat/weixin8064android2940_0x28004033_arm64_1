package rh1;

import android.view.View;
import com.tencent.mm.plugin.backup.roambackup.ui.permission.PermissionRequestUI;

/* loaded from: classes7.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PermissionRequestUI f345952d;

    /* renamed from: e */
    public final /* synthetic */ ih1.d f345953e;

    public i(PermissionRequestUI permissionRequestUI, ih1.d dVar) {
        this.f345952d = permissionRequestUI;
        this.f345953e = dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0090  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onClick(android.view.View r15) throws java.lang.ClassNotFoundException {
        /*
            r14 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/backup/roambackup/ui/permission/PermissionRequestUI$onCreate$2"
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
            com.tencent.mm.plugin.backup.roambackup.ui.permission.PermissionRequestUI r15 = r14.f345952d
            java.lang.String r0 = r15.f87365e
            ih1.d r1 = r14.f345953e
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L6d
            java.lang.String r1 = "Device is not initialize, try to get a new device from system"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            kh1.v r1 = kh1.v.f289500a
            java.util.List r1 = r1.b()
            r4 = r1
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L4f
            java.lang.String r1 = "Fail to get device from system"
            com.tencent.mm.sdk.platformtools.m2.s(r0, r1, r2)
            int r0 = com.tencent.mm.ui.widget.dialog.c4.f198366n
            com.tencent.mm.ui.widget.dialog.b4 r0 = new com.tencent.mm.ui.widget.dialog.b4
            r0.<init>(r15)
            r15 = 2131774249(0x7f104b29, float:1.9179909E38)
            r0.d(r15)
            r0.c()
            goto L97
        L4f:
            int r4 = r4.size()
            if (r4 != r3) goto L56
            goto L57
        L56:
            r3 = 0
        L57:
            java.lang.Object r1 = ph5.n0.g0(r1)
            r4 = r1
            ih1.d r4 = (ih1.d) r4
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            java.lang.String r9 = "/"
            r10 = 0
            r11 = 0
            r12 = 111(0x6f, float:1.56E-43)
            r13 = 0
            ih1.d r1 = ih1.d.a(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
        L6d:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Open saf ui and request permission. targetDevice="
            r4.<init>(r5)
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r4, r2)
            mh1.g r0 = mh1.g.f304946a
            android.content.Intent r0 = r0.d(r1)
            kotlin.jvm.internal.o.d(r0)
            r4 = 296(0x128, float:4.15E-43)
            r15.startActivityForResult(r0, r4)
            ph1.k1 r15 = ph1.k1.f327230a
            if (r3 == 0) goto L94
            java.lang.String r2 = r1.b()
        L94:
            r15.a(r2)
        L97:
            java.lang.String r15 = "onClick"
            java.lang.String r0 = "(Landroid/view/View;)V"
            java.lang.String r1 = "com/tencent/mm/plugin/backup/roambackup/ui/permission/PermissionRequestUI$onCreate$2"
            java.lang.String r2 = "android/view/View$OnClickListener"
            ie0.a.h(r14, r1, r2, r15, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rh1.i.onClick(android.view.View):void");
    }
}
