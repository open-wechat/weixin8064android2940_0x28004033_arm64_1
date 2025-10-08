package xf4;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class c2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d2 f423029d;

    public c2(d2 d2Var) {
        this.f423029d = d2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        d2 d2Var = this.f423029d;
        ViewGroup.LayoutParams layoutParams = d2Var.f423037e.f423047a.f170703i.getLayoutParams();
        layoutParams.height = d2Var.f423037e.f423047a.f170702h.getHeight();
        layoutParams.width = d2Var.f423037e.f423047a.f170702h.getWidth();
        d2Var.f423037e.f423047a.f170703i.setLayoutParams(layoutParams);
        View viewFindViewById = d2Var.f423037e.f423047a.findViewById(R.id.kks);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/view/WalletSuccPageAwardWidget$6$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/wallet_core/ui/view/WalletSuccPageAwardWidget$6$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = d2Var.f423037e.f423047a.findViewById(R.id.kkt);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet_core/ui/view/WalletSuccPageAwardWidget$6$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/wallet_core/ui/view/WalletSuccPageAwardWidget$6$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
