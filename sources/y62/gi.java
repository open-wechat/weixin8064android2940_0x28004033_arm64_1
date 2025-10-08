package y62;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.plugin.finder.view.FakeEditText;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class gi implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ti f430738d;

    public gi(ti tiVar) {
        this.f430738d = tiVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomTextController$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ti tiVar = this.f430738d;
        LiveBottomSheetPanel liveBottomSheetPanel = tiVar.f431808p;
        if (liveBottomSheetPanel != null) {
            LiveBottomSheetPanel.b(liveBottomSheetPanel, null, 1, null);
        }
        FakeEditText fakeEditText = tiVar.f431818z;
        if (fakeEditText != null) {
            if (fakeEditText != null) {
                fakeEditText.clearFocus();
            }
            InputMethodManager inputMethodManager = (InputMethodManager) fakeEditText.getContext().getSystemService("input_method");
            if (tiVar.G && inputMethodManager != null) {
                FakeEditText fakeEditText2 = tiVar.f431818z;
                inputMethodManager.hideSoftInputFromWindow(fakeEditText2 != null ? fakeEditText2.getWindowToken() : null, 0);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomTextController$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
