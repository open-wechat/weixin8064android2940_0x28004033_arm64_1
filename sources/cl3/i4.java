package cl3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.RepairerResetConfigUI;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import tw4.u7;

/* loaded from: classes.dex */
public final class i4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerResetConfigUI f24851d;

    public i4(RepairerResetConfigUI repairerResetConfigUI) {
        this.f24851d = repairerResetConfigUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws NumberFormatException {
        RepairerResetConfigUI repairerResetConfigUI = this.f24851d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerResetConfigUI$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        try {
            String string = ((MMEditText) repairerResetConfigUI.findViewById(R.id.jmf)).getText().toString();
            String string2 = ((MMEditText) repairerResetConfigUI.findViewById(R.id.jmh)).getText().toString();
            int i16 = Integer.parseInt(((MMEditText) repairerResetConfigUI.findViewById(R.id.jmi)).getText().toString());
            if (i16 == 1) {
                com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putInt(string, Integer.parseInt(string2));
            } else if (i16 == 2) {
                com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putLong(string, Long.parseLong(string2));
            } else if (i16 == 3) {
                com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putString(string, string2);
            } else if (i16 == 4) {
                com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putBoolean(string, Boolean.parseBoolean(string2));
            } else if (i16 == 5) {
                com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putFloat(string, Float.parseFloat(string2));
            }
            u7.makeText(repairerResetConfigUI.getContext(), repairerResetConfigUI.getString(R.string.f46451w9), 0).show();
        } catch (Exception unused) {
            u7.makeText(repairerResetConfigUI.getContext(), repairerResetConfigUI.getString(R.string.f46450w8), 0).show();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerResetConfigUI$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
