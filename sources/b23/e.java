package b23;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.plugin.luckymoney.sns.SnsLuckyMoneyPrepareUI;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyMyRecordUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class e implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsLuckyMoneyPrepareUI f11295d;

    public e(SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI) {
        this.f11295d = snsLuckyMoneyPrepareUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent = new Intent();
        intent.setClass(this.f11295d.getContext(), LuckyMoneyMyRecordUI.class);
        intent.putExtra("key_type", 1);
        SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI = this.f11295d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(snsLuckyMoneyPrepareUI, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$11", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        snsLuckyMoneyPrepareUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(snsLuckyMoneyPrepareUI, "com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$11", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
