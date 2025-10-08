package y62;

import android.content.res.Resources;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.reward.view.MagicRewardView;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.b70;
import wq4.d70;

/* loaded from: classes3.dex */
public final class nh implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ th f431338d;

    public nh(th thVar) {
        this.f431338d = thVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        b70 b70VarJ0;
        d70 d70Var;
        Object next;
        MagicRewardView magicRewardView;
        Editable text;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController$initView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        th thVar = this.f431338d;
        thVar.R3(thVar.B);
        z52.h hVar = thVar.f431790J;
        if (hVar != null && (b70VarJ0 = hVar.J0()) != null && (d70Var = (d70) b70VarJ0.getCustom(1)) != null) {
            EditText editText = thVar.B;
            String string = (editText == null || (text = editText.getText()) == null) ? null : text.toString();
            StringBuilder sb6 = new StringBuilder("edit custom gift text from:");
            String string2 = d70Var.getString(3);
            if (string2 == null) {
                string2 = "";
            }
            sb6.append(string2);
            sb6.append(" to:");
            sb6.append(string);
            String string3 = sb6.toString();
            String str = thVar.f431791m;
            com.tencent.mm.sdk.platformtools.m2.j(str, string3, null);
            if (d70Var.getBoolean(0)) {
                d70Var.set(3, string);
                d70Var.set(5, "");
                d70Var.set(4, Boolean.TRUE);
                thVar.U3("updateEditCustomText");
                Iterator it = thVar.Q3().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (((View) next).getId() == R.id.cpj) {
                            break;
                        }
                    }
                }
                View view2 = (View) next;
                if (view2 != null) {
                    String string4 = d70Var.getString(3);
                    if (string4 == null) {
                        string4 = "";
                    }
                    thVar.V3(view2, null, string4);
                }
                String string5 = d70Var.getString(7);
                if (string5 != null && (magicRewardView = thVar.f431797s) != null) {
                    String string6 = d70Var.getString(3);
                    if (string6 == null) {
                        string6 = "";
                    }
                    magicRewardView.j(string5, string6);
                }
                z52.h hVar2 = thVar.f431790J;
                b70 b70VarJ02 = hVar2 != null ? hVar2.J0() : null;
                boolean zN3 = thVar.N3("", thVar.I, thVar.f431790J);
                boolean zO3 = thVar.O3(thVar.I, thVar.f431790J);
                TextView textView = thVar.f431796r;
                if (textView != null) {
                    textView.setEnabled(zO3);
                }
                StringBuilder sb7 = new StringBuilder("onCustomerEditText, componentChange:");
                sb7.append(zN3);
                sb7.append(",customGiftTextChange:");
                sb7.append(zO3);
                sb7.append(", new customComponentList:");
                sb7.append(thVar.P3(b70VarJ02 != null ? b70VarJ02.getList(0) : null));
                sb7.append(" customText:");
                sb7.append(b70VarJ02 != null ? (d70) b70VarJ02.getCustom(1) : null);
                com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController$initView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
