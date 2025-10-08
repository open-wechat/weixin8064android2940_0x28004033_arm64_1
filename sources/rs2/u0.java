package rs2;

import android.view.View;
import com.tencent.mm.plugin.fts.ui.q2;
import com.tencent.mm.plugin.fts.ui.r2;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class u0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f349162d;

    public u0(b1 b1Var) {
        this.f349162d = b1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/item/FTSRelevantSearchDataItem$FTSRelevantSearchViewItem$inflateView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q2 q2Var = r2.f129844a;
        kotlin.jvm.internal.o.d(view);
        b1 b1Var = this.f349162d;
        String strG = b1Var.g();
        kotlin.jvm.internal.o.f(strG, "getQuery(...)");
        q2Var.a(view, strG, b1Var.f348982t);
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/item/FTSRelevantSearchDataItem$FTSRelevantSearchViewItem$inflateView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
