package lr3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f299345d;

    public g(j jVar) {
        this.f299345d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        mr3.g gVarD;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper$initContentView$6");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/halfscreen/service/HalfScreenDownloadHelper$initContentView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j jVar = this.f299345d;
        jr3.a aVarF = jVar.f();
        if (aVarF == null || (gVarD = aVarF.d()) == null) {
            str = null;
        } else {
            SnsMethodCalculate.markStartTimeMs("getAppDescUrl", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.DownloadInfo");
            SnsMethodCalculate.markEndTimeMs("getAppDescUrl", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.DownloadInfo");
            str = gVarD.f306384i;
        }
        jVar.n(str);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/halfscreen/service/HalfScreenDownloadHelper$initContentView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper$initContentView$6");
    }
}
