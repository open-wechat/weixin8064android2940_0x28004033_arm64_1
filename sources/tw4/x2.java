package tw4;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.ui.base.MMGridPaperGridView;

/* loaded from: classes7.dex */
public class x2 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ MMGridPaperGridView f367866d;

    public x2(MMGridPaperGridView mMGridPaperGridView) {
        this.f367866d = mMGridPaperGridView;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        MMGridPaperGridView mMGridPaperGridView = this.f367866d;
        v2 v2Var = mMGridPaperGridView.f185827n;
        if (v2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMGridPaperGridView", "on item long click, but main adapter is null", null);
            return false;
        }
        int i17 = mMGridPaperGridView.f185823g;
        v2Var.getClass();
        return false;
    }
}
