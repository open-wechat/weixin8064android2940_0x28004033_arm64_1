package fl3;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerAccessibilityDemoUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class z implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerAccessibilityDemoUI f231535d;

    public z(RepairerAccessibilityDemoUI repairerAccessibilityDemoUI) {
        this.f231535d = repairerAccessibilityDemoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerAccessibilityDemoUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextView textView = (TextView) this.f231535d.findViewById(R.id.ly5);
        textView.setText("I am warning!");
        view.postDelayed(new y(textView), 3000L);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerAccessibilityDemoUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
