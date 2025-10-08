package q35;

import android.text.method.TextKeyListener;
import android.view.View;
import com.tencent.mm.ui.search.FTSEditTextView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSEditTextView f332888d;

    public f(FTSEditTextView fTSEditTextView) {
        this.f332888d = fTSEditTextView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/search/FTSEditTextView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FTSEditTextView fTSEditTextView = this.f332888d;
        fTSEditTextView.e();
        fTSEditTextView.f196600g.setEllipsize(null);
        fTSEditTextView.f196600g.setKeyListener(new TextKeyListener(TextKeyListener.Capitalize.NONE, false));
        m mVar = fTSEditTextView.E;
        if (mVar != null) {
            mVar.onClickClearTextBtn(view);
        }
        ie0.a.h(this, "com/tencent/mm/ui/search/FTSEditTextView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
