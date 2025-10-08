package i23;

import android.view.View;
import com.tencent.mm.plugin.luckymoney.ui.jo;
import com.tencent.mm.plugin.luckymoney.ui.voice.LuckyMoneyVoiceLayout;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class f implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyVoiceLayout f266356d;

    public f(LuckyMoneyVoiceLayout luckyMoneyVoiceLayout) {
        this.f266356d = luckyMoneyVoiceLayout;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/voice/LuckyMoneyVoiceLayout$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        LuckyMoneyVoiceLayout luckyMoneyVoiceLayout = this.f266356d;
        int i16 = luckyMoneyVoiceLayout.f138950n;
        luckyMoneyVoiceLayout.getClass();
        jo joVar = luckyMoneyVoiceLayout.f138944e;
        joVar.f138462m = 7;
        joVar.invalidateSelf();
        ie0.a.i(true, this, "com/tencent/mm/plugin/luckymoney/ui/voice/LuckyMoneyVoiceLayout$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
