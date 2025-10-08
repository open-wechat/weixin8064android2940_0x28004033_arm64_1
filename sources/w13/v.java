package w13;

import android.view.View;
import com.tencent.mm.plugin.luckymoney.f2f.ui.LuckyMoneyF2FReceiveUI;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class v implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyF2FReceiveUI f388393d;

    public v(LuckyMoneyF2FReceiveUI luckyMoneyF2FReceiveUI) {
        this.f388393d = luckyMoneyF2FReceiveUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/f2f/ui/LuckyMoneyF2FReceiveUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LuckyMoneyF2FReceiveUI luckyMoneyF2FReceiveUI = this.f388393d;
        luckyMoneyF2FReceiveUI.f136446x.cancel();
        luckyMoneyF2FReceiveUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/f2f/ui/LuckyMoneyF2FReceiveUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
