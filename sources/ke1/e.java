package ke1;

import com.tencent.mm.plugin.appbrand.widget.picker.AppBrandDatePickerV2;
import java.util.Calendar;
import java.util.Date;

/* loaded from: classes14.dex */
public class e implements wy0.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandDatePickerV2 f288794a;

    public e(AppBrandDatePickerV2 appBrandDatePickerV2) {
        this.f288794a = appBrandDatePickerV2;
    }

    @Override // wy0.f
    public void a(Date date) {
        AppBrandDatePickerV2 appBrandDatePickerV2 = this.f288794a;
        appBrandDatePickerV2.getClass();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        appBrandDatePickerV2.f86530i = calendar.get(1);
        appBrandDatePickerV2.f86531m = calendar.get(2) + 1;
        appBrandDatePickerV2.f86532n = calendar.get(5);
    }
}
