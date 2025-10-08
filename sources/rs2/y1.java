package rs2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.fts.ui.FTSWXPayNotifyUI;
import com.tencent.mm.plugin.fts.ui.h3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class y1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f349196d;

    public y1(a2 a2Var, Context context) {
        this.f349196d = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/item/FTSWXPayRelatedFuncDataItem$FTSWXPayServiceNotifyContentViewItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.FTSWXPayRelatedFuncDataItem", "on click more result cell", null);
        Context context = this.f349196d;
        if (context instanceof FTSWXPayNotifyUI) {
            h3 h3Var = ((FTSWXPayNotifyUI) context).f129686u;
            h3Var.p(h3Var.f129771v + 1);
            h3Var.f129771v = 0;
            h3Var.f129770u = false;
            h3Var.c();
            h3Var.notifyDataSetChanged();
            h3Var.l(h3Var.f129714g, true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/item/FTSWXPayRelatedFuncDataItem$FTSWXPayServiceNotifyContentViewItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
