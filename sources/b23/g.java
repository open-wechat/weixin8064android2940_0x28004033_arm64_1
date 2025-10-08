package b23;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.luckymoney.sns.SnsLuckyMoneyPrepareUI;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyCanShareListUI;
import com.tencent.mm.plugin.report.service.g0;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsLuckyMoneyPrepareUI f11296d;

    public g(SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI) {
        this.f11296d = snsLuckyMoneyPrepareUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g0 g0Var = g0.INSTANCE;
        int i16 = SnsLuckyMoneyPrepareUI.f137066J;
        SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI = this.f11296d;
        g0Var.c(11701, 4, 0, 0, Integer.valueOf(snsLuckyMoneyPrepareUI.N6()), 9);
        Intent intent = new Intent();
        intent.setClass(snsLuckyMoneyPrepareUI.getContext(), LuckyMoneyCanShareListUI.class);
        SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI2 = this.f11296d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(snsLuckyMoneyPrepareUI2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$13", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        snsLuckyMoneyPrepareUI2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(snsLuckyMoneyPrepareUI2, "com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$13", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
