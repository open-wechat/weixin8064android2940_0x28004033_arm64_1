package com.tencent.mm.plugin.scanner.ui;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class g4 implements tw4.c1 {

    /* renamed from: a */
    public final /* synthetic */ String f150216a;

    /* renamed from: b */
    public final /* synthetic */ VcardContactUI f150217b;

    public g4(VcardContactUI vcardContactUI, String str) {
        this.f150217b = vcardContactUI;
        this.f150216a = str;
    }

    @Override // tw4.c1
    public void l(int i16) {
        if (i16 != 0) {
            return;
        }
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setFlags(268435456);
        intent.setData(Uri.parse("tel:" + this.f150216a));
        VcardContactUI vcardContactUI = this.f150217b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(vcardContactUI, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/VcardContactUI$1", "onClick", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        vcardContactUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(vcardContactUI, "com/tencent/mm/plugin/scanner/ui/VcardContactUI$1", "onClick", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
