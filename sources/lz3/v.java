package lz3;

import com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter;
import com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import pw3.x0;

/* loaded from: classes4.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveItemFooter f301571d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f301572e;

    public v(ImproveItemFooter improveItemFooter, String str) {
        this.f301571d = improveItemFooter;
        this.f301572e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nz3.p pVarK;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightPostSuccessListener$1$callback$1");
        ImproveItemFooter improveItemFooter = this.f301571d;
        VideoExportStateView videoExportStateViewC = ImproveItemFooter.c(improveItemFooter);
        String localId = this.f301572e;
        kotlin.jvm.internal.o.f(localId, "$localId");
        pz3.a aVarB = ImproveItemFooter.b(improveItemFooter);
        String strT0 = x0.t0((aVarB == null || (pVarK = aVarB.k()) == null) ? 0L : pVarK.G0());
        kotlin.jvm.internal.o.f(strT0, "longToString(...)");
        videoExportStateViewC.f(localId, strT0);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$sightPostSuccessListener$1$callback$1");
    }
}
