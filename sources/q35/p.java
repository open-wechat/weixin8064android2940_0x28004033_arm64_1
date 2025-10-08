package q35;

import android.view.View;
import com.tencent.mm.ui.search.FTSSearchView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FTSSearchView f332898d;

    public p(FTSSearchView fTSSearchView) {
        this.f332898d = fTSSearchView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/search/FTSSearchView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v vVar = this.f332898d.f196627p;
        if (vVar != null) {
            vVar.onClickBackBtn(view);
        }
        ie0.a.h(this, "com/tencent/mm/ui/search/FTSSearchView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
