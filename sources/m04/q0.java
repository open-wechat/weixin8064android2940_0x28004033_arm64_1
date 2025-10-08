package m04;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class q0 implements w80.e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l1 f301816a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f301817b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f301818c;

    public q0(l1 l1Var, View view, ArrayList arrayList) {
        this.f301816a = l1Var;
        this.f301817b = view;
        this.f301818c = arrayList;
    }

    @Override // w80.e2
    public final void a() {
        SnsMethodCalculate.markStartTimeMs("onFetchedCodeInfo", "com.tencent.mm.plugin.sns.ui.sheet.ImageQRScanKt$fetchCodeInfo$2$1");
        l1 l1Var = this.f301816a;
        if (l1Var.d().i()) {
            SnsMethodCalculate.markStartTimeMs("setShowQbar", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
            l1Var.f301768e = true;
            SnsMethodCalculate.markEndTimeMs("setShowQbar", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
            r0.a(l1Var, this.f301817b, this.f301818c);
            l1Var.m();
        }
        SnsMethodCalculate.markEndTimeMs("onFetchedCodeInfo", "com.tencent.mm.plugin.sns.ui.sheet.ImageQRScanKt$fetchCodeInfo$2$1");
    }
}
