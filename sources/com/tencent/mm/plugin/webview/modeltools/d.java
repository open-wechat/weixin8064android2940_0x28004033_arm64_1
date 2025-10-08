package com.tencent.mm.plugin.webview.modeltools;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.t1;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class d implements t1 {

    /* renamed from: a */
    public final /* synthetic */ t1 f173194a;

    /* renamed from: b */
    public final /* synthetic */ Context f173195b;

    /* renamed from: c */
    public final /* synthetic */ String f173196c;

    public d(t1 t1Var, Context context, String str) {
        this.f173194a = t1Var;
        this.f173195b = context;
        this.f173196c = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) throws PendingIntent.CanceledException {
        t1 t1Var = this.f173194a;
        if (t1Var != null) {
            t1Var.a(z16, str);
        }
        Context context = this.f173195b;
        String str2 = this.f173196c;
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str2));
        intent.addFlags(268435456);
        try {
            if (!x8.P0(context) && !com.tencent.mm.sdk.platformtools.a0.c()) {
                Intent intentA = zj4.r.a(context, intent, str2, false);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intentA);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/modeltools/BrowserChooserHelper", "openBrowser", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/webview/modeltools/BrowserChooserHelper", "openBrowser", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else if (eo.h.c(29)) {
                PendingIntent.getActivity(context, 0, intent, eo.g0.a(134217728)).send(context, 1, null, new e(), null);
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent);
                Collections.reverse(arrayList2);
                ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/webview/modeltools/BrowserChooserHelper", "openBrowser", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/webview/modeltools/BrowserChooserHelper", "openBrowser", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.BrowserChooserHelper", "open in browser failed : %s", e16.getMessage());
        }
    }
}
