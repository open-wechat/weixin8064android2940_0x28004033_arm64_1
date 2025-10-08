package ps2;

import android.view.View;
import com.tencent.mm.plugin.fts.ui.q2;
import com.tencent.mm.plugin.fts.ui.r2;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f330566d;

    public w(b0 b0Var) {
        this.f330566d = b0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/hotsearch/uic/FTSRelevantSearchFooterUIC$getFooter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q2 q2Var = r2.f129844a;
        kotlin.jvm.internal.o.d(view);
        b0 b0Var = this.f330566d;
        q2Var.a(view, b0Var.f330509e, b0Var.f330515n);
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/hotsearch/uic/FTSRelevantSearchFooterUIC$getFooter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
