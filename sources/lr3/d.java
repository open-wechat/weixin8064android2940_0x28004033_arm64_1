package lr3;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ad.download.DownloadHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import cr3.m;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f299342d;

    public d(j jVar) {
        this.f299342d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Integer numE;
        a aVarJ;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper$initContentView$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/halfscreen/service/HalfScreenDownloadHelper$initContentView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j jVar = this.f299342d;
        jVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getMCurrentDownloadStatus", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        int i16 = jVar.f299371x;
        SnsMethodCalculate.markEndTimeMs("getMCurrentDownloadStatus", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        int iIntValue = 0;
        if (i16 == 1 && (aVarJ = jVar.j()) != null) {
            ((DownloadHelper) aVarJ).l(false);
        }
        View viewG = jVar.g();
        int height = viewG != null ? viewG.getHeight() : 0;
        if (height > 0) {
            jVar.t(jVar.i());
            View viewI = jVar.i();
            ViewGroup.LayoutParams layoutParams = viewI != null ? viewI.getLayoutParams() : null;
            if (layoutParams != null) {
                layoutParams.height = height;
            }
            View viewI2 = jVar.i();
            if (viewI2 != null) {
                viewI2.setLayoutParams(layoutParams);
            }
            jr3.a aVarF = jVar.f();
            if (aVarF != null && (numE = aVarF.e()) != null) {
                iIntValue = numE.intValue();
            }
            m.c(iIntValue, 9, jVar.f(), null, 8, null);
        } else {
            m2.e(jVar.k(), "mApkCancelDownload delete click, but height is 0", null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/halfscreen/service/HalfScreenDownloadHelper$initContentView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper$initContentView$3");
    }
}
