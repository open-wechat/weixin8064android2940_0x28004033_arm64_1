package com.tencent.mm.ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class vb implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ Intent f197767d;

    /* renamed from: e */
    public final /* synthetic */ Activity f197768e;

    public vb(Intent intent, Activity activity) {
        this.f197767d = intent;
        this.f197768e = activity;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 39L, 1L, true);
        Intent intent = this.f197767d;
        if (intent != null) {
            Activity activity = this.f197768e;
            activity.finish();
            Activity activity2 = this.f197768e;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activity2, arrayList.toArray(), "com/tencent/mm/ui/MMErrorProcessor$10", "onCancel", "(Landroid/content/DialogInterface;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity2, "com/tencent/mm/ui/MMErrorProcessor$10", "onCancel", "(Landroid/content/DialogInterface;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            tw4.f.a(activity, intent);
        }
    }
}
