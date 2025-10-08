package wz3;

import android.view.View;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f418496d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AdClickActionInfo f418497e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f418498f;

    public q(r rVar, AdClickActionInfo adClickActionInfo, SnsInfo snsInfo) {
        this.f418496d = rVar;
        this.f418497e = adClickActionInfo;
        this.f418498f = snsInfo;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        au3.n nVar;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$setClickArea$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/item/fullcard/business/breakFrameCard/BaseBreakFrameCardAdController$setClickArea$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("BreakFrameCardAdController", "click area", null);
        r rVar = this.f418496d;
        rVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getAdClickActionHandler", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        di5.a aVar = rVar.f418507g;
        SnsMethodCalculate.markEndTimeMs("getAdClickActionHandler", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        if (aVar == null || (nVar = (au3.n) aVar.invoke()) == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/item/fullcard/business/breakFrameCard/BaseBreakFrameCardAdController$setClickArea$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$setClickArea$2");
            return;
        }
        AdClickActionInfo adClickActionInfo = this.f418497e;
        if (adClickActionInfo != null) {
            adClickActionInfo.f152819a = 9;
        }
        nVar.o(adClickActionInfo, this.f418498f);
        nVar.k(view);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/item/fullcard/business/breakFrameCard/BaseBreakFrameCardAdController$setClickArea$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$setClickArea$2");
    }
}
