package nr3;

import android.widget.CheckBox;
import android.widget.CompoundButton;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class q implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CheckBox f313806a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.sns.ad.landingpage.component.comp.i2 f313807b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CheckBox f313808c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f313809d;

    public q(CheckBox checkBox, com.tencent.mm.plugin.sns.ad.landingpage.component.comp.i2 i2Var, CheckBox checkBox2, com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f313806a = checkBox;
        this.f313807b = i2Var;
        this.f313808c = checkBox2;
        this.f313809d = o3Var;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton buttonView, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onCheckedChanged", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$5");
        kotlin.jvm.internal.o.g(buttonView, "buttonView");
        y.a(this.f313806a, this.f313807b, this.f313808c, this.f313809d);
        SnsMethodCalculate.markEndTimeMs("onCheckedChanged", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$5");
    }
}
