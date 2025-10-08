package w13;

import android.view.MenuItem;
import com.tencent.mm.plugin.luckymoney.f2f.ui.LuckyMoneyF2FQRCodeUI;

/* loaded from: classes12.dex */
public class c implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyF2FQRCodeUI f388347d;

    public c(LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI) {
        this.f388347d = luckyMoneyF2FQRCodeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f388347d.finish();
        return true;
    }
}
