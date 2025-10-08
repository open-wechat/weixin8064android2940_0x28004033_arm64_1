package fl3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerDBSelectDemoUI;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class q0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerDBSelectDemoUI f231459d;

    public q0(RepairerDBSelectDemoUI repairerDBSelectDemoUI) {
        this.f231459d = repairerDBSelectDemoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerDBSelectDemoUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RepairerDBSelectDemoUI repairerDBSelectDemoUI = this.f231459d;
        repairerDBSelectDemoUI.getClass();
        if (com.tencent.mm.sdk.platformtools.a3.q() && (string = ((MMEditText) repairerDBSelectDemoUI.findViewById(R.id.h7y)).getText().toString()) != null && string.length() > 0) {
            rg0.j1.e().j(new o0(string, repairerDBSelectDemoUI));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerDBSelectDemoUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
