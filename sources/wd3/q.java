package wd3;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.order.ui.MallOrderRecordListUI;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes10.dex */
public class q implements AdapterView.OnItemLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallOrderRecordListUI f391243d;

    public q(MallOrderRecordListUI mallOrderRecordListUI) {
        this.f391243d = mallOrderRecordListUI;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        MallOrderRecordListUI mallOrderRecordListUI = this.f391243d;
        if (i16 >= ((ArrayList) mallOrderRecordListUI.f144053h).size()) {
            return true;
        }
        e1.g(mallOrderRecordListUI, mallOrderRecordListUI.getResources().getString(R.string.kt9), null, mallOrderRecordListUI.getResources().getString(R.string.t0), new p(this, i16));
        return true;
    }
}
