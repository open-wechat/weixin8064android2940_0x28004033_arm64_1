package pl3;

import android.view.View;

/* loaded from: classes.dex */
public final class s1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f328305d;

    /* renamed from: e */
    public final /* synthetic */ long f328306e;

    /* renamed from: f */
    public final /* synthetic */ u1 f328307f;

    public s1(String str, long j16, u1 u1Var) {
        this.f328305d = str;
        this.f328306e = j16;
        this.f328307f = u1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onClick(android.view.View r13) {
        /*
            r12 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/repairer/ui/uic/RepairerFileMsgDebugUIC$onCreate$2"
            java.lang.String r1 = "android/view/View$OnClickListener"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "(Landroid/view/View;)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r13)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r12
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            sn0.f0 r13 = sn0.g0.U0
            java.lang.String r0 = r12.f328305d
            long r1 = r12.f328306e
            com.tencent.mm.storage.i8 r13 = r13.k(r0, r1)
            com.tencent.mm.vfs.r6 r0 = new com.tencent.mm.vfs.r6
            java.lang.Class<p53.t0> r3 = p53.t0.class
            bv4.m r3 = bv4.n0.c(r3)
            p53.t0 r3 = (p53.t0) r3
            y40.b r3 = (y40.b) r3
            r3.getClass()
            if (r13 == 0) goto L5a
            java.lang.Class<ds.q0> r3 = ds.q0.class
            bv4.m r3 = bv4.n0.c(r3)
            ds.q0 r3 = (ds.q0) r3
            cs.q0 r3 = (cs.q0) r3
            ds.g0 r3 = r3.aa()
            long r4 = r13.getMsgId()
            java.lang.String r13 = r13.V0()
            com.tencent.mm.pluginsdk.model.app.e r3 = (com.tencent.mm.pluginsdk.model.app.e) r3
            com.tencent.mm.pluginsdk.model.app.d r13 = r3.R0(r4, r13)
            if (r13 == 0) goto L57
            java.lang.String r13 = r13.field_fileFullPath
            goto L58
        L57:
            r13 = 0
        L58:
            if (r13 != 0) goto L5c
        L5a:
            java.lang.String r13 = ""
        L5c:
            com.tencent.mm.vfs.z7 r13 = com.tencent.mm.vfs.z7.a(r13)
            r0.<init>(r13)
            android.content.Intent r13 = new android.content.Intent
            pl3.u1 r3 = r12.f328307f
            androidx.appcompat.app.AppCompatActivity r4 = r3.getActivity()
            java.lang.Class<com.tencent.mm.plugin.repairer.ui.RepairerFileListUI> r5 = com.tencent.mm.plugin.repairer.ui.RepairerFileListUI.class
            r13.<init>(r4, r5)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r1)
            java.lang.String r1 = "-Path"
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            java.lang.String r2 = "title"
            r13.putExtra(r2, r1)
            java.lang.String r1 = "dirPath"
            java.lang.String r2 = r0.q()
            r13.putExtra(r1, r2)
            java.lang.String r1 = "fileName"
            java.lang.String r0 = r0.getName()
            r13.putExtra(r1, r0)
            androidx.appcompat.app.AppCompatActivity r0 = r3.getActivity()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r1.add(r13)
            java.util.Collections.reverse(r1)
            java.lang.Object[] r5 = r1.toArray()
            java.lang.String r6 = "com/tencent/mm/plugin/repairer/ui/uic/RepairerFileMsgDebugUIC$onCreate$2"
            java.lang.String r7 = "onClick"
            java.lang.String r8 = "(Landroid/view/View;)V"
            java.lang.String r9 = "Undefined"
            java.lang.String r10 = "startActivity"
            java.lang.String r11 = "(Landroid/content/Intent;)V"
            r4 = r0
            ie0.a.d(r4, r5, r6, r7, r8, r9, r10, r11)
            r13 = 0
            java.lang.Object r13 = r1.get(r13)
            android.content.Intent r13 = (android.content.Intent) r13
            r0.startActivity(r13)
            java.lang.String r5 = "com/tencent/mm/plugin/repairer/ui/uic/RepairerFileMsgDebugUIC$onCreate$2"
            java.lang.String r6 = "onClick"
            java.lang.String r7 = "(Landroid/view/View;)V"
            java.lang.String r8 = "Undefined"
            java.lang.String r9 = "startActivity"
            java.lang.String r10 = "(Landroid/content/Intent;)V"
            r4 = r0
            ie0.a.f(r4, r5, r6, r7, r8, r9, r10)
            java.lang.String r13 = "onClick"
            java.lang.String r0 = "(Landroid/view/View;)V"
            java.lang.String r1 = "com/tencent/mm/plugin/repairer/ui/uic/RepairerFileMsgDebugUIC$onCreate$2"
            java.lang.String r2 = "android/view/View$OnClickListener"
            ie0.a.h(r12, r1, r2, r13, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: pl3.s1.onClick(android.view.View):void");
    }
}
