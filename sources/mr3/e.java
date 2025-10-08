package mr3;

import com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.dialog.y0;
import mt3.o0;
import pw3.l0;

/* loaded from: classes4.dex */
public final class e implements y0 {

    /* renamed from: d */
    public final /* synthetic */ AdGalleryOpenAppMarketHalfScreenHelper f306372d;

    public e(AdGalleryOpenAppMarketHalfScreenHelper adGalleryOpenAppMarketHalfScreenHelper) {
        this.f306372d = adGalleryOpenAppMarketHalfScreenHelper;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        o0 o0VarD;
        o0 o0VarD2;
        o0 o0VarD3;
        SnsMethodCalculate.markStartTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper$setOnBottomSheetDismissListener$1");
        SnsMethodCalculate.markStartTimeMs("access$isAppMarketBtnClick$p", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper");
        AdGalleryOpenAppMarketHalfScreenHelper adGalleryOpenAppMarketHalfScreenHelper = this.f306372d;
        boolean z16 = adGalleryOpenAppMarketHalfScreenHelper.f152940y;
        SnsMethodCalculate.markEndTimeMs("access$isAppMarketBtnClick$p", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper");
        if (!z16) {
            jr3.b bVarD = adGalleryOpenAppMarketHalfScreenHelper.d();
            String str = null;
            String str2 = (bVarD == null || (o0VarD3 = bVarD.d()) == null) ? null : o0VarD3.f306765a;
            jr3.b bVarD2 = adGalleryOpenAppMarketHalfScreenHelper.d();
            String str3 = (bVarD2 == null || (o0VarD2 = bVarD2.d()) == null) ? null : o0VarD2.f306766b;
            jr3.b bVarD3 = adGalleryOpenAppMarketHalfScreenHelper.d();
            if (bVarD3 != null && (o0VarD = bVarD3.d()) != null) {
                str = o0VarD.f306767c;
            }
            l0.s0(str2, str3, str, 2, "2");
        }
        adGalleryOpenAppMarketHalfScreenHelper.o();
        SnsMethodCalculate.markEndTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper$setOnBottomSheetDismissListener$1");
    }
}
