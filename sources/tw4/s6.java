package tw4;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.ui.base.MMTagPanel;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class s6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMTagPanel f367791d;

    public s6(MMTagPanel mMTagPanel) {
        this.f367791d = mMTagPanel;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/MMTagPanel$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int iIntValue = ((Integer) view.getTag()).intValue();
        MMTagPanel mMTagPanel = this.f367791d;
        if (iIntValue == 0) {
            mMTagPanel.u((TextView) view, true, false);
            if (mMTagPanel.C != null) {
                view.post(new p6(this, view));
            }
        } else if (!mMTagPanel.f185984n || mMTagPanel.f185986p) {
            mMTagPanel.u((TextView) view, false, false);
            if (mMTagPanel.C != null) {
                view.post(new q6(this, view));
            }
        } else {
            b7 b7Var = mMTagPanel.f185996z;
            if (b7Var == null) {
                mMTagPanel.f185996z = MMTagPanel.b(mMTagPanel, ((TextView) view).getText().toString());
                b7 b7Var2 = mMTagPanel.f185996z;
                if (b7Var2 != null) {
                    mMTagPanel.u(b7Var2.f367584b, false, true);
                }
            } else if (b7Var.f367584b == view) {
                mMTagPanel.f185996z = null;
                mMTagPanel.u((TextView) view, false, false);
                if (mMTagPanel.C != null) {
                    view.post(new r6(this, view));
                }
            } else {
                mMTagPanel.h();
                mMTagPanel.f185996z = MMTagPanel.b(mMTagPanel, ((TextView) view).getText().toString());
                b7 b7Var3 = mMTagPanel.f185996z;
                if (b7Var3 != null) {
                    mMTagPanel.u(b7Var3.f367584b, false, true);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/base/MMTagPanel$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
