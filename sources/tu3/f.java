package tu3;

import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.storage.i0;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public final class f implements com.tencent.mm.plugin.sns.ui.widget.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseTimeLineItem.BaseViewHolder f367040a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f367041b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i0 f367042c;

    public f(BaseTimeLineItem.BaseViewHolder baseViewHolder, k kVar, i0 i0Var) {
        this.f367040a = baseViewHolder;
        this.f367041b = kVar;
        this.f367042c = i0Var;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.f
    public void a(boolean z16, Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$fillItem$4$bindComponentModel$1");
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$fillItem$4$bindComponentModel$1");
        a aVar = (a) this.f367040a;
        k kVar = this.f367041b;
        int i16 = 233;
        aVar.f(is4.a.b(k.G(kVar), 233));
        aVar.e(is4.a.b(k.G(kVar), 132));
        i0 i0Var = this.f367042c;
        if (i0Var.b() == 1) {
            aVar.f(is4.a.b(k.G(kVar), 248));
            aVar.e(is4.a.b(k.G(kVar), 140));
            i16 = 248;
        }
        ViewGroup viewGroupM = kVar.M();
        int width = viewGroupM != null ? viewGroupM.getWidth() : 0;
        if (width != 0 && width < is4.a.b(k.G(kVar), i16)) {
            aVar.f(width);
            aVar.e((int) ((aVar.d() * 132.0f) / 233.0f));
            SnsMethodCalculate.markStartTimeMs("access$getMViewLogic$p", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
            a0 a0Var = kVar.A;
            SnsMethodCalculate.markEndTimeMs("access$getMViewLogic$p", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
            if (a0Var != null) {
                a0Var.k(i0Var, new e(kVar));
            }
        }
        SnsMethodCalculate.markStartTimeMs("getMMediaObj", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        q84 q84Var = kVar.f367050v;
        SnsMethodCalculate.markEndTimeMs("getMMediaObj", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        kVar.I(aVar, q84Var);
        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$fillItem$4$bindComponentModel$1");
        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$fillItem$4$bindComponentModel$1");
    }
}
