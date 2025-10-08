package com.tencent.mm.pluginsdk.ui.tools;

import android.os.AsyncTask;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes6.dex */
public class c0 extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppChooserUI f181096a;

    public c0(AppChooserUI appChooserUI) {
        this.f181096a = appChooserUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e A[Catch: NameNotFoundException -> 0x0054, TRY_ENTER, TryCatch #1 {NameNotFoundException -> 0x0054, blocks: (B:5:0x0014, B:7:0x0019, B:9:0x001d, B:10:0x0025, B:15:0x002e, B:17:0x0034, B:18:0x003e, B:20:0x0044), top: B:30:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object doInBackground(java.lang.Object[] r9) {
        /*
            r8 = this;
            com.tencent.mm.pluginsdk.ui.otherway.v[] r9 = (com.tencent.mm.pluginsdk.ui.otherway.v[]) r9
            r0 = 0
            r9 = r9[r0]
            android.graphics.drawable.Drawable r1 = r9.f180593f
            if (r1 != 0) goto L66
            android.content.pm.ResolveInfo r1 = r9.f180591d
            int r2 = com.tencent.mm.pluginsdk.ui.tools.AppChooserUI.f180896y0
            com.tencent.mm.pluginsdk.ui.tools.AppChooserUI r2 = r8.f181096a
            r2.getClass()
            java.lang.String r3 = "MicroMsg.AppChooserUI"
            java.lang.String r4 = r1.resolvePackageName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L54
            r5 = 0
            if (r4 == 0) goto L2e
            int r6 = r1.icon     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L54
            if (r6 == 0) goto L2e
            android.content.pm.PackageManager r6 = r2.f180898e     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L54
            android.content.res.Resources r4 = r6.getResourcesForApplication(r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L54
            int r6 = r1.icon     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L54
            android.graphics.drawable.Drawable r4 = js4.i.h(r4, r6)     // Catch: android.content.res.Resources.NotFoundException -> L2a android.content.pm.PackageManager.NameNotFoundException -> L54
            goto L2b
        L2a:
            r4 = r5
        L2b:
            if (r4 == 0) goto L2e
            goto L64
        L2e:
            int r4 = r1.getIconResource()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L54
            if (r4 == 0) goto L5e
            android.content.pm.PackageManager r6 = r2.f180898e     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L54
            android.content.pm.ActivityInfo r7 = r1.activityInfo     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L54
            java.lang.String r7 = r7.packageName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L54
            android.content.res.Resources r6 = r6.getResourcesForApplication(r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L54
            android.graphics.drawable.Drawable r5 = js4.i.h(r6, r4)     // Catch: android.content.res.Resources.NotFoundException -> L42 android.content.pm.PackageManager.NameNotFoundException -> L54
        L42:
            if (r5 == 0) goto L5e
            java.lang.String r6 = "loadIconForResolveInfo iconRes %d done"
            r7 = 1
            java.lang.Object[] r7 = new java.lang.Object[r7]     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L54
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L54
            r7[r0] = r4     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L54
            com.tencent.mm.sdk.platformtools.m2.j(r3, r6, r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L54
            r4 = r5
            goto L64
        L54:
            r0 = move-exception
            java.lang.String r4 = "Couldn't find resources for package"
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            com.tencent.mm.sdk.platformtools.m2.e(r3, r4, r0)
        L5e:
            android.content.pm.PackageManager r0 = r2.f180898e
            android.graphics.drawable.Drawable r4 = r1.loadIcon(r0)
        L64:
            r9.f180593f = r4
        L66:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.tools.c0.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) {
        AppChooserUI appChooserUI = this.f181096a;
        a0 a0Var = appChooserUI.f180899f;
        if (a0Var != null) {
            a0Var.notifyDataSetChanged();
        }
        WxRecyclerAdapter wxRecyclerAdapter = appChooserUI.f180902i;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.notifyDataSetChanged();
        }
    }
}
