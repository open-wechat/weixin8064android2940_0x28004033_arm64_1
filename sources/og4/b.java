package og4;

import com.tencent.mm.plugin.wallet_payu.order.ui.PayUMallOrderRecordListUI;

/* loaded from: classes10.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ PayUMallOrderRecordListUI f319484d;

    public b(PayUMallOrderRecordListUI payUMallOrderRecordListUI) {
        this.f319484d = payUMallOrderRecordListUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = PayUMallOrderRecordListUI.f171238s;
        this.f319484d.f144052g.notifyDataSetChanged();
    }
}
