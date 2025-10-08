package com.tencent.mm.plugin.sns.ad.halfscreen.xml;

import android.content.Context;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.List;
import jr3.b;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mr3.a;
import mr3.d;
import mr3.e;
import mr3.i;
import mt3.o0;
import nr3.z;
import pw3.c;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0006B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/halfscreen/xml/AdGalleryOpenAppMarketHalfScreenHelper;", "Lcom/tencent/mm/plugin/sns/ad/halfscreen/AdGalleryOpenAppHalfScreenHelper;", "Landroid/content/Context;", "mContext", "<init>", "(Landroid/content/Context;)V", "mr3/a", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class AdGalleryOpenAppMarketHalfScreenHelper extends AdGalleryOpenAppHalfScreenHelper {

    /* renamed from: w, reason: collision with root package name */
    public final String f152938w;

    /* renamed from: x, reason: collision with root package name */
    public a f152939x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f152940y;

    public AdGalleryOpenAppMarketHalfScreenHelper(Context context) {
        super(context);
        this.f152938w = "AdGalleryOpenAppMarketHalfScreenHelper";
    }

    @Override // com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper, com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper
    public String i() {
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper");
        return this.f152938w;
    }

    @Override // com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper
    public void l() {
        SnsMethodCalculate.markStartTimeMs("initOpenAppBtnClick", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper");
        Button buttonH = h();
        if (buttonH != null) {
            buttonH.setOnClickListener(new d(this));
        }
        SnsMethodCalculate.markEndTimeMs("initOpenAppBtnClick", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper");
    }

    @Override // com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper
    public void m(b adOpenAppParams) {
        SnsMethodCalculate.markStartTimeMs("initParamsAndReport", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper");
        o.g(adOpenAppParams, "adOpenAppParams");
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
        SnsMethodCalculate.markEndTimeMs("initParamsAndReport", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper");
    }

    @Override // com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper, com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper
    public void n() {
        String str;
        i iVarC;
        String str2;
        i iVarC2;
        i iVarC3;
        Button buttonH;
        i iVarC4;
        i iVarC5;
        i iVarC6;
        i iVarC7;
        i iVarC8;
        i iVarC9;
        SnsMethodCalculate.markStartTimeMs("refreshUI", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper");
        b bVarD = d();
        List list = null;
        String strA = (bVarD == null || (iVarC9 = bVarD.c()) == null) ? null : iVarC9.a();
        if (!(strA == null || strA.length() == 0)) {
            b bVarD2 = d();
            bv3.z.c((bVarD2 == null || (iVarC8 = bVarD2.c()) == null) ? null : iVarC8.a(), e());
        }
        b bVarD3 = d();
        String strB = (bVarD3 == null || (iVarC7 = bVarD3.c()) == null) ? null : iVarC7.b();
        if (!(strB == null || strB.length() == 0)) {
            SnsMethodCalculate.markStartTimeMs("getMAppName", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
            TextView textView = this.f152933g;
            SnsMethodCalculate.markEndTimeMs("getMAppName", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenOpenAppHelper");
            if (textView != null) {
                b bVarD4 = d();
                textView.setText((bVarD4 == null || (iVarC6 = bVarD4.c()) == null) ? null : iVarC6.b());
            }
        }
        b bVarD5 = d();
        String strC = (bVarD5 == null || (iVarC5 = bVarD5.c()) == null) ? null : iVarC5.c();
        if (!(strC == null || strC.length() == 0) && (buttonH = h()) != null) {
            b bVarD6 = d();
            buttonH.setText((bVarD6 == null || (iVarC4 = bVarD6.c()) == null) ? null : iVarC4.c());
        }
        b bVarD7 = d();
        if (bVarD7 == null || (iVarC3 = bVarD7.c()) == null) {
            str = null;
        } else {
            SnsMethodCalculate.markStartTimeMs("getAppDesc", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
            str = iVarC3.f306404f;
            SnsMethodCalculate.markEndTimeMs("getAppDesc", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
        }
        if (!(str == null || str.length() == 0)) {
            SnsMethodCalculate.markStartTimeMs("getMAppDesc", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
            TextView textView2 = this.f152915q;
            SnsMethodCalculate.markEndTimeMs("getMAppDesc", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
            if (textView2 != null) {
                b bVarD8 = d();
                if (bVarD8 == null || (iVarC2 = bVarD8.c()) == null) {
                    str2 = null;
                } else {
                    SnsMethodCalculate.markStartTimeMs("getAppDesc", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
                    str2 = iVarC2.f306404f;
                    SnsMethodCalculate.markEndTimeMs("getAppDesc", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
                }
                textView2.setText(str2);
            }
        }
        b bVarD9 = d();
        if (bVarD9 != null && (iVarC = bVarD9.c()) != null) {
            SnsMethodCalculate.markStartTimeMs("getAppImageList", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
            List list2 = iVarC.f306405g;
            SnsMethodCalculate.markEndTimeMs("getAppImageList", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
            list = list2;
        }
        s(list);
        SnsMethodCalculate.markEndTimeMs("refreshUI", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper");
    }

    @Override // com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper
    public int p() {
        int i16;
        i iVarC;
        SnsMethodCalculate.markStartTimeMs("getExpandClickArea", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper");
        b bVarD = d();
        if (bVarD == null || (iVarC = bVarD.c()) == null) {
            i16 = 0;
        } else {
            SnsMethodCalculate.markStartTimeMs("getExpandClickArea", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
            i16 = iVarC.f306402d;
            SnsMethodCalculate.markEndTimeMs("getExpandClickArea", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
        }
        SnsMethodCalculate.markEndTimeMs("getExpandClickArea", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper");
        return i16;
    }

    @Override // com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper
    public int q() {
        int i16;
        i iVarC;
        SnsMethodCalculate.markStartTimeMs("getForbidTapBgToClose", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper");
        b bVarD = d();
        if (bVarD == null || (iVarC = bVarD.c()) == null) {
            i16 = 0;
        } else {
            SnsMethodCalculate.markStartTimeMs("getForbidTapBgToClose", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
            i16 = iVarC.f306403e;
            SnsMethodCalculate.markEndTimeMs("getForbidTapBgToClose", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
        }
        SnsMethodCalculate.markEndTimeMs("getForbidTapBgToClose", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper");
        return i16;
    }

    @Override // com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper
    public void r() {
        SnsMethodCalculate.markStartTimeMs("initExpandAreaClick", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper");
        SnsMethodCalculate.markStartTimeMs("getMExpandClickAreaTop", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        FrameLayout frameLayout = this.f152918t;
        SnsMethodCalculate.markEndTimeMs("getMExpandClickAreaTop", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        if (frameLayout != null) {
            frameLayout.setOnClickListener(new mr3.b(this));
        }
        SnsMethodCalculate.markStartTimeMs("getMExpandClickAreaBottom", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        FrameLayout frameLayout2 = this.f152919u;
        SnsMethodCalculate.markEndTimeMs("getMExpandClickAreaBottom", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        if (frameLayout2 != null) {
            frameLayout2.setOnClickListener(new mr3.c(this));
        }
        SnsMethodCalculate.markEndTimeMs("initExpandAreaClick", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper");
    }

    @Override // com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper
    public void t() {
        SnsMethodCalculate.markStartTimeMs("setOnBottomSheetDismissListener", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper");
        SnsMethodCalculate.markStartTimeMs("getMBottomSheet", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        i1 i1Var = this.f152914p;
        SnsMethodCalculate.markEndTimeMs("getMBottomSheet", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper");
        if (i1Var != null) {
            i1Var.p(new e(this));
        }
        SnsMethodCalculate.markEndTimeMs("setOnBottomSheetDismissListener", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper");
    }
}
