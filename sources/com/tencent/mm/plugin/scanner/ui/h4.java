package com.tencent.mm.plugin.scanner.ui;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class h4 implements tw4.c1 {

    /* renamed from: a */
    public final /* synthetic */ String f150225a;

    /* renamed from: b */
    public final /* synthetic */ VcardContactUI f150226b;

    public h4(VcardContactUI vcardContactUI, String str) {
        this.f150226b = vcardContactUI;
        this.f150225a = str;
    }

    @Override // tw4.c1
    public void l(int i16) {
        String str = this.f150225a;
        if (i16 == 0) {
            Intent intent = new Intent();
            intent.putExtra("composeType", 4);
            intent.putExtra("toList", new String[]{str + " " + str});
            oq4.l.j(this.f150226b, "qqmail", ".ui.ComposeUI", intent, null);
            return;
        }
        if (i16 != 1) {
            return;
        }
        Intent intent2 = new Intent("android.intent.action.SEND");
        intent2.setType("text/plain");
        intent2.putExtra("android.intent.extra.EMAIL", new String[]{str});
        VcardContactUI vcardContactUI = this.f150226b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.d(vcardContactUI, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/VcardContactUI$2", "onClick", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        vcardContactUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(vcardContactUI, "com/tencent/mm/plugin/scanner/ui/VcardContactUI$2", "onClick", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
