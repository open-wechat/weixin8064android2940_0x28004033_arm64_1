package wd3;

import com.tencent.mm.plugin.order.ui.MallOrderRecordListUI;
import tw4.f4;

/* loaded from: classes10.dex */
public class r implements f4 {

    /* renamed from: a */
    public final /* synthetic */ MallOrderRecordListUI f391244a;

    public r(MallOrderRecordListUI mallOrderRecordListUI) {
        this.f391244a = mallOrderRecordListUI;
    }

    @Override // tw4.f4
    public void onLoadMore() {
        MallOrderRecordListUI mallOrderRecordListUI = this.f391244a;
        if (mallOrderRecordListUI.f144059q) {
            return;
        }
        mallOrderRecordListUI.f144059q = true;
        mallOrderRecordListUI.f144056n += 10;
        mallOrderRecordListUI.N6();
    }
}
