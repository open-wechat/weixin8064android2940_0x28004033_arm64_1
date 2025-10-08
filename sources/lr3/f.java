package lr3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f299344d;

    public f(j jVar) {
        this.f299344d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        mr3.g gVarD;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper$initContentView$5");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/halfscreen/service/HalfScreenDownloadHelper$initContentView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j jVar = this.f299344d;
        jr3.a aVarF = jVar.f();
        if (aVarF == null || (gVarD = aVarF.d()) == null) {
            str = null;
        } else {
            SnsMethodCalculate.markStartTimeMs("getAgreementUrl", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.DownloadInfo");
            SnsMethodCalculate.markEndTimeMs("getAgreementUrl", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.DownloadInfo");
            str = gVarD.f306383h;
        }
        jVar.n(str);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/halfscreen/service/HalfScreenDownloadHelper$initContentView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper$initContentView$5");
    }
}
