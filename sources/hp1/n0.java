package hp1;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletGetBulletinEvent;
import com.tencent.mm.plugin.collect.ui.CollectMainUI;
import com.tencent.mm.sdk.platformtools.x8;
import dl.i10;

/* loaded from: classes10.dex */
public class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletGetBulletinEvent f264018d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CollectMainUI f264019e;

    public n0(CollectMainUI collectMainUI, WalletGetBulletinEvent walletGetBulletinEvent) {
        this.f264019e = collectMainUI;
        this.f264018d = walletGetBulletinEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletGetBulletinEvent walletGetBulletinEvent = this.f264018d;
        if (x8.K0(walletGetBulletinEvent.f52297h.f213115a)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CollectMainUI", "no bulletin data", null);
            return;
        }
        TextView textView = (TextView) this.f264019e.findViewById(R.id.af7);
        i10 i10Var = walletGetBulletinEvent.f52297h;
        com.tencent.mm.wallet_core.ui.r1.u0(null, textView, i10Var.f213115a, i10Var.f213116b, i10Var.f213117c);
    }
}
