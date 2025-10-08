package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class c6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f174916d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f174917e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f174918f;

    public c6(y0 y0Var, String str, gj4.y2 y2Var) {
        this.f174918f = y0Var;
        this.f174916d = str;
        this.f174917e = y2Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + this.f174916d));
        intent.addFlags(268435456);
        boolean z16 = false;
        try {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/jsapi/MsgHandler$6", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/jsapi/MsgHandler$6", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10112, "1");
            dialogInterface.dismiss();
            z16 = true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e16, "", new Object[0]);
        }
        gj4.y2 y2Var = this.f174917e;
        y0 y0Var = this.f174918f;
        if (z16) {
            y0Var.j5(y2Var, "makePhoneCall:succ", null);
        } else {
            y0Var.j5(y2Var, "makePhoneCall:fail", null);
        }
    }
}
