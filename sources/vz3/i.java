package vz3;

import com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONException;
import uq3.k0;

/* loaded from: classes4.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SnsInfo f387564d;

    /* renamed from: e */
    public final /* synthetic */ k0 f387565e;

    /* renamed from: f */
    public final /* synthetic */ vu3.d f387566f;

    /* renamed from: g */
    public final /* synthetic */ k f387567g;

    public i(k kVar, SnsInfo snsInfo, k0 k0Var, vu3.d dVar) {
        this.f387567g = kVar;
        this.f387564d = snsInfo;
        this.f387565e = k0Var;
        this.f387566f = dVar;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        SnsInfo snsInfo;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness$1");
        k kVar = this.f387567g;
        if (k.s(kVar) == null || (snsInfo = this.f387564d) == null) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness$1");
            return;
        }
        SnsAdInteractionTagView.b(1, 1, snsInfo);
        k.s(kVar).setVisibility(0);
        k.s(kVar).a();
        k.s(kVar).setPaintColor(this.f387565e.f374968d);
        k.s(kVar).setOnGestureListener(new h(this));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.GestureAdBusiness$1");
    }
}
