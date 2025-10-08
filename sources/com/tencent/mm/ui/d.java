package com.tencent.mm.ui;

import android.content.DialogInterface;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class d implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f195375d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AccountExpiredUI f195376e;

    public d(AccountExpiredUI accountExpiredUI, Intent intent) {
        this.f195376e = accountExpiredUI;
        this.f195375d = intent;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        AccountExpiredUI accountExpiredUI = this.f195376e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f195375d);
        Collections.reverse(arrayList);
        ie0.a.d(accountExpiredUI, arrayList.toArray(), "com/tencent/mm/ui/AccountExpiredUI$4", "onCancel", "(Landroid/content/DialogInterface;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        accountExpiredUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(accountExpiredUI, "com/tencent/mm/ui/AccountExpiredUI$4", "onCancel", "(Landroid/content/DialogInterface;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        AccountExpiredUI accountExpiredUI2 = this.f195376e;
        tw4.f.g(accountExpiredUI2);
        accountExpiredUI2.finish();
    }
}
