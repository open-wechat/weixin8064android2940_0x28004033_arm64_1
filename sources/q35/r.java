package q35;

import android.view.View;
import com.tencent.mm.ui.search.FTSSearchView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FTSSearchView f332900d;

    public r(FTSSearchView fTSSearchView) {
        this.f332900d = fTSSearchView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/search/FTSSearchView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FTSSearchView fTSSearchView = this.f332900d;
        fTSSearchView.f196622h.m();
        fTSSearchView.f196622h.s();
        ie0.a.h(this, "com/tencent/mm/ui/search/FTSSearchView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
