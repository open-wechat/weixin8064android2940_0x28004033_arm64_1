package tw4;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.ui.base.MMTagPanel;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class n6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMTagPanel f367734d;

    public n6(MMTagPanel mMTagPanel) {
        this.f367734d = mMTagPanel;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/MMTagPanel$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MMTagPanel mMTagPanel = this.f367734d;
        boolean z16 = mMTagPanel.f185984n;
        if (mMTagPanel.f185984n) {
            mMTagPanel.h();
            mMTagPanel.F.requestFocus();
            MMEditText mMEditText = mMTagPanel.F;
            mMEditText.setSelection(mMEditText.getText().length());
            ((InputMethodManager) mMTagPanel.getContext().getSystemService("input_method")).showSoftInput(mMTagPanel.F, 0);
            t6 t6Var = mMTagPanel.C;
            if (t6Var != null) {
                t6Var.c();
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/base/MMTagPanel$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
