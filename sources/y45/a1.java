package y45;

import android.app.DatePickerDialog;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.DatePicker;
import android.widget.NumberPicker;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class a1 extends DatePickerDialog {

    /* renamed from: d, reason: collision with root package name */
    public boolean f429768d;

    /* renamed from: e, reason: collision with root package name */
    public final int f429769e;

    public a1(Context context, int i16, DatePickerDialog.OnDateSetListener onDateSetListener, int i17, int i18, int i19, long j16) {
        super(context, i16, onDateSetListener, i17, i18, i19);
        this.f429768d = true;
        this.f429769e = 1;
    }

    public final void b(int i16, int i17, int i18) {
        if (this.f429769e > 1) {
            setTitle(getContext().getString(R.string.fe6, Integer.valueOf(i16), Integer.valueOf(i17 + 1)));
        }
    }

    @Override // android.app.DatePickerDialog, android.widget.DatePicker.OnDateChangedListener
    public void onDateChanged(DatePicker datePicker, int i16, int i17, int i18) {
        super.onDateChanged(datePicker, i16, i17, i18);
        b(i16, i17, i18);
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        if (this.f429768d) {
            NumberPicker numberPickerA = new z0(this).a((ViewGroup) getWindow().getDecorView());
            if (numberPickerA != null && this.f429769e > 1) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(numberPickerA, arrayList.toArray(), "com/tencent/mm/ui/widget/MMDatePickerDialog", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                numberPickerA.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(numberPickerA, "com/tencent/mm/ui/widget/MMDatePickerDialog", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            b(getDatePicker().getYear(), getDatePicker().getMonth(), getDatePicker().getDayOfMonth());
        }
        this.f429768d = false;
    }
}
