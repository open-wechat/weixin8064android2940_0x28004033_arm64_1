package com.tencent.mm.plugin.webview.modeltools;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.dialog.t1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public WeakReference f173204a = null;

    public static void b(Context context, String str, String str2, t1 t1Var, t1 t1Var2) {
        if (((context instanceof Activity) && ((Activity) context).isFinishing()) || x8.K0(str)) {
            return;
        }
        if (!str.startsWith("http://") && !str.startsWith("https://")) {
            str = "http://".concat(str);
        }
        r1 r1Var = new r1(context);
        r1Var.g(str2);
        r1Var.n(context.getString(R.string.f45976i4));
        r1Var.j(context.getString(R.string.f46319sg));
        r1Var.l(new d(t1Var, context, str));
        r1Var.i(new c(t1Var2));
        r1Var.o();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(android.app.Activity r18, int r19, int r20, android.content.Intent r21) {
        /*
            Method dump skipped, instructions count: 614
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.modeltools.h.a(android.app.Activity, int, int, android.content.Intent):boolean");
    }

    public void c(Activity activity, String str) {
        if (activity == null || activity.isFinishing() || x8.K0(str)) {
            return;
        }
        if (!str.startsWith("http://") && !str.startsWith("https://")) {
            str = "http://".concat(str);
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        try {
            if (!x8.P0(activity) && !com.tencent.mm.sdk.platformtools.a0.c()) {
                Intent intentA = zj4.r.a(activity, intent, str, true);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(205);
                arrayList.add(intentA);
                Collections.reverse(arrayList);
                ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/webview/modeltools/BrowserChooserHelper", "showAndOpenInBrowser", "(Landroid/app/Activity;Ljava/lang/String;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
            } else if (eo.h.c(29)) {
                PendingIntent.getActivity(activity, 0, intent, eo.g0.a(134217728)).send(activity, 1, null, new b(this), null);
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent);
                Collections.reverse(arrayList2);
                ie0.a.d(activity, arrayList2.toArray(), "com/tencent/mm/plugin/webview/modeltools/BrowserChooserHelper", "showAndOpenInBrowser", "(Landroid/app/Activity;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                activity.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(activity, "com/tencent/mm/plugin/webview/modeltools/BrowserChooserHelper", "showAndOpenInBrowser", "(Landroid/app/Activity;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.BrowserChooserHelper", "open in browser failed : %s", e16.getMessage());
        }
    }
}
