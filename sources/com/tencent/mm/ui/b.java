package com.tencent.mm.ui;

import android.content.DialogInterface;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class b implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f185606d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AccountExpiredUI f185607e;

    public b(AccountExpiredUI accountExpiredUI, Intent intent) {
        this.f185607e = accountExpiredUI;
        this.f185606d = intent;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        AccountExpiredUI accountExpiredUI = this.f185607e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f185606d);
        Collections.reverse(arrayList);
        ie0.a.d(accountExpiredUI, arrayList.toArray(), "com/tencent/mm/ui/AccountExpiredUI$2", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        accountExpiredUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(accountExpiredUI, "com/tencent/mm/ui/AccountExpiredUI$2", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        AccountExpiredUI accountExpiredUI2 = this.f185607e;
        tw4.f.g(accountExpiredUI2);
        accountExpiredUI2.finish();
    }
}
