package ir3;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppMarketHalfScreenHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import mt3.o0;
import pw3.l0;

/* loaded from: classes4.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AdFinderOpenAppMarketHalfScreenHelper f272206d;

    public o(AdFinderOpenAppMarketHalfScreenHelper adFinderOpenAppMarketHalfScreenHelper) {
        this.f272206d = adFinderOpenAppMarketHalfScreenHelper;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        o0 o0VarD;
        o0 o0VarD2;
        o0 o0VarD3;
        o0 o0VarD4;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppMarketHalfScreenHelper$initOpenAppBtnClick$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/halfscreen/AdFinderOpenAppMarketHalfScreenHelper$initOpenAppBtnClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AdFinderOpenAppMarketHalfScreenHelper adFinderOpenAppMarketHalfScreenHelper = this.f272206d;
        jr3.b bVarD = adFinderOpenAppMarketHalfScreenHelper.d();
        cr3.m.a((bVarD == null || (o0VarD4 = bVarD.d()) == null) ? 0 : o0VarD4.f306768d, 16);
        SnsMethodCalculate.markStartTimeMs("access$setAppMarketBtnClick$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppMarketHalfScreenHelper");
        adFinderOpenAppMarketHalfScreenHelper.f152912t = true;
        SnsMethodCalculate.markEndTimeMs("access$setAppMarketBtnClick$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppMarketHalfScreenHelper");
        SnsMethodCalculate.markStartTimeMs("access$getAppMarketClickListener$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppMarketHalfScreenHelper");
        mr3.a aVar = adFinderOpenAppMarketHalfScreenHelper.f152911s;
        SnsMethodCalculate.markEndTimeMs("access$getAppMarketClickListener$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppMarketHalfScreenHelper");
        if (aVar != null) {
            aVar.a();
        }
        nr3.z.c(adFinderOpenAppMarketHalfScreenHelper.b());
        jr3.b bVarD2 = adFinderOpenAppMarketHalfScreenHelper.d();
        String str = null;
        String str2 = (bVarD2 == null || (o0VarD3 = bVarD2.d()) == null) ? null : o0VarD3.f306765a;
        jr3.b bVarD3 = adFinderOpenAppMarketHalfScreenHelper.d();
        String str3 = (bVarD3 == null || (o0VarD2 = bVarD3.d()) == null) ? null : o0VarD2.f306766b;
        jr3.b bVarD4 = adFinderOpenAppMarketHalfScreenHelper.d();
        if (bVarD4 != null && (o0VarD = bVarD4.d()) != null) {
            str = o0VarD.f306767c;
        }
        l0.s0(str2, str3, str, 2, "0");
        adFinderOpenAppMarketHalfScreenHelper.j();
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/halfscreen/AdFinderOpenAppMarketHalfScreenHelper$initOpenAppBtnClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppMarketHalfScreenHelper$initOpenAppBtnClick$1");
    }
}
