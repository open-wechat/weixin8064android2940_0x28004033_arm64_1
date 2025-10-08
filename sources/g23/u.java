package g23;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c0 f235217d;

    /* renamed from: e */
    public final /* synthetic */ int f235218e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.f0 f235219f;

    public u(c0 c0Var, int i16, kotlin.jvm.internal.f0 f0Var) {
        this.f235217d = c0Var;
        this.f235218e = i16;
        this.f235219f = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup.LayoutParams layoutParams;
        c0 c0Var = this.f235217d;
        View viewFindViewById = c0Var.findViewById(R.id.tg3);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/recommend/LuckyMoneyNewPrepareUIRecommendUIC$onKeyboardHeightChanged$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/luckymoney/ui/recommend/LuckyMoneyNewPrepareUIRecommendUIC$onKeyboardHeightChanged$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById2 = c0Var.findViewById(R.id.tg3);
        if (viewFindViewById2 != null && (layoutParams = viewFindViewById2.getLayoutParams()) != null) {
            layoutParams.height = this.f235218e;
        }
        View viewFindViewById3 = c0Var.findViewById(R.id.tg3);
        if (viewFindViewById3 != null) {
            viewFindViewById3.postDelayed(new t(c0Var, this.f235219f), 50L);
        }
    }
}
