package ry3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class t implements xv3.e {

    /* renamed from: a */
    public final /* synthetic */ u f350776a;

    public t(u uVar) {
        this.f350776a = uVar;
    }

    @Override // xv3.e
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onShake", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem$4");
        View view = this.f350776a.f350795h.f158537h;
        if (view != null) {
            m2.j("MicroMsg.AdNormalSightDetailItem", "doOnShake, succ", null);
            view.performClick();
        } else {
            m2.e("MicroMsg.AdNormalSightDetailItem", "doOnShake, clickView==null", null);
        }
        SnsMethodCalculate.markEndTimeMs("onShake", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem$4");
    }
}
