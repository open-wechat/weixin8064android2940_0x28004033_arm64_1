package com.tencent.mm.plugin.traceroute.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.i1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class o implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ NetworkDiagnoseReportUI f165356d;

    public o(NetworkDiagnoseReportUI networkDiagnoseReportUI) {
        this.f165356d = networkDiagnoseReportUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/traceroute/ui/NetworkDiagnoseReportUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent("android.intent.action.SEND");
        intent.addFlags(268435456);
        intent.putExtra("android.intent.extra.EMAIL", new String[]{"WeChat_Log@qq.com"});
        String str = NetworkDiagnoseReportUI.f165328m;
        NetworkDiagnoseReportUI networkDiagnoseReportUI = this.f165356d;
        String string = networkDiagnoseReportUI.getString(R.string.i1x);
        z7 z7VarA = z7.a(NetworkDiagnoseReportUI.f165328m);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
            String strSubstring = z7VarA.f199965f;
            int iLastIndexOf = strSubstring.lastIndexOf("/");
            if (iLastIndexOf >= 0) {
                strSubstring = strSubstring.substring(iLastIndexOf + 1);
            }
            if (!x8.K0(strSubstring)) {
                int iIndexOf = strSubstring.indexOf(".");
                StringBuilder sb6 = new StringBuilder();
                sb6.append(string);
                sb6.append("_");
                if (iIndexOf <= 0) {
                    iIndexOf = strSubstring.length();
                }
                sb6.append(strSubstring.substring(0, iIndexOf));
                string = sb6.toString();
            }
        }
        intent.putExtra("android.intent.extra.SUBJECT", string);
        intent.putExtra("android.intent.extra.STREAM", i1.b(networkDiagnoseReportUI.getContext(), new r6(NetworkDiagnoseReportUI.f165328m)));
        intent.setType("text/plain");
        NetworkDiagnoseReportUI networkDiagnoseReportUI2 = this.f165356d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(networkDiagnoseReportUI2, arrayList2.toArray(), "com/tencent/mm/plugin/traceroute/ui/NetworkDiagnoseReportUI$3", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        networkDiagnoseReportUI2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(networkDiagnoseReportUI2, "com/tencent/mm/plugin/traceroute/ui/NetworkDiagnoseReportUI$3", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/traceroute/ui/NetworkDiagnoseReportUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
