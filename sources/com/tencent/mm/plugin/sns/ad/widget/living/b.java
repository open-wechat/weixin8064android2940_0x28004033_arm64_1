package com.tencent.mm.plugin.sns.ad.widget.living;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;
import nr3.u4;
import pw3.x0;

/* loaded from: classes4.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final Context f153895d;

    /* renamed from: e, reason: collision with root package name */
    public final String f153896e;

    /* renamed from: f, reason: collision with root package name */
    public i1 f153897f;

    /* renamed from: g, reason: collision with root package name */
    public View f153898g;

    /* renamed from: h, reason: collision with root package name */
    public SnsInfo f153899h;

    /* renamed from: i, reason: collision with root package name */
    public AdClickActionInfo f153900i;

    /* renamed from: m, reason: collision with root package name */
    public int f153901m;

    /* renamed from: n, reason: collision with root package name */
    public String f153902n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f153903o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f153904p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f153905q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f153906r;

    /* renamed from: s, reason: collision with root package name */
    public SnsAdClick f153907s;

    public b(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f153895d = context;
        this.f153896e = "AdFinderNoticeSuccessHalfScreenWidget";
    }

    public final void a() {
        i1 i1Var;
        SnsMethodCalculate.markStartTimeMs("hideBottomSheet", "com.tencent.mm.plugin.sns.ad.widget.living.AdFinderNoticeSuccessHalfScreenWidget");
        i1 i1Var2 = this.f153897f;
        boolean z16 = false;
        if (i1Var2 != null && i1Var2.i()) {
            z16 = true;
        }
        if (z16 && (i1Var = this.f153897f) != null) {
            i1Var.t();
        }
        SnsMethodCalculate.markEndTimeMs("hideBottomSheet", "com.tencent.mm.plugin.sns.ad.widget.living.AdFinderNoticeSuccessHalfScreenWidget");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ADInfo adInfo;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.widget.living.AdFinderNoticeSuccessHalfScreenWidget");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/widget/living/AdFinderNoticeSuccessHalfScreenWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String str = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        String str2 = this.f153896e;
        if (numValueOf != null && numValueOf.intValue() == R.id.bys) {
            a();
            m2.j(str2, "click close btn", null);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.kfg) {
            m2.j(str2, "click notice more btn, jump to finder profile UI, snsId is " + this.f153902n + ", mSource is " + this.f153901m, null);
            a();
            AdClickActionInfo adClickActionInfo = this.f153900i;
            int iQ1 = x8.q1(adClickActionInfo != null ? Integer.valueOf(adClickActionInfo.f152819a) : null);
            AdClickActionInfo adClickActionInfo2 = this.f153900i;
            String str3 = adClickActionInfo2 != null ? adClickActionInfo2.finderUsername : null;
            SnsInfo snsInfo = this.f153899h;
            if (snsInfo != null && (adInfo = snsInfo.getAdInfo(this.f153901m)) != null) {
                str = adInfo.uxInfo;
            }
            u4.g(this.f153895d, str3, str, this.f153902n, u4.c(iQ1));
            SnsAdClick snsAdClick = this.f153907s;
            if (snsAdClick == null) {
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/widget/living/AdFinderNoticeSuccessHalfScreenWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.widget.living.AdFinderNoticeSuccessHalfScreenWidget");
                return;
            }
            x0.x0(snsAdClick);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/widget/living/AdFinderNoticeSuccessHalfScreenWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.widget.living.AdFinderNoticeSuccessHalfScreenWidget");
    }
}
