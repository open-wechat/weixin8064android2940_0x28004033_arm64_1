package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class qi implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WelcomeActivity f69786d;

    public qi(WelcomeActivity welcomeActivity) {
        this.f69786d = welcomeActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/WelcomeActivity$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zA = oj.A();
        WelcomeActivity welcomeActivity = this.f69786d;
        if (zA || oj.Q()) {
            vz0.y yVar = vz0.z.f387276a;
            Intent intent = new Intent(welcomeActivity, (Class<?>) LoginSelectUI.class);
            intent.putExtra("mobile_input_purpose", 1);
            WelcomeActivity welcomeActivity2 = this.f69786d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(welcomeActivity2, arrayList2.toArray(), "com/tencent/mm/plugin/account/ui/WelcomeActivity$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            welcomeActivity2.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(welcomeActivity2, "com/tencent/mm/plugin/account/ui/WelcomeActivity$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            Intent intent2 = new Intent(welcomeActivity, (Class<?>) MobileInputUI.class);
            intent2.putExtra("mobile_input_purpose", 1);
            WelcomeActivity welcomeActivity3 = this.f69786d;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(intent2);
            Collections.reverse(arrayList3);
            ie0.a.d(welcomeActivity3, arrayList3.toArray(), "com/tencent/mm/plugin/account/ui/WelcomeActivity$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            welcomeActivity3.startActivity((Intent) arrayList3.get(0));
            ie0.a.f(welcomeActivity3, "com/tencent/mm/plugin/account/ui/WelcomeActivity$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/WelcomeActivity$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
