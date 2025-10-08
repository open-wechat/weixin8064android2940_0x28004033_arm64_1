package wu3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class f0 implements au3.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f417365a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f417366b;

    public f0(k0 k0Var, View view) {
        this.f417365a = k0Var;
        this.f417366b = view;
    }

    @Override // au3.l
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$onItemClick$1$1");
        SnsMethodCalculate.markStartTimeMs("access$getMOnPrepareOpenCanvasAnimListener$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        u uVar = this.f417365a.f417426f;
        SnsMethodCalculate.markEndTimeMs("access$getMOnPrepareOpenCanvasAnimListener$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        if (uVar != null) {
            uVar.a();
        }
        SnsMethodCalculate.markEndTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$onItemClick$1$1");
    }

    @Override // au3.l
    public View b() {
        SnsMethodCalculate.markStartTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$onItemClick$1$1");
        SnsMethodCalculate.markEndTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$onItemClick$1$1");
        return this.f417366b;
    }
}
