package re2;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c0 f344621d;

    public u(c0 c0Var) {
        this.f344621d = c0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, NumberFormatException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/bubble/FinderLiveLotteryBubbleViewCallback$applyBundle$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a aVar = this.f344621d.f344567i;
        if (aVar != null) {
            ((s) aVar).o();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/bubble/FinderLiveLotteryBubbleViewCallback$applyBundle$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
