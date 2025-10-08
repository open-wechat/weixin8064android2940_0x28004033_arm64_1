package og4;

import android.widget.ListAdapter;
import com.tencent.mm.plugin.wallet_payu.order.ui.PayUMallOrderRecordListUI;

/* loaded from: classes10.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ PayUMallOrderRecordListUI f319483d;

    public a(PayUMallOrderRecordListUI payUMallOrderRecordListUI) {
        this.f319483d = payUMallOrderRecordListUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = PayUMallOrderRecordListUI.f171238s;
        PayUMallOrderRecordListUI payUMallOrderRecordListUI = this.f319483d;
        if (!payUMallOrderRecordListUI.f144054i) {
            payUMallOrderRecordListUI.f144051f.b();
        } else if (!payUMallOrderRecordListUI.f144058p) {
            payUMallOrderRecordListUI.f144051f.g();
            payUMallOrderRecordListUI.f144051f.setAdapter((ListAdapter) payUMallOrderRecordListUI.f144052g);
            payUMallOrderRecordListUI.f144058p = true;
        }
        payUMallOrderRecordListUI.f144052g.notifyDataSetChanged();
    }
}
