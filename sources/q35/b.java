package q35;

import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.ui.search.FTSEditTextView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class b implements View.OnKeyListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSEditTextView f332882d;

    public b(FTSEditTextView fTSEditTextView) {
        this.f332882d = fTSEditTextView;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i16, KeyEvent keyEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(keyEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/search/FTSEditTextView$1", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z", this, array);
        if (keyEvent.getAction() == 0 && 67 == i16) {
            FTSEditTextView fTSEditTextView = this.f332882d;
            int selectionStart = fTSEditTextView.f196600g.getSelectionStart();
            int selectionEnd = fTSEditTextView.f196600g.getSelectionEnd();
            if (selectionStart == 0 && selectionEnd == 0 && ((ArrayList) fTSEditTextView.f196601h).size() > 0 && fTSEditTextView.f196609s) {
                ((ArrayList) fTSEditTextView.f196601h).remove(((ArrayList) r8).size() - 1);
                fTSEditTextView.v();
                FTSEditTextView.a(fTSEditTextView);
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/search/FTSEditTextView$1", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
        return false;
    }
}
