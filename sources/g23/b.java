package g23;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c0 f235162d;

    public b(c0 c0Var) {
        this.f235162d = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View viewFindViewById = this.f235162d.findViewById(R.id.tg3);
        if (viewFindViewById == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/recommend/LuckyMoneyNewPrepareUIRecommendUIC$doHidePlaceOrder$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/luckymoney/ui/recommend/LuckyMoneyNewPrepareUIRecommendUIC$doHidePlaceOrder$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
