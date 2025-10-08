package au3;

import android.content.Context;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import nr3.u4;

/* loaded from: classes4.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i f9327d;

    public h(i iVar) {
        this.f9327d = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler$4$2");
        i iVar = this.f9327d;
        int iC = u4.c(n.a(iVar.f9329b).f152819a);
        n nVar = iVar.f9329b;
        ADInfo adInfo = n.b(nVar).getAdInfo();
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        Context context = nVar.f9337e;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        u4.e(context, n.b(nVar).getUxinfo(), n.a(nVar).finderUsername, n.a(nVar).f152834h0, n.a(nVar).f152836i0, n.b(nVar).field_snsId, adInfo.preloadFinderFeed, iC);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler$4$2");
    }
}
