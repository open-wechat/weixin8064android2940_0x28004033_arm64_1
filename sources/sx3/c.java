package sx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.HashMap;
import rx3.k;

/* loaded from: classes4.dex */
public final class c implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f359496a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f359497b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o3 f359498c;

    public c(k kVar, String str, o3 o3Var) {
        this.f359496a = kVar;
        this.f359497b = str;
        this.f359498c = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.wheelpicker.WheelPickerCaller$handleOpenWheelPicker$1");
        HashMap map = new HashMap();
        map.put("ret", -1);
        this.f359496a.e(this.f359497b, "user canceled", map);
        this.f359498c.z();
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.wheelpicker.WheelPickerCaller$handleOpenWheelPicker$1");
    }
}
