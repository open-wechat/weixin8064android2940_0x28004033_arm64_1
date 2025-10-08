package ke1;

import android.widget.NumberPicker;
import com.tencent.mm.plugin.appbrand.widget.picker.AppBrandTimePicker;

/* loaded from: classes14.dex */
public class w implements NumberPicker.OnValueChangeListener {

    /* renamed from: a */
    public final /* synthetic */ AppBrandTimePicker f288826a;

    public w(AppBrandTimePicker appBrandTimePicker) {
        this.f288826a = appBrandTimePicker;
    }

    @Override // android.widget.NumberPicker.OnValueChangeListener
    public void onValueChange(NumberPicker numberPicker, int i16, int i17) {
        int i18 = AppBrandTimePicker.f86554m;
        this.f288826a.a();
    }
}
