package ry3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class c0 implements xv3.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f350683a;

    public c0(d0 d0Var) {
        this.f350683a = d0Var;
    }

    @Override // xv3.e
    public void a() {
        View view;
        SnsMethodCalculate.markStartTimeMs("onShake", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem$7");
        d0 d0Var = this.f350683a;
        d0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("doOnShake", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
        try {
            if (d0Var.f350795h.f158537h.getVisibility() == 0) {
                view = d0Var.f350795h.f158537h;
                m2.j("MicroMsg.CardAdDetailItemView", "doOnShake, sight", null);
            } else if (d0Var.f350701y.getVisibility() == 0) {
                view = d0Var.f350701y;
                m2.j("MicroMsg.CardAdDetailItemView", "doOnShake, img", null);
            } else {
                view = null;
            }
            if (view != null) {
                m2.j("MicroMsg.CardAdDetailItemView", "doOnShake, succ", null);
                view.performClick();
            } else {
                m2.j("MicroMsg.CardAdDetailItemView", "doOnShake, clickView==null", null);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.CardAdDetailItemView", "doOnShake, exp=" + e16, null);
            pw3.p.c("doOnShake, cardAdDetail", e16);
        }
        SnsMethodCalculate.markEndTimeMs("doOnShake", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
        SnsMethodCalculate.markEndTimeMs("onShake", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem$7");
    }
}
