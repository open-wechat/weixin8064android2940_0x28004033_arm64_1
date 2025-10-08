package w13;

import android.content.DialogInterface;
import com.tencent.mm.plugin.luckymoney.f2f.ui.LuckyMoneyF2FReceiveUI;

/* loaded from: classes6.dex */
public class b0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyF2FReceiveUI f388346d;

    public b0(LuckyMoneyF2FReceiveUI luckyMoneyF2FReceiveUI) {
        this.f388346d = luckyMoneyF2FReceiveUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f388346d.finish();
    }
}
