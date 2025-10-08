package b23;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.luckymoney.sns.SnsLuckyMoneyPrepareUI;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyIndexUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SnsLuckyMoneyPrepareUI f11294d;

    public d(SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI) {
        this.f11294d = snsLuckyMoneyPrepareUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        Intent intent = new Intent();
        SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI = this.f11294d;
        intent.setClass(snsLuckyMoneyPrepareUI.getContext(), LuckyMoneyIndexUI.class);
        intent.addFlags(67108864);
        AppCompatActivity context = snsLuckyMoneyPrepareUI.getContext();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$10", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$10", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        snsLuckyMoneyPrepareUI.finish();
    }
}
