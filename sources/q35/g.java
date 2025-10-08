package q35;

import android.view.View;
import com.tencent.mm.ui.search.FTSEditTextView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSEditTextView f332889d;

    public g(FTSEditTextView fTSEditTextView) {
        this.f332889d = fTSEditTextView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/search/FTSEditTextView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FTSEditTextView fTSEditTextView = this.f332889d;
        k kVar = fTSEditTextView.B;
        if (kVar != null) {
            kVar.a4(fTSEditTextView.f196615y);
        }
        ie0.a.h(this, "com/tencent/mm/ui/search/FTSEditTextView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
