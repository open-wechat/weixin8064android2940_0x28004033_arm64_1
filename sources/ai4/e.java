package ai4;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.search.FTSEditTextView;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ View f3661d;

    public e(View view) {
        this.f3661d = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/websearch/tagsearch/ui/TagSearchDialog$initContentView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f3661d;
        FTSEditTextView fTSEditTextView = (FTSEditTextView) view2.findViewById(R.id.gfl);
        if (fTSEditTextView != null) {
            fTSEditTextView.m();
        }
        FTSEditTextView fTSEditTextView2 = (FTSEditTextView) view2.findViewById(R.id.gfl);
        if (fTSEditTextView2 != null) {
            fTSEditTextView2.r();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/websearch/tagsearch/ui/TagSearchDialog$initContentView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
