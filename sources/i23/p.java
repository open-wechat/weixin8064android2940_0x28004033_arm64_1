package i23;

import android.view.View;
import com.tencent.mm.plugin.luckymoney.ui.voice.LuckyMoneyVoiceTransLayout;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class p implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyVoiceTransLayout f266367d;

    public p(LuckyMoneyVoiceTransLayout luckyMoneyVoiceTransLayout) {
        this.f266367d = luckyMoneyVoiceTransLayout;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/voice/LuckyMoneyVoiceTransLayout$onLongClickListener$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        LuckyMoneyVoiceTransLayout luckyMoneyVoiceTransLayout = this.f266367d;
        luckyMoneyVoiceTransLayout.getCurrentState();
        luckyMoneyVoiceTransLayout.f138958s = true;
        ie0.a.i(true, this, "com/tencent/mm/plugin/luckymoney/ui/voice/LuckyMoneyVoiceTransLayout$onLongClickListener$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
