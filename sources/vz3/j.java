package vz3;

import com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f387568d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f387569e;

    public j(k kVar, boolean z16) {
        this.f387569e = kVar;
        this.f387568d = z16;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness$2");
        k kVar = this.f387569e;
        if (k.s(kVar) == null) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness$2");
            return;
        }
        if (!this.f387568d) {
            SnsAdInteractionTagView.b(1, 2, kVar.f387546i);
        }
        k.s(kVar).setVisibility(8);
        k.s(kVar).setBackgroundColor(0);
        k.s(kVar).a();
        k.s(kVar).setOnGestureListener(null);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness$2");
    }
}
