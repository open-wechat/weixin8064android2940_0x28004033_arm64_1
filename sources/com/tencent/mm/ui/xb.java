package com.tencent.mm.ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class xb implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ String f199182d;

    /* renamed from: e */
    public final /* synthetic */ Activity f199183e;

    /* renamed from: f */
    public final /* synthetic */ Intent f199184f;

    public xb(String str, Activity activity, Intent intent) {
        this.f199182d = str;
        this.f199183e = activity;
        this.f199184f = intent;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(322L, 24L, 1L, true);
        String str = this.f199182d;
        g0Var.c(11098, 4024, String.format("%b|%s", Boolean.valueOf(com.tencent.mm.sdk.platformtools.x8.K0(str)), str));
        Activity activity = this.f199183e;
        ArrayList arrayList = new ArrayList();
        Intent intent = this.f199184f;
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/ui/MMErrorProcessor$4", "onCancel", "(Landroid/content/DialogInterface;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/ui/MMErrorProcessor$4", "onCancel", "(Landroid/content/DialogInterface;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        tw4.f.a(this.f199183e, intent);
    }
}
