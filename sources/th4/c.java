package th4;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.search.FTSEditTextView;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f364584d;

    public c(View view) {
        this.f364584d = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/websearch/emojisearch/ui/EmojiSearchDialog$initContentView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f364584d;
        FTSEditTextView fTSEditTextView = (FTSEditTextView) view2.findViewById(R.id.gfl);
        if (fTSEditTextView != null) {
            fTSEditTextView.m();
        }
        FTSEditTextView fTSEditTextView2 = (FTSEditTextView) view2.findViewById(R.id.gfl);
        if (fTSEditTextView2 != null) {
            fTSEditTextView2.r();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/websearch/emojisearch/ui/EmojiSearchDialog$initContentView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
