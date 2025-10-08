package com.tencent.mm.ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class wb implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f197829d;

    /* renamed from: e */
    public final /* synthetic */ Activity f197830e;

    /* renamed from: f */
    public final /* synthetic */ Intent f197831f;

    public wb(String str, Activity activity, Intent intent) {
        this.f197829d = str;
        this.f197830e = activity;
        this.f197831f = intent;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(322L, 23L, 1L, true);
        String str = this.f197829d;
        g0Var.c(11098, 4023, String.format("%b|%s", Boolean.valueOf(com.tencent.mm.sdk.platformtools.x8.K0(str)), str));
        rg0.m.o();
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str);
        Activity activity = this.f197830e;
        if (zK0) {
            Activity activity2 = this.f197830e;
            ArrayList arrayList = new ArrayList();
            Intent intent = this.f197831f;
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activity2, arrayList.toArray(), "com/tencent/mm/ui/MMErrorProcessor$3", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity2, "com/tencent/mm/ui/MMErrorProcessor$3", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            tw4.f.a(activity, intent);
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("rawUrl", str);
        intent2.putExtra("showShare", false);
        intent2.putExtra("show_bottom", false);
        intent2.putExtra("needRedirect", false);
        intent2.putExtra("neverGetA8Key", true);
        intent2.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent2.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        oq4.l.j(activity, "webview", ".ui.tools.WebViewUI", intent2, null);
    }
}
