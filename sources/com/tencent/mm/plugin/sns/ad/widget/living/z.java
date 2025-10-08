package com.tencent.mm.plugin.sns.ad.widget.living;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import bv3.v0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.gk;
import mt3.a1;
import pw3.x0;

/* loaded from: classes4.dex */
public abstract class z extends com.tencent.mm.plugin.sns.ui.widget.l implements h0 {

    /* renamed from: o, reason: collision with root package name */
    public final View f153989o;

    /* renamed from: p, reason: collision with root package name */
    public final int f153990p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f153991q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f153992r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f153993s;

    public z(String str, androidx.lifecycle.y yVar, View view, int i16, a1 a1Var) {
        super(str, yVar, view);
        this.f153989o = view;
        this.f153990p = i16;
        this.f153991q = oh5.h.a(new w(this));
        this.f153992r = oh5.h.a(new x(this));
        this.f153993s = oh5.h.a(new y(this));
    }

    @Override // com.tencent.mm.plugin.sns.ad.widget.living.h0
    public void a(String str, int i16, int i17) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onLiveStatusChanged", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
        m2.j(j(), "status changed, status is " + i17, null);
        if (x0.V((SnsInfo) i()).equals(str) && i16 != i17 && n(i())) {
            z(i17);
        }
        SnsMethodCalculate.markEndTimeMs("onLiveStatusChanged", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void d(Object obj, boolean z16) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
        SnsInfo model = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
        kotlin.jvm.internal.o.g(model, "model");
        String strV = x0.V(model);
        int iC = i0.c(strV, 2);
        m2.j(j(), "optLivingStatus, snsId is " + strV + ", status is " + iC, null);
        i0.a(strV, this);
        SnsMethodCalculate.markStartTimeMs("requestFinderLivingStatus", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
        LinearLayout linearLayoutX = x();
        if ((linearLayoutX != null ? linearLayoutX.getContext() : null) != null && !v.f153980e.a(model)) {
            iu3.g.e().c(this.f153990p, model);
        }
        SnsMethodCalculate.markEndTimeMs("requestFinderLivingStatus", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
        z(iC);
        SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
        SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void u(Object obj) {
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
        super.u((SnsInfo) obj);
        LinearLayout linearLayoutX = x();
        if (linearLayoutX != null) {
            linearLayoutX.setVisibility(8);
        }
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
    }

    public final LinearLayout x() {
        SnsMethodCalculate.markStartTimeMs("getMLivingContainer", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
        LinearLayout linearLayout = (LinearLayout) ((oh5.n) this.f153991q).getValue();
        SnsMethodCalculate.markEndTimeMs("getMLivingContainer", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
        return linearLayout;
    }

    public final boolean y(int i16) {
        SnsMethodCalculate.markStartTimeMs("isLiving", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
        boolean z16 = i16 == 2 || i16 == 770;
        SnsMethodCalculate.markEndTimeMs("isLiving", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
        return z16;
    }

    public final void z(int i16) throws Resources.NotFoundException {
        Drawable drawableE;
        SnsMethodCalculate.markStartTimeMs("resetUIByLivingStatus", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
        View view = this.f153989o;
        Context context = view != null ? view.getContext() : null;
        if (context == null) {
            SnsMethodCalculate.markEndTimeMs("resetUIByLivingStatus", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
            return;
        }
        LinearLayout linearLayoutX = x();
        if (linearLayoutX != null) {
            linearLayoutX.setVisibility(0);
        }
        SnsMethodCalculate.markStartTimeMs("getMLivingIcon", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
        oh5.g gVar = this.f153992r;
        ImageView imageView = (ImageView) ((oh5.n) gVar).getValue();
        SnsMethodCalculate.markEndTimeMs("getMLivingIcon", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
        v0.a(context, imageView, 14, 14);
        LinearLayout linearLayoutX2 = x();
        if (linearLayoutX2 != null) {
            SnsMethodCalculate.markStartTimeMs("getBackgroundResIdByStatus", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
            int i17 = y(i16) ? R.drawable.d3h : R.drawable.d3i;
            SnsMethodCalculate.markEndTimeMs("getBackgroundResIdByStatus", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
            linearLayoutX2.setBackgroundResource(i17);
        }
        SnsMethodCalculate.markStartTimeMs("getMLivingIcon", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
        ImageView imageView2 = (ImageView) ((oh5.n) gVar).getValue();
        SnsMethodCalculate.markEndTimeMs("getMLivingIcon", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
        if (imageView2 != null) {
            SnsMethodCalculate.markStartTimeMs("getLivingIconDrawableByStatus", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
            if (y(i16)) {
                drawableE = gk.e(context, R.raw.sns_ad_finder_live_logo, context.getColor(R.color.OrangeRed_100));
                kotlin.jvm.internal.o.d(drawableE);
            } else {
                drawableE = gk.e(context, R.raw.sns_ad_finder_live_logo, context.getColor(R.color.ajg));
                kotlin.jvm.internal.o.d(drawableE);
            }
            SnsMethodCalculate.markEndTimeMs("getLivingIconDrawableByStatus", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
            imageView2.setImageDrawable(drawableE);
        }
        SnsMethodCalculate.markStartTimeMs("setLivingTextByStatus", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
        SnsMethodCalculate.markStartTimeMs("getMLivingText", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
        ImproveTextView improveTextView = (ImproveTextView) ((oh5.n) this.f153993s).getValue();
        SnsMethodCalculate.markEndTimeMs("getMLivingText", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
        if (improveTextView != null) {
            if (y(i16)) {
                improveTextView.setText(improveTextView.getContext().getString(R.string.j7q));
                improveTextView.setTextColor(improveTextView.getContext().getColor(R.color.OrangeRed_100));
            } else {
                improveTextView.setText(improveTextView.getContext().getString(R.string.o8w));
                improveTextView.setTextColor(improveTextView.getContext().getColor(R.color.FG_1));
            }
        }
        SnsMethodCalculate.markEndTimeMs("setLivingTextByStatus", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
        SnsMethodCalculate.markEndTimeMs("resetUIByLivingStatus", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingComponent");
    }
}
