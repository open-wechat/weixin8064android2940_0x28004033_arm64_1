package b23;

import android.view.View;
import com.tencent.mm.plugin.luckymoney.model.z4;
import com.tencent.mm.plugin.luckymoney.sns.SnsLuckyMoneyPrepareUI;
import com.tencent.mm.plugin.report.service.g0;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsLuckyMoneyPrepareUI f11301d;

    public k(SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI) {
        this.f11301d = snsLuckyMoneyPrepareUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g0 g0Var = g0.INSTANCE;
        int i16 = SnsLuckyMoneyPrepareUI.f137066J;
        SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI = this.f11301d;
        g0Var.c(11701, 4, 0, 0, Integer.valueOf(snsLuckyMoneyPrepareUI.N6()), 6);
        z4.o(snsLuckyMoneyPrepareUI, 2, snsLuckyMoneyPrepareUI.A, snsLuckyMoneyPrepareUI.D, false);
        snsLuckyMoneyPrepareUI.f137077u.postDelayed(new j(this), 100L);
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
