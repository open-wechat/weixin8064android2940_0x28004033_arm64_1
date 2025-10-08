package mr3;

import android.view.View;
import com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import cr3.m;
import java.util.ArrayList;
import mt3.o0;
import nr3.z;
import pw3.l0;

/* loaded from: classes4.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AdGalleryOpenAppMarketHalfScreenHelper f306371d;

    public d(AdGalleryOpenAppMarketHalfScreenHelper adGalleryOpenAppMarketHalfScreenHelper) {
        this.f306371d = adGalleryOpenAppMarketHalfScreenHelper;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        o0 o0VarD;
        o0 o0VarD2;
        o0 o0VarD3;
        o0 o0VarD4;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper$initOpenAppBtnClick$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/halfscreen/xml/AdGalleryOpenAppMarketHalfScreenHelper$initOpenAppBtnClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AdGalleryOpenAppMarketHalfScreenHelper adGalleryOpenAppMarketHalfScreenHelper = this.f306371d;
        jr3.b bVarD = adGalleryOpenAppMarketHalfScreenHelper.d();
        m.a((bVarD == null || (o0VarD4 = bVarD.d()) == null) ? 0 : o0VarD4.f306768d, 16);
        SnsMethodCalculate.markStartTimeMs("access$setAppMarketBtnClick$p", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper");
        adGalleryOpenAppMarketHalfScreenHelper.f152940y = true;
        SnsMethodCalculate.markEndTimeMs("access$setAppMarketBtnClick$p", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper");
        SnsMethodCalculate.markStartTimeMs("access$getAppMarketClickListener$p", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper");
        a aVar = adGalleryOpenAppMarketHalfScreenHelper.f152939x;
        SnsMethodCalculate.markEndTimeMs("access$getAppMarketClickListener$p", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper");
        if (aVar != null) {
            aVar.a();
        }
        z.c(adGalleryOpenAppMarketHalfScreenHelper.b());
        jr3.b bVarD2 = adGalleryOpenAppMarketHalfScreenHelper.d();
        String str = null;
        String str2 = (bVarD2 == null || (o0VarD3 = bVarD2.d()) == null) ? null : o0VarD3.f306765a;
        jr3.b bVarD3 = adGalleryOpenAppMarketHalfScreenHelper.d();
        String str3 = (bVarD3 == null || (o0VarD2 = bVarD3.d()) == null) ? null : o0VarD2.f306766b;
        jr3.b bVarD4 = adGalleryOpenAppMarketHalfScreenHelper.d();
        if (bVarD4 != null && (o0VarD = bVarD4.d()) != null) {
            str = o0VarD.f306767c;
        }
        l0.s0(str2, str3, str, 2, "0");
        adGalleryOpenAppMarketHalfScreenHelper.j();
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/halfscreen/xml/AdGalleryOpenAppMarketHalfScreenHelper$initOpenAppBtnClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.AdGalleryOpenAppMarketHalfScreenHelper$initOpenAppBtnClick$1");
    }
}
