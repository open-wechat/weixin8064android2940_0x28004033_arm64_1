package xf4;

import android.view.View;
import com.tencent.mm.ui.widget.picker.CustomDatePickerNew;
import java.text.ParseException;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class i0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f423071d;

    public i0(s0 s0Var) {
        this.f423071d = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ParseException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/view/WalletComplexDatePicker$initView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s0 s0Var = this.f423071d;
        CustomDatePickerNew customDatePickerNew = s0Var.f423162n;
        if (customDatePickerNew == null) {
            kotlin.jvm.internal.o.o("datePicker");
            throw null;
        }
        int year = customDatePickerNew.getYear();
        CustomDatePickerNew customDatePickerNew2 = s0Var.f423162n;
        if (customDatePickerNew2 == null) {
            kotlin.jvm.internal.o.o("datePicker");
            throw null;
        }
        int month = customDatePickerNew2.getMonth();
        CustomDatePickerNew customDatePickerNew3 = s0Var.f423162n;
        if (customDatePickerNew3 == null) {
            kotlin.jvm.internal.o.o("datePicker");
            throw null;
        }
        s0.a(s0Var, true, year, month, customDatePickerNew3.getDayOfMonth());
        s0Var.e();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/view/WalletComplexDatePicker$initView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
