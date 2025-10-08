package wd3;

import android.widget.ListAdapter;
import com.tencent.mm.plugin.order.ui.MallOrderRecordListUI;

/* loaded from: classes10.dex */
public class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MallOrderRecordListUI f391247d;

    public t(MallOrderRecordListUI mallOrderRecordListUI) {
        this.f391247d = mallOrderRecordListUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        MallOrderRecordListUI mallOrderRecordListUI = this.f391247d;
        if (!mallOrderRecordListUI.f144054i) {
            mallOrderRecordListUI.f144051f.b();
        } else if (!mallOrderRecordListUI.f144058p) {
            mallOrderRecordListUI.f144051f.g();
            mallOrderRecordListUI.f144051f.setAdapter((ListAdapter) mallOrderRecordListUI.f144052g);
            mallOrderRecordListUI.f144058p = true;
        }
        mallOrderRecordListUI.f144052g.notifyDataSetChanged();
    }
}
