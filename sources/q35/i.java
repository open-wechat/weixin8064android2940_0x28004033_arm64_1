package q35;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.search.FTSEditTextView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSEditTextView f332891d;

    public i(FTSEditTextView fTSEditTextView) {
        this.f332891d = fTSEditTextView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/search/FTSEditTextView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = view.getId() == R.id.nvv ? 0 : view.getId() == R.id.nvz ? 1 : view.getId() == R.id.f43403nw3 ? 2 : -1;
        FTSEditTextView fTSEditTextView = this.f332891d;
        m mVar = fTSEditTextView.E;
        if (mVar != null && i16 >= 0) {
            mVar.X4(i16, (w) ((ArrayList) fTSEditTextView.f196601h).get(i16));
        }
        ie0.a.h(this, "com/tencent/mm/ui/search/FTSEditTextView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
