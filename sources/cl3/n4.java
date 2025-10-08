package cl3;

import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.RepairerActionEvent;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import dl.vq;
import java.util.ArrayList;
import java.util.List;
import wq4.ad5;

/* loaded from: classes10.dex */
public final class n4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ p4 f24900d;

    public n4(p4 p4Var) {
        this.f24900d = p4Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Editable text;
        String string;
        n nVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerSetValueDialog$initContentView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p4 p4Var = this.f24900d;
        EditText editText = p4Var.f24926m;
        if (editText != null && (text = editText.getText()) != null && (string = text.toString()) != null && (nVar = p4Var.f24925i) != null) {
            pl3.a3 a3Var = (pl3.a3) nVar;
            List list = a3Var.f328156a;
            String str = (String) list.get(list.size() - 1);
            int iHashCode = str.hashCode();
            ad5 ad5Var = a3Var.f328157b;
            switch (iHashCode) {
                case -1808118735:
                    if (str.equals("String")) {
                        v55.c1 c1Var = v55.c1.f378898a;
                        String key = ad5Var.f394669d;
                        kotlin.jvm.internal.o.f(key, "key");
                        c1Var.o(key, string);
                        break;
                    }
                    break;
                case 73679:
                    if (str.equals("Int")) {
                        v55.c1 c1Var2 = v55.c1.f378898a;
                        String key2 = ad5Var.f394669d;
                        kotlin.jvm.internal.o.f(key2, "key");
                        Integer numG = wk5.h0.g(string);
                        c1Var2.o(key2, Integer.valueOf(numG != null ? numG.intValue() : 0));
                        break;
                    }
                    break;
                case 2374300:
                    if (str.equals("Long")) {
                        v55.c1 c1Var3 = v55.c1.f378898a;
                        String key3 = ad5Var.f394669d;
                        kotlin.jvm.internal.o.f(key3, "key");
                        Long lH = wk5.h0.h(string);
                        c1Var3.o(key3, Long.valueOf(lH != null ? lH.longValue() : 0L));
                        break;
                    }
                    break;
                case 67973692:
                    if (str.equals("Float")) {
                        v55.c1 c1Var4 = v55.c1.f378898a;
                        String key4 = ad5Var.f394669d;
                        kotlin.jvm.internal.o.f(key4, "key");
                        Float fE = wk5.g0.e(string);
                        c1Var4.o(key4, Float.valueOf(fE != null ? fE.floatValue() : 0.0f));
                        break;
                    }
                    break;
            }
            ll3.d dVar = a3Var.f328158c;
            ll3.d dVar2 = (ll3.d) dVar.F0();
            dVar2.f298703g = string;
            pl3.d3 d3Var = a3Var.f328159d;
            MvvmList mvvmList = d3Var.f328179d;
            if (mvvmList != null) {
                MvvmList.z(mvvmList, dVar2, false, 2, null);
            }
            RepairerActionEvent repairerActionEvent = new RepairerActionEvent();
            vq vqVar = repairerActionEvent.f52026g;
            vqVar.f214394a = 1;
            vqVar.f214395b = ad5Var.f394669d;
            vqVar.f214396c = string;
            repairerActionEvent.e();
            AppCompatActivity activity = d3Var.getActivity();
            ad5 item = dVar.f298702f;
            kotlin.jvm.internal.o.g(item, "item");
            kotlin.jvm.internal.o.g(activity, "activity");
            if (item.f394673h == 1) {
                com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(activity);
                r1Var.g("\u8bbe\u7f6e\u7248\u672c\u53f7\u9700\u8981\u91cd\u542f\u5fae\u4fe1\u624d\u751f\u6548\uff01");
                r1Var.a(true);
                r1Var.b(new ll3.a(activity));
                r1Var.o();
            }
        }
        p4Var.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerSetValueDialog$initContentView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
