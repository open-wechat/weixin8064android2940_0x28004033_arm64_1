package b23;

import android.view.View;
import com.tencent.mm.plugin.luckymoney.sns.SnsLuckyMoneyPrepareUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsLuckyMoneyPrepareUI f11302d;

    public l(SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI) {
        this.f11302d = snsLuckyMoneyPrepareUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI = this.f11302d;
        View view2 = snsLuckyMoneyPrepareUI.f137077u;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$17", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$17", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        snsLuckyMoneyPrepareUI.L6();
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
