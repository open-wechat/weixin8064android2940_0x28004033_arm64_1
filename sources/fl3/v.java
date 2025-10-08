package fl3;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerAccessibilityDemoUI;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class v implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerAccessibilityDemoUI f231496d;

    public v(RepairerAccessibilityDemoUI repairerAccessibilityDemoUI) {
        this.f231496d = repairerAccessibilityDemoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerAccessibilityDemoUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RepairerAccessibilityDemoUI repairerAccessibilityDemoUI = this.f231496d;
        repairerAccessibilityDemoUI.e++;
        ((TextView) repairerAccessibilityDemoUI.findViewById(R.id.lxz)).setText(String.valueOf(repairerAccessibilityDemoUI.e));
        ((CopyOnWriteArrayList) oq4.l.f321458b).add(new u(((EditText) repairerAccessibilityDemoUI.findViewById(R.id.lxn)).getText().toString()));
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerAccessibilityDemoUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
