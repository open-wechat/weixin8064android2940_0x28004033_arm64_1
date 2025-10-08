package lz3;

import android.content.Context;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import iw1.c0;
import iw1.e0;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveItemFooter f301568d;

    public s(ImproveItemFooter improveItemFooter) {
        this.f301568d = improveItemFooter;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadWsFoldView$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/item/header/ImproveItemFooter$loadWsFoldView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_sns_ws_use_page_v3, true);
        ix3.b bVar = ix3.b.f274979a;
        ImproveItemFooter improveItemFooter = this.f301568d;
        Context context = improveItemFooter.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        pz3.a aVarB = ImproveItemFooter.b(improveItemFooter);
        bVar.a(context, aVarB != null ? aVarB.k() : null, zNa, false);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/improve/item/header/ImproveItemFooter$loadWsFoldView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadWsFoldView$3");
    }
}
