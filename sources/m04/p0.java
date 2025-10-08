package m04;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class p0 implements w80.e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l1 f301810a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f301811b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f301812c;

    public p0(l1 l1Var, View view, ArrayList arrayList) {
        this.f301810a = l1Var;
        this.f301811b = view;
        this.f301812c = arrayList;
    }

    @Override // w80.e2
    public final void a() {
        SnsMethodCalculate.markStartTimeMs("onFetchedCodeInfo", "com.tencent.mm.plugin.sns.ui.sheet.ImageQRScanKt$fetchCodeInfo$1");
        l1 l1Var = this.f301810a;
        if (l1Var.d().i()) {
            SnsMethodCalculate.markStartTimeMs("setShowQbar", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
            l1Var.f301768e = true;
            SnsMethodCalculate.markEndTimeMs("setShowQbar", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
            r0.a(l1Var, this.f301811b, this.f301812c);
            l1Var.m();
        }
        SnsMethodCalculate.markEndTimeMs("onFetchedCodeInfo", "com.tencent.mm.plugin.sns.ui.sheet.ImageQRScanKt$fetchCodeInfo$1");
    }
}
