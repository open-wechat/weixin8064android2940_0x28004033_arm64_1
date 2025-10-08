package tw4;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.ui.base.MMGridPaperGridView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class w2 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MMGridPaperGridView f367857d;

    public w2(MMGridPaperGridView mMGridPaperGridView) {
        this.f367857d = mMGridPaperGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/MMGridPaperGridView$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        MMGridPaperGridView mMGridPaperGridView = this.f367857d;
        v2 v2Var = mMGridPaperGridView.f185827n;
        if (v2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMGridPaperGridView", "on item click, but main adapter is null", null);
            ie0.a.h(this, "com/tencent/mm/ui/base/MMGridPaperGridView$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
        } else {
            int i17 = mMGridPaperGridView.f185823g;
            v2Var.getClass();
            ie0.a.h(this, "com/tencent/mm/ui/base/MMGridPaperGridView$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
        }
    }
}
