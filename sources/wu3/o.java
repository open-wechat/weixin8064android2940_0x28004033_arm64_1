package wu3;

import com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;

/* loaded from: classes4.dex */
public final class o implements u {

    /* renamed from: a */
    public final /* synthetic */ AdLookbookCardTimelineItem f417459a;

    public o(AdLookbookCardTimelineItem adLookbookCardTimelineItem) {
        this.f417459a = adLookbookCardTimelineItem;
    }

    @Override // wu3.u
    public void a() {
        com.tencent.mm.plugin.sns.ui.listener.i iVar;
        SnsMethodCalculate.markStartTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem$mOpenCanvasAnimPrepareListener$1");
        SnsMethodCalculate.markStartTimeMs("access$getAdapter$p$s-1334340689", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
        AdLookbookCardTimelineItem adLookbookCardTimelineItem = this.f417459a;
        pp ppVar = adLookbookCardTimelineItem.f159344h;
        SnsMethodCalculate.markEndTimeMs("access$getAdapter$p$s-1334340689", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
        if (ppVar != null && (iVar = ppVar.f160248f) != null) {
            adLookbookCardTimelineItem.getClass();
            SnsMethodCalculate.markStartTimeMs("getMViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
            n nVar = adLookbookCardTimelineItem.f153486t;
            SnsMethodCalculate.markEndTimeMs("getMViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem");
            iVar.Q(nVar, null);
        }
        SnsMethodCalculate.markEndTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem$mOpenCanvasAnimPrepareListener$1");
    }
}
