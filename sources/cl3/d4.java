package cl3;

import android.view.View;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.RepairerResetConfigUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class d4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerResetConfigUI f24794d;

    public d4(RepairerResetConfigUI repairerResetConfigUI) {
        this.f24794d = repairerResetConfigUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerResetConfigUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RepairerResetConfigUI repairerResetConfigUI = this.f24794d;
        String string = ((EditText) repairerResetConfigUI.findViewById(R.id.imw)).getText().toString();
        EditText editText = (EditText) repairerResetConfigUI.findViewById(R.id.imz);
        try {
            Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.valueOf(string), null);
            if (objM != null) {
                editText.setText(objM.toString());
            }
        } catch (Throwable unused) {
        }
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerResetConfigUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
