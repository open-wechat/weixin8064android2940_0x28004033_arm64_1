package nr3;

import android.widget.CheckBox;
import android.widget.CompoundButton;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class p implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CheckBox f313791a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.sns.ad.landingpage.component.comp.i2 f313792b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CheckBox f313793c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f313794d;

    public p(CheckBox checkBox, com.tencent.mm.plugin.sns.ad.landingpage.component.comp.i2 i2Var, CheckBox checkBox2, com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f313791a = checkBox;
        this.f313792b = i2Var;
        this.f313793c = checkBox2;
        this.f313794d = o3Var;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton buttonView, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onCheckedChanged", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$4");
        kotlin.jvm.internal.o.g(buttonView, "buttonView");
        y.a(this.f313791a, this.f313792b, this.f313793c, this.f313794d);
        SnsMethodCalculate.markEndTimeMs("onCheckedChanged", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$4");
    }
}
