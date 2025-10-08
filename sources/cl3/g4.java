package cl3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.RepairerResetConfigUI;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import tw4.u7;

/* loaded from: classes.dex */
public final class g4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerResetConfigUI f24826d;

    public g4(RepairerResetConfigUI repairerResetConfigUI) {
        this.f24826d = repairerResetConfigUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        RepairerResetConfigUI repairerResetConfigUI = this.f24826d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerResetConfigUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        try {
            ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().g(((MMEditText) repairerResetConfigUI.findViewById(R.id.d5c)).getText().toString(), ((MMEditText) repairerResetConfigUI.findViewById(R.id.d5f)).getText().toString());
            u7.makeText(repairerResetConfigUI.getContext(), repairerResetConfigUI.getString(R.string.f46451w9), 0).show();
        } catch (Exception unused) {
            u7.makeText(repairerResetConfigUI.getContext(), repairerResetConfigUI.getString(R.string.f46450w8), 0).show();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerResetConfigUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
