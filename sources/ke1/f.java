package ke1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.picker.AppBrandMultiOptionsPicker;
import com.tencent.mm.plugin.appbrand.widget.picker.YANumberPicker;

/* loaded from: classes12.dex */
public class f implements g0 {

    /* renamed from: a */
    public final /* synthetic */ AppBrandMultiOptionsPicker f288796a;

    public f(AppBrandMultiOptionsPicker appBrandMultiOptionsPicker) {
        this.f288796a = appBrandMultiOptionsPicker;
    }

    public void a(YANumberPicker yANumberPicker, int i16, int i17) {
        AppBrandMultiOptionsPicker appBrandMultiOptionsPicker = this.f288796a;
        if (appBrandMultiOptionsPicker.f86539h != null) {
            int[] iArr = {((Integer) yANumberPicker.getTag(R.id.ym)).intValue(), i17};
            u uVar = appBrandMultiOptionsPicker.f86539h.f288824u;
            if (uVar != null) {
                uVar.a(iArr);
            }
        }
    }
}
