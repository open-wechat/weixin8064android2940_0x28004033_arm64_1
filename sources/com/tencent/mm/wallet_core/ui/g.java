package com.tencent.mm.wallet_core.ui;

import android.app.DatePickerDialog;
import android.widget.DatePicker;
import com.tencent.mm.R;
import java.text.DecimalFormat;

/* loaded from: classes10.dex */
public class g implements DatePickerDialog.OnDateSetListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f200825a;

    public g(h hVar) {
        this.f200825a = hVar;
    }

    @Override // android.app.DatePickerDialog.OnDateSetListener
    public void onDateSet(DatePicker datePicker, int i16, int i17, int i18) {
        h hVar = this.f200825a;
        EditHintView editHintView = hVar.f200830d;
        if (i16 >= editHintView.B || i17 >= editHintView.C) {
            DecimalFormat decimalFormat = new DecimalFormat("00");
            if (nt0.w1.J()) {
                hVar.f200830d.f200731y = decimalFormat.format(i17 + 1) + i16;
            } else {
                hVar.f200830d.f200731y = decimalFormat.format(i16).substring(2) + decimalFormat.format(i17 + 1);
            }
            hVar.f200830d.f200716g.setText(decimalFormat.format(i17 + 1) + decimalFormat.format(i16).substring(2));
        } else {
            tw4.e1.r(editHintView.getContext(), hVar.f200830d.getContext().getString(R.string.kli), null);
        }
        EditHintView editHintView2 = hVar.f200830d;
        editHintView2.f200726t = editHintView2.a();
        hVar.f200830d.getClass();
    }
}
