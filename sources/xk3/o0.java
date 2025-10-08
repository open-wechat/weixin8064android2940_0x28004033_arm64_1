package xk3;

import android.view.MenuItem;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitDetailUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class o0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BankRemitDetailUI f424500d;

    public o0(BankRemitDetailUI bankRemitDetailUI) {
        this.f424500d = bankRemitDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        m2.j("MicroMsg.BankRemitDetailUI", "back press", null);
        this.f424500d.finish();
        return false;
    }
}
