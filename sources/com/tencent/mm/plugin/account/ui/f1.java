package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class f1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f69519d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DisasterUI f69520e;

    public f1(DisasterUI disasterUI, String str) {
        this.f69520e = disasterUI;
        this.f69519d = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/DisasterUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DisasterUI", "summerdiz jump link", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13939, 1);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(this.f69519d));
        DisasterUI disasterUI = this.f69520e;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(disasterUI, arrayList2.toArray(), "com/tencent/mm/plugin/account/ui/DisasterUI$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        disasterUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(disasterUI, "com/tencent/mm/plugin/account/ui/DisasterUI$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/DisasterUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
