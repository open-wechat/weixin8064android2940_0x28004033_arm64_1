package lr3;

import android.view.View;
import bv3.t0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import nr3.z;

/* loaded from: classes4.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f299340d;

    public b(j jVar) {
        this.f299340d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper$initContentView$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/halfscreen/service/HalfScreenDownloadHelper$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j jVar = this.f299340d;
        jVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getMCurrentDownloadStatus", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        int i16 = jVar.f299371x;
        SnsMethodCalculate.markEndTimeMs("getMCurrentDownloadStatus", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        if (i16 == 0) {
            pw3.c cVarE = jVar.e();
            ArrayList arrayList2 = z.f313933a;
            SnsMethodCalculate.markStartTimeMs("reportHalfScreenBtnClick", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
            try {
                pw3.e eVar = new pw3.e();
                eVar.m(4001070);
                eVar.o(cVarE.f331387a);
                eVar.f(cVarE.f331388b);
                eVar.l(cVarE.f331389c);
                eVar.c(cVarE.f331390d);
                eVar.p(cVarE.f331392f);
                eVar.n(cVarE.f331393g);
                eVar.q(cVarE.f331394h);
                eVar.k(5);
                t0.a(eVar.a());
            } catch (Throwable th6) {
                m2.e("AdConversionOnlineReportHelper", "reportHalfScreenBtnClick, exp is " + th6.toString(), null);
            }
            SnsMethodCalculate.markEndTimeMs("reportHalfScreenBtnClick", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
        }
        a aVarJ = jVar.j();
        if (aVarJ != null) {
            a.a(aVarJ, false, 1, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/halfscreen/service/HalfScreenDownloadHelper$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper$initContentView$1");
    }
}
