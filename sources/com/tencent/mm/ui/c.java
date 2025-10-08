package com.tencent.mm.ui;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.autogen.events.BackupProcessMgrExitEvent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class c implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f186443d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AccountExpiredUI f186444e;

    public c(AccountExpiredUI accountExpiredUI, Intent intent) {
        this.f186444e = accountExpiredUI;
        this.f186443d = intent;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        AccountExpiredUI accountExpiredUI = this.f186444e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f186443d);
        Collections.reverse(arrayList);
        ie0.a.d(accountExpiredUI, arrayList.toArray(), "com/tencent/mm/ui/AccountExpiredUI$3", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        accountExpiredUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(accountExpiredUI, "com/tencent/mm/ui/AccountExpiredUI$3", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        AccountExpiredUI accountExpiredUI2 = this.f186444e;
        tw4.f.g(accountExpiredUI2);
        accountExpiredUI2.finish();
        BackupProcessMgrExitEvent backupProcessMgrExitEvent = new BackupProcessMgrExitEvent();
        backupProcessMgrExitEvent.f51340g.f213367a = true;
        backupProcessMgrExitEvent.e();
    }
}
