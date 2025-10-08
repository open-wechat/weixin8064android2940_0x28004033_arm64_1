package vz3;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class a implements au3.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f387538a;

    public a(c cVar) {
        this.f387538a = cVar;
    }

    @Override // au3.l
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness$1");
        Bundle bundle = new Bundle();
        bundle.putBoolean("ad_no_click_anim", false);
        this.f387538a.r(bundle);
        SnsMethodCalculate.markEndTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness$1");
    }

    @Override // au3.l
    public View b() {
        SnsMethodCalculate.markStartTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness$1");
        View view = this.f387538a.f387543f.f386235z;
        SnsMethodCalculate.markEndTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.BaseFullCardAdBusiness$1");
        return view;
    }
}
