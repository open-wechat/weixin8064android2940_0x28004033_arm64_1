package com.tencent.mm.plugin.sns.ad.halfscreen;

import android.content.Context;
import android.widget.Button;
import android.widget.TextView;
import b32.h1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import ir3.o;
import ir3.p;
import jr3.b;
import kotlin.Metadata;
import mr3.a;
import mr3.i;
import mt3.o0;
import nr3.z;
import pw3.c;
import y42.o1;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/halfscreen/AdFinderOpenAppMarketHalfScreenHelper;", "Lcom/tencent/mm/plugin/sns/ad/halfscreen/AdFinderOpenAppHalfScreenHelper;", "Landroid/content/Context;", "mContext", "<init>", "(Landroid/content/Context;)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class AdFinderOpenAppMarketHalfScreenHelper extends AdFinderOpenAppHalfScreenHelper {

    /* renamed from: r, reason: collision with root package name */
    public final String f152910r;

    /* renamed from: s, reason: collision with root package name */
    public a f152911s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f152912t;

    public AdFinderOpenAppMarketHalfScreenHelper(Context context) {
        super(context);
        this.f152910r = "AdFinderOpenAppMarketHalfScreenHelper";
    }

    @Override // com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppHalfScreenHelper, com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper
    public String i() {
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppMarketHalfScreenHelper");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppMarketHalfScreenHelper");
        return this.f152910r;
    }

    @Override // com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper
    public void l() {
        SnsMethodCalculate.markStartTimeMs("initOpenAppBtnClick", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppMarketHalfScreenHelper");
        Button buttonH = h();
        if (buttonH != null) {
            buttonH.setOnClickListener(new o(this));
        }
        SnsMethodCalculate.markEndTimeMs("initOpenAppBtnClick", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppMarketHalfScreenHelper");
    }

    @Override // com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper
    public void m(b adOpenAppParams) {
        SnsMethodCalculate.markStartTimeMs("initParamsAndReport", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppMarketHalfScreenHelper");
        kotlin.jvm.internal.o.g(adOpenAppParams, "adOpenAppParams");
        SnsMethodCalculate.markStartTimeMs("setMAdOpenAppParams", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
        this.f152936m = adOpenAppParams;
        SnsMethodCalculate.markEndTimeMs("setMAdOpenAppParams", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
        b bVarD = d();
        o0 o0VarD = bVarD != null ? bVarD.d() : null;
        if (o0VarD != null) {
            o0VarD.f306774j = 106;
        }
        o0 o0VarD2 = adOpenAppParams.d();
        String str = o0VarD2 != null ? o0VarD2.f306766b : null;
        o0 o0VarD3 = adOpenAppParams.d();
        String str2 = o0VarD3 != null ? o0VarD3.f306767c : null;
        o0 o0VarD4 = adOpenAppParams.d();
        String str3 = o0VarD4 != null ? o0VarD4.f306771g : null;
        o0 o0VarD5 = adOpenAppParams.d();
        String str4 = o0VarD5 != null ? o0VarD5.f306772h : null;
        o0 o0VarD6 = adOpenAppParams.d();
        c cVar = new c(str, str2, str3, str4, o0VarD6 != null ? o0VarD6.f306773i : null);
        SnsMethodCalculate.markStartTimeMs("setAdConversionOnlineParams", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
        this.f152937n = cVar;
        SnsMethodCalculate.markEndTimeMs("setAdConversionOnlineParams", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
        c cVarB = b();
        if (cVarB != null) {
            cVarB.c(106);
        }
        z.g(b(), 1);
        z.d(b());
        SnsMethodCalculate.markEndTimeMs("initParamsAndReport", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppMarketHalfScreenHelper");
    }

    @Override // com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper
    public void n() {
        Button buttonH;
        i iVarC;
        i iVarC2;
        i iVarC3;
        i iVarC4;
        i iVarC5;
        i iVarC6;
        SnsMethodCalculate.markStartTimeMs("refreshUI", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppMarketHalfScreenHelper");
        b bVarD = d();
        String strC = null;
        if (!x8.K0((bVarD == null || (iVarC6 = bVarD.c()) == null) ? null : iVarC6.a())) {
            b bVarD2 = d();
            bv3.z.c((bVarD2 == null || (iVarC5 = bVarD2.c()) == null) ? null : iVarC5.a(), e());
        }
        b bVarD3 = d();
        if (!x8.K0((bVarD3 == null || (iVarC4 = bVarD3.c()) == null) ? null : iVarC4.b())) {
            SnsMethodCalculate.markStartTimeMs("getMAppName", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
            TextView textView = this.f152933g;
            SnsMethodCalculate.markEndTimeMs("getMAppName", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
            if (textView != null) {
                b bVarD4 = d();
                textView.setText((bVarD4 == null || (iVarC3 = bVarD4.c()) == null) ? null : iVarC3.b());
            }
        }
        b bVarD5 = d();
        if (!x8.K0((bVarD5 == null || (iVarC2 = bVarD5.c()) == null) ? null : iVarC2.c()) && (buttonH = h()) != null) {
            b bVarD6 = d();
            if (bVarD6 != null && (iVarC = bVarD6.c()) != null) {
                strC = iVarC.c();
            }
            buttonH.setText(strC);
        }
        SnsMethodCalculate.markEndTimeMs("refreshUI", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppMarketHalfScreenHelper");
    }

    @Override // com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppHalfScreenHelper
    public void q(h1 halfScreenListener) {
        SnsMethodCalculate.markStartTimeMs("setOnDetachListener", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppMarketHalfScreenHelper");
        kotlin.jvm.internal.o.g(halfScreenListener, "halfScreenListener");
        ((o1) halfScreenListener).b(new p(this));
        SnsMethodCalculate.markEndTimeMs("setOnDetachListener", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppMarketHalfScreenHelper");
    }
}
