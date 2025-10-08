package com.tencent.mm.ui;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.autogen.events.BackupProcessMgrExitEvent;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class a implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tl.a f185518d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f185519e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AccountExpiredUI f185520f;

    public a(AccountExpiredUI accountExpiredUI, tl.a aVar, Intent intent) {
        this.f185520f = accountExpiredUI;
        this.f185518d = aVar;
        this.f185519e = intent;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        tl.a aVar = this.f185518d;
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(aVar.f365351a);
        AccountExpiredUI accountExpiredUI = this.f185520f;
        if (zK0) {
            AccountExpiredUI accountExpiredUI2 = this.f185520f;
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f185519e);
            Collections.reverse(arrayList);
            ie0.a.d(accountExpiredUI2, arrayList.toArray(), "com/tencent/mm/ui/AccountExpiredUI$1", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            accountExpiredUI2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(accountExpiredUI2, "com/tencent/mm/ui/AccountExpiredUI$1", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            tw4.f.g(accountExpiredUI);
        } else {
            Intent intent = new Intent();
            StringBuilder sb6 = new StringBuilder(aVar.f365351a);
            sb6.append("&wechat_real_lang=" + com.tencent.mm.sdk.platformtools.k2.d());
            intent.putExtra("rawUrl", sb6.toString());
            intent.putExtra("showShare", false);
            intent.putExtra("show_bottom", false);
            intent.putExtra("needRedirect", false);
            intent.putExtra("neverGetA8Key", true);
            intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
            intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
            oq4.l.j(accountExpiredUI, "webview", ".ui.tools.WebViewUI", intent, null);
            tw4.f.g(accountExpiredUI);
        }
        accountExpiredUI.finish();
        BackupProcessMgrExitEvent backupProcessMgrExitEvent = new BackupProcessMgrExitEvent();
        backupProcessMgrExitEvent.f51340g.f213367a = true;
        backupProcessMgrExitEvent.e();
    }
}
