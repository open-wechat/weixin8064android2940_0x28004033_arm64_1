package wd3;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletGetBulletinEvent;
import com.tencent.mm.plugin.order.ui.MallOrderRecordListUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;
import dl.i10;

/* loaded from: classes10.dex */
public class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WalletGetBulletinEvent f391245d;

    /* renamed from: e */
    public final /* synthetic */ MallOrderRecordListUI f391246e;

    public s(MallOrderRecordListUI mallOrderRecordListUI, WalletGetBulletinEvent walletGetBulletinEvent) {
        this.f391246e = mallOrderRecordListUI;
        this.f391245d = walletGetBulletinEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletGetBulletinEvent walletGetBulletinEvent = this.f391245d;
        if (x8.K0(walletGetBulletinEvent.f52297h.f213115a)) {
            m2.j("MicroMsg.WalletOrderListUI", "no bulletin data", null);
            return;
        }
        TextView textView = (TextView) this.f391246e.findViewById(R.id.af7);
        i10 i10Var = walletGetBulletinEvent.f52297h;
        r1.u0(null, textView, i10Var.f213115a, i10Var.f213116b, i10Var.f213117c);
    }
}
