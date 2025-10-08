package wd3;

import com.tencent.mm.plugin.order.ui.MallOrderRecordListUI;

/* loaded from: classes10.dex */
public class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MallOrderRecordListUI f391248d;

    public u(MallOrderRecordListUI mallOrderRecordListUI) {
        this.f391248d = mallOrderRecordListUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f391248d.f144052g.notifyDataSetChanged();
    }
}
