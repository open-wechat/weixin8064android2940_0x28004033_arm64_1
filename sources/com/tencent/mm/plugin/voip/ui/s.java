package com.tencent.mm.plugin.voip.ui;

import android.view.View;
import android.widget.EditText;
import android.widget.Spinner;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v f166939d;

    public s(v vVar) {
        this.f166939d = vVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/voip/ui/QosParamDialog$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v vVar = this.f166939d;
        Object value = ((oh5.n) vVar.f166961g).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        int iIntValue = ((Number) vVar.f166968q.get(((Spinner) value).getSelectedItemPosition())).intValue();
        Object value2 = ((oh5.n) vVar.f166962h).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        int iIntValue2 = ((Number) vVar.f166969r.get(((Spinner) value2).getSelectedItemPosition())).intValue();
        Object value3 = ((oh5.n) vVar.f166963i).getValue();
        kotlin.jvm.internal.o.f(value3, "getValue(...)");
        int iO = x8.O(((EditText) value3).getText().toString(), 15);
        Object value4 = ((oh5.n) vVar.f166964m).getValue();
        kotlin.jvm.internal.o.f(value4, "getValue(...)");
        int iO2 = x8.O(((EditText) value4).getText().toString(), 10);
        Object value5 = ((oh5.n) vVar.f166966o).getValue();
        kotlin.jvm.internal.o.f(value5, "getValue(...)");
        int iO3 = x8.O(((EditText) value5).getText().toString(), 15);
        Object value6 = ((oh5.n) vVar.f166967p).getValue();
        kotlin.jvm.internal.o.f(value6, "getValue(...)");
        Object selectedItem = ((Spinner) value6).getSelectedItem();
        kotlin.jvm.internal.o.e(selectedItem, "null cannot be cast to non-null type kotlin.String");
        int iO4 = x8.O((String) selectedItem, 2);
        Object value7 = ((oh5.n) vVar.f166965n).getValue();
        kotlin.jvm.internal.o.f(value7, "getValue(...)");
        vVar.f166958d.invoke(new w(iIntValue, iIntValue2, iO, iO3, iO2, iO4, x8.O(((EditText) value7).getText().toString(), 600)));
        vVar.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/voip/ui/QosParamDialog$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
