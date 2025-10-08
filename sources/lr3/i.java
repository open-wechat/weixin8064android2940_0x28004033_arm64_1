package lr3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.download.DownloadHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r3;
import cr3.m;
import cr3.p;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.l;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import nr3.z;
import tw4.e1;

/* loaded from: classes4.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f299347d;

    public i(j jVar) {
        this.f299347d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Integer numE;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper$initContentView$8");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/halfscreen/service/HalfScreenDownloadHelper$initContentView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j jVar = this.f299347d;
        jVar.l();
        a aVarJ = jVar.j();
        if (aVarJ != null) {
            DownloadHelper downloadHelper = (DownloadHelper) aVarJ;
            SnsMethodCalculate.markStartTimeMs("deleteDownloadingApk", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
            jr3.a aVar = downloadHelper.f152891e;
            if (aVar == null) {
                m2.e("DownloadHelper", "deleteDownloadingApk, mDownloadParams is null", null);
                SnsMethodCalculate.markEndTimeMs("deleteDownloadingApk", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
            } else {
                String strB = aVar.b();
                if (x8.K0(strB)) {
                    m2.e("DownloadHelper", "deleteDownloadingApk, appId is null", null);
                    SnsMethodCalculate.markEndTimeMs("deleteDownloadingApk", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
                } else {
                    Context context = downloadHelper.f152890d;
                    if (context != null) {
                        if (downloadHelper.f152903t == null) {
                            downloadHelper.f152903t = e1.P(context, "", context.getString(R.string.j6s), false, true, null);
                        }
                        r3 r3Var = downloadHelper.f152903t;
                        if (r3Var != null) {
                            r3Var.show();
                        }
                    }
                    x0 x0Var = downloadHelper.f152898o;
                    if (x0Var != null) {
                        y0.c(x0Var, null);
                    }
                    x0 x0VarB = y0.b();
                    downloadHelper.f152898o = x0VarB;
                    rd5.f fVarJ = downloadHelper.j();
                    o.f(fVarJ, "<get-mDownloadExecutorService>(...)");
                    l.d(x0VarB, new f2(fVarJ).plus(downloadHelper.f152904u), null, new p(strB, downloadHelper, null), 2, null);
                    SnsMethodCalculate.markEndTimeMs("deleteDownloadingApk", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
                }
            }
        }
        pw3.c cVarE = jVar.e();
        if (cVarE != null) {
            SnsMethodCalculate.markStartTimeMs("setDownloadScene", "com.tencent.mm.plugin.sns.data.AdConversionOnlineParams");
            cVarE.f331396j = 5;
            SnsMethodCalculate.markEndTimeMs("setDownloadScene", "com.tencent.mm.plugin.sns.data.AdConversionOnlineParams");
        }
        z.h(jVar.e());
        jr3.a aVarF = jVar.f();
        m.c((aVarF == null || (numE = aVarF.e()) == null) ? 0 : numE.intValue(), 11, jVar.f(), null, 8, null);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/halfscreen/service/HalfScreenDownloadHelper$initContentView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper$initContentView$8");
    }
}
