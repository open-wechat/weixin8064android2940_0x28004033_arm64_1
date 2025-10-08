package com.tencent.mm.plugin.appbrand.keylogger;

import android.app.DatePickerDialog;
import android.widget.DatePicker;
import java.util.Calendar;

/* loaded from: classes8.dex */
public class h implements DatePickerDialog.OnDateSetListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ KeyStepAnalyserActivity f79285a;

    public h(KeyStepAnalyserActivity keyStepAnalyserActivity) {
        this.f79285a = keyStepAnalyserActivity;
    }

    @Override // android.app.DatePickerDialog.OnDateSetListener
    public void onDateSet(DatePicker datePicker, int i16, int i17, int i18) {
        Calendar calendar = Calendar.getInstance();
        KeyStepAnalyserActivity keyStepAnalyserActivity = this.f79285a;
        keyStepAnalyserActivity.f79233m = i16;
        keyStepAnalyserActivity.f79234n = i17;
        keyStepAnalyserActivity.f79235o = i18;
        calendar.set(i16, i17, i18);
        keyStepAnalyserActivity.B6(calendar.getTimeInMillis());
    }
}
