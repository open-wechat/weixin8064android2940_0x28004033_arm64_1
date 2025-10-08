package ke1;

import com.tencent.mm.plugin.appbrand.widget.picker.AppBrandTimePickerV2;
import java.util.Date;

/* loaded from: classes14.dex */
public class y implements wy0.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandTimePickerV2 f288827a;

    public y(AppBrandTimePickerV2 appBrandTimePickerV2) {
        this.f288827a = appBrandTimePickerV2;
    }

    @Override // wy0.f
    public void a(Date date) {
        this.f288827a.getTimeString(date);
    }
}
