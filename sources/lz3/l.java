package lz3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.autogen.events.SnsFinderPostEvent;
import com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import dl.ov;
import java.util.ArrayList;
import pq3.w3;

/* loaded from: classes4.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ImproveItemFooter f301558d;

    /* renamed from: e */
    public final /* synthetic */ int f301559e;

    /* renamed from: f */
    public final /* synthetic */ nz3.p f301560f;

    public l(ImproveItemFooter improveItemFooter, int i16, nz3.p pVar) {
        this.f301558d = improveItemFooter;
        this.f301559e = i16;
        this.f301560f = pVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadFinderPostView$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/item/header/ImproveItemFooter$loadFinderPostView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsFinderPostEvent snsFinderPostEvent = new SnsFinderPostEvent();
        ImproveItemFooter improveItemFooter = this.f301558d;
        Context context = improveItemFooter.getContext();
        ov ovVar = snsFinderPostEvent.f52148g;
        ovVar.f213791b = context;
        int i17 = this.f301559e;
        if (i17 == 37 || i17 == 36) {
            w3 w3Var = w3.f330104d;
            i16 = 2;
        } else {
            w3 w3Var2 = w3.f330104d;
            i16 = 0;
        }
        ovVar.f213790a = i16;
        ovVar.f213792c = this.f301560f.g1();
        snsFinderPostEvent.e();
        ah0.v.T(700L, new k(improveItemFooter));
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/improve/item/header/ImproveItemFooter$loadFinderPostView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadFinderPostView$1");
    }
}
