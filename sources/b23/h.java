package b23;

import android.view.View;
import com.tencent.mm.plugin.luckymoney.model.k5;
import com.tencent.mm.plugin.luckymoney.sns.SnsLuckyMoneyPrepareUI;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k5 f11297d;

    /* renamed from: e */
    public final /* synthetic */ SnsLuckyMoneyPrepareUI f11298e;

    public h(SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI, k5 k5Var) {
        this.f11298e = snsLuckyMoneyPrepareUI;
        this.f11297d = k5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        r1.Y(this.f11298e.getContext(), this.f11297d.f136746o, false);
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
