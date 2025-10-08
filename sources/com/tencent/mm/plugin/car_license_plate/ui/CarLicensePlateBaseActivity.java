package com.tencent.mm.plugin.car_license_plate.ui;

import com.tencent.mm.ui.MMActivity;
import kotlin.Metadata;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateBaseActivity;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-car-license-plate_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public abstract class CarLicensePlateBaseActivity extends MMActivity {

    /* renamed from: e */
    public final x0 f89238e = y0.b();

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        x0 x0Var = this.f89238e;
        if (y0.h(x0Var)) {
            y0.e(x0Var, null, 1, null);
        }
        super.onDestroy();
    }
}
