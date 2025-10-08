package lr3;

import android.view.View;
import com.tencent.mm.plugin.sns.ad.download.DownloadHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import cr3.m;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f299346d;

    public h(j jVar) {
        this.f299346d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Integer numE;
        a aVarJ;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper$initContentView$7");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/halfscreen/service/HalfScreenDownloadHelper$initContentView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j jVar = this.f299346d;
        jVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getMCurrentDownloadStatus", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        int i16 = jVar.f299371x;
        SnsMethodCalculate.markEndTimeMs("getMCurrentDownloadStatus", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        int iIntValue = 0;
        if (i16 == 2 && (aVarJ = jVar.j()) != null) {
            ((DownloadHelper) aVarJ).l(false);
        }
        jVar.t(jVar.g());
        jr3.a aVarF = jVar.f();
        if (aVarF != null && (numE = aVarF.e()) != null) {
            iIntValue = numE.intValue();
        }
        m.c(iIntValue, 10, jVar.f(), null, 8, null);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/halfscreen/service/HalfScreenDownloadHelper$initContentView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper$initContentView$7");
    }
}
