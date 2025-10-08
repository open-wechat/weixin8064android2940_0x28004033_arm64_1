package cl3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.RepairerResetConfigUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import tw4.u7;

/* loaded from: classes.dex */
public final class h4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerResetConfigUI f24839d;

    public h4(RepairerResetConfigUI repairerResetConfigUI) {
        this.f24839d = repairerResetConfigUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        RepairerResetConfigUI repairerResetConfigUI = this.f24839d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerResetConfigUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        try {
            String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d(((MMEditText) repairerResetConfigUI.findViewById(R.id.d5c)).getText().toString());
            ((MMEditText) repairerResetConfigUI.findViewById(R.id.d5f)).setText(strD);
            if (x8.K0(strD)) {
                u7.makeText(repairerResetConfigUI.getContext(), "Config is Empty", 0).show();
            }
        } catch (Exception unused) {
            u7.makeText(repairerResetConfigUI.getContext(), "Error", 0).show();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerResetConfigUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
