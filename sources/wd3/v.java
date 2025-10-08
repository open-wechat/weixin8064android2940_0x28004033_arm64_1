package wd3;

import android.widget.BaseAdapter;
import com.tencent.mm.plugin.order.ui.MallOrderRecordListUI;

/* loaded from: classes10.dex */
public class v extends BaseAdapter {

    /* renamed from: d */
    public final /* synthetic */ MallOrderRecordListUI f391249d;

    public v(MallOrderRecordListUI mallOrderRecordListUI) {
        this.f391249d = mallOrderRecordListUI;
    }

    @Override // android.widget.Adapter
    /* renamed from: a */
    public ud3.o getItem(int i16) {
        return (ud3.o) this.f391249d.f144053h.get(i16);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f391249d.f144053h.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x022d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0182  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r29, android.view.View r30, android.view.ViewGroup r31) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 643
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wd3.v.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }
}
