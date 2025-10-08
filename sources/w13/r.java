package w13;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.luckymoney.f2f.ui.LuckyMoneyF2FQRCodeUI;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewPrepareUI;
import java.util.ArrayList;
import java.util.Collections;
import pb0.p3;

/* loaded from: classes.dex */
public class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyF2FQRCodeUI f388386d;

    public r(LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI) {
        this.f388386d = luckyMoneyF2FQRCodeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/f2f/ui/LuckyMoneyF2FQRCodeUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).ya();
        Intent intent = new Intent(this.f388386d, (Class<?>) LuckyMoneyNewPrepareUI.class);
        intent.putExtra("key_from", 2);
        LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI = this.f388386d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(luckyMoneyF2FQRCodeUI, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/f2f/ui/LuckyMoneyF2FQRCodeUI$9", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyF2FQRCodeUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(luckyMoneyF2FQRCodeUI, "com/tencent/mm/plugin/luckymoney/f2f/ui/LuckyMoneyF2FQRCodeUI$9", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28838, 0, 2, 0, 0, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/f2f/ui/LuckyMoneyF2FQRCodeUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
