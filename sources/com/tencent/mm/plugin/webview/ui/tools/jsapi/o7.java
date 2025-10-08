package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class o7 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q7 f175205d;

    public o7(q7 q7Var) {
        this.f175205d = q7Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        q7 q7Var = this.f175205d;
        Context context = q7Var.f175233e.f175432d;
        Intent intent = new Intent("android.settings.NFC_SETTINGS");
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/jsapi/MsgHandler$91$1", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/jsapi/MsgHandler$91$1", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        q7Var.f175233e.j5(q7Var.f175232d, "nfcCheckState:nfc_off", null);
    }
}
