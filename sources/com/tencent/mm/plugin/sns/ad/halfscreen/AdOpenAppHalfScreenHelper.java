package com.tencent.mm.plugin.sns.ad.halfscreen;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper;
import com.tencent.mm.plugin.sns.ad.widget.appcompat.AdAppCompatTextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import jr3.b;
import kotlin.Metadata;
import mr3.h;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/halfscreen/AdOpenAppHalfScreenHelper;", "Lcom/tencent/mm/plugin/sns/ad/halfscreen/service/HalfScreenOpenAppHelper;", "Landroid/content/Context;", "mContext", "<init>", "(Landroid/content/Context;)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class AdOpenAppHalfScreenHelper extends HalfScreenOpenAppHelper {

    /* renamed from: o, reason: collision with root package name */
    public final String f152921o;

    /* renamed from: p, reason: collision with root package name */
    public i1 f152922p;

    /* renamed from: q, reason: collision with root package name */
    public AdAppCompatTextView f152923q;

    /* renamed from: r, reason: collision with root package name */
    public AdAppCompatTextView f152924r;

    /* renamed from: s, reason: collision with root package name */
    public LinearLayout f152925s;

    /* renamed from: t, reason: collision with root package name */
    public FrameLayout f152926t;

    /* renamed from: u, reason: collision with root package name */
    public FrameLayout f152927u;

    /* renamed from: v, reason: collision with root package name */
    public FrameLayout f152928v;

    /* renamed from: w, reason: collision with root package name */
    public FrameLayout f152929w;

    public AdOpenAppHalfScreenHelper(Context context) {
        super(context);
        this.f152921o = "AdOpenAppHalfScreenHelper";
    }

    public static final /* synthetic */ FrameLayout p(AdOpenAppHalfScreenHelper adOpenAppHalfScreenHelper) {
        SnsMethodCalculate.markStartTimeMs("access$getMExpandClickAreaBottomBg$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper");
        FrameLayout frameLayout = adOpenAppHalfScreenHelper.f152929w;
        SnsMethodCalculate.markEndTimeMs("access$getMExpandClickAreaBottomBg$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper");
        return frameLayout;
    }

    public static final /* synthetic */ FrameLayout q(AdOpenAppHalfScreenHelper adOpenAppHalfScreenHelper) {
        SnsMethodCalculate.markStartTimeMs("access$getMExpandClickAreaTopBg$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper");
        FrameLayout frameLayout = adOpenAppHalfScreenHelper.f152928v;
        SnsMethodCalculate.markEndTimeMs("access$getMExpandClickAreaTopBg$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper");
        return frameLayout;
    }

    @Override // com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper
    public int c() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper");
        return R.layout.f45219bj4;
    }

    @Override // com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper
    public String i() {
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper");
        return this.f152921o;
    }

    @Override // com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper
    public void j() {
        i1 i1Var;
        SnsMethodCalculate.markStartTimeMs("hideOpenAppHalfScreen", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper");
        i1 i1Var2 = this.f152922p;
        boolean z16 = false;
        if (i1Var2 != null && i1Var2.i()) {
            z16 = true;
        }
        if (z16 && (i1Var = this.f152922p) != null) {
            i1Var.t();
        }
        SnsMethodCalculate.markEndTimeMs("hideOpenAppHalfScreen", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper");
    }

    @Override // com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper
    public void n() {
        String str;
        String str2;
        h hVarB;
        h hVarB2;
        SnsMethodCalculate.markStartTimeMs("refreshUI", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper");
        super.n();
        b bVarD = d();
        if (bVarD == null || (hVarB2 = bVarD.b()) == null) {
            str = null;
        } else {
            SnsMethodCalculate.markStartTimeMs("getTips1", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
            str = hVarB2.f306391d;
            SnsMethodCalculate.markEndTimeMs("getTips1", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
        }
        b bVarD2 = d();
        if (bVarD2 == null || (hVarB = bVarD2.b()) == null) {
            str2 = null;
        } else {
            SnsMethodCalculate.markStartTimeMs("getTips2", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
            str2 = hVarB.f306392e;
            SnsMethodCalculate.markEndTimeMs("getTips2", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
        }
        boolean z16 = true;
        if (str == null || str.length() == 0) {
            m2.s(i(), "tips1 is null or empty", null);
        } else {
            AdAppCompatTextView adAppCompatTextView = this.f152923q;
            if (adAppCompatTextView != null) {
                adAppCompatTextView.setText(str);
            }
            AdAppCompatTextView adAppCompatTextView2 = this.f152923q;
            if (adAppCompatTextView2 != null) {
                adAppCompatTextView2.setVisibility(0);
            }
        }
        if (str2 != null && str2.length() != 0) {
            z16 = false;
        }
        if (z16) {
            m2.s(i(), "tips2 is null or empty", null);
        } else {
            AdAppCompatTextView adAppCompatTextView3 = this.f152924r;
            if (adAppCompatTextView3 != null) {
                adAppCompatTextView3.setText(str2);
            }
            AdAppCompatTextView adAppCompatTextView4 = this.f152924r;
            if (adAppCompatTextView4 != null) {
                adAppCompatTextView4.setVisibility(0);
            }
        }
        SnsMethodCalculate.markEndTimeMs("refreshUI", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper");
    }
}
