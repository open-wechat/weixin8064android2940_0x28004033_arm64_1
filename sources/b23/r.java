package b23;

import android.view.View;
import com.tencent.mm.plugin.luckymoney.sns.SnsLuckyMoneyPrepareUI;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsLuckyMoneyPrepareUI f11315d;

    public r(SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI) {
        this.f11315d = snsLuckyMoneyPrepareUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$20", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f11315d.hideTenpayKB();
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$20", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
