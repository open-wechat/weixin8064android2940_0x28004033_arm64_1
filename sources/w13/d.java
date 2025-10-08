package w13;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.luckymoney.f2f.ui.LuckyMoneyF2FQRCodeUI;
import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes13.dex */
public class d implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyF2FQRCodeUI f388350d;

    public d(LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI) {
        this.f388350d = luckyMoneyF2FQRCodeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI = this.f388350d;
        luckyMoneyF2FQRCodeUI.C = new i1((Context) luckyMoneyF2FQRCodeUI, 1, false);
        i1 i1Var = luckyMoneyF2FQRCodeUI.C;
        i1Var.f198461i = luckyMoneyF2FQRCodeUI.Y;
        i1Var.f198469q = luckyMoneyF2FQRCodeUI.Z;
        i1Var.u();
        return true;
    }
}
