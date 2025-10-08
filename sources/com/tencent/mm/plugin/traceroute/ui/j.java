package com.tencent.mm.plugin.traceroute.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;
import tw4.u7;

/* loaded from: classes.dex */
public class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ NetworkDiagnoseIntroUI f165351d;

    public j(NetworkDiagnoseIntroUI networkDiagnoseIntroUI) {
        this.f165351d = networkDiagnoseIntroUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/traceroute/ui/NetworkDiagnoseIntroUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zF = n8.b().F();
        NetworkDiagnoseIntroUI networkDiagnoseIntroUI = this.f165351d;
        if (!zF) {
            u7.k(networkDiagnoseIntroUI, null);
            ie0.a.h(this, "com/tencent/mm/plugin/traceroute/ui/NetworkDiagnoseIntroUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (n8.e().o() == 0) {
            co.a.makeText(networkDiagnoseIntroUI, networkDiagnoseIntroUI.getString(R.string.wu), 0).show();
            ie0.a.h(this, "com/tencent/mm/plugin/traceroute/ui/NetworkDiagnoseIntroUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Intent intent = new Intent(networkDiagnoseIntroUI, (Class<?>) NetworkDiagnoseUI.class);
        NetworkDiagnoseIntroUI networkDiagnoseIntroUI2 = this.f165351d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(networkDiagnoseIntroUI2, arrayList2.toArray(), "com/tencent/mm/plugin/traceroute/ui/NetworkDiagnoseIntroUI$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        networkDiagnoseIntroUI2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(networkDiagnoseIntroUI2, "com/tencent/mm/plugin/traceroute/ui/NetworkDiagnoseIntroUI$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        networkDiagnoseIntroUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/traceroute/ui/NetworkDiagnoseIntroUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
