package cl3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.RepairerResetConfigUI;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import tw4.u7;

/* loaded from: classes.dex */
public final class f4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerResetConfigUI f24814d;

    public f4(RepairerResetConfigUI repairerResetConfigUI) {
        this.f24814d = repairerResetConfigUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        RepairerResetConfigUI repairerResetConfigUI = this.f24814d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerResetConfigUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        try {
            String string = ((MMEditText) repairerResetConfigUI.findViewById(R.id.imw)).getText().toString();
            String string2 = ((MMEditText) repairerResetConfigUI.findViewById(R.id.imz)).getText().toString();
            com.tencent.mm.storage.y2 y2VarValueOf = com.tencent.mm.storage.y2.valueOf(string);
            String[] strArr = (String[]) new wk5.t("_").e(string, 0).toArray(new String[0]);
            String str = strArr[strArr.length - 1];
            if (kotlin.jvm.internal.o.b(str, "SYNC")) {
                str = strArr[strArr.length - 2];
            }
            switch (str.hashCode()) {
                case -1838656495:
                    if (str.equals("STRING")) {
                        rg0.j1.u().d().x(y2VarValueOf, string2);
                        break;
                    }
                    throw new RuntimeException();
                case 72655:
                    if (str.equals("INT")) {
                        rg0.j1.u().d().x(y2VarValueOf, Integer.valueOf(Integer.parseInt(string2)));
                        break;
                    }
                    throw new RuntimeException();
                case 2342524:
                    if (str.equals("LONG")) {
                        rg0.j1.u().d().x(y2VarValueOf, Long.valueOf(Long.parseLong(string2)));
                        break;
                    }
                    throw new RuntimeException();
                case 66988604:
                    if (str.equals("FLOAT")) {
                        rg0.j1.u().d().x(y2VarValueOf, Float.valueOf(Float.parseFloat(string2)));
                        break;
                    }
                    throw new RuntimeException();
                case 782694408:
                    if (str.equals("BOOLEAN")) {
                        rg0.j1.u().d().x(y2VarValueOf, Boolean.valueOf(Boolean.parseBoolean(string2)));
                        break;
                    }
                    throw new RuntimeException();
                case 2022338513:
                    if (str.equals("DOUBLE")) {
                        rg0.j1.u().d().x(y2VarValueOf, Double.valueOf(Double.parseDouble(string2)));
                        break;
                    }
                    throw new RuntimeException();
                default:
                    throw new RuntimeException();
            }
            ah0.v.J(null, e4.f24805d);
            u7.makeText(repairerResetConfigUI.getContext(), repairerResetConfigUI.getString(R.string.f46451w9), 0).show();
        } catch (Exception unused) {
            u7.makeText(repairerResetConfigUI.getContext(), repairerResetConfigUI.getString(R.string.f46450w8), 0).show();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerResetConfigUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
