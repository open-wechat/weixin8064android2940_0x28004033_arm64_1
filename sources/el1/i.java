package el1;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.brandservice.ui.widget.MPCollapseTextLayout;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.neattextview.textview.layout.NeatLayout;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MPCollapseTextLayout f221987d;

    public i(MPCollapseTextLayout mPCollapseTextLayout, int i16, e eVar) {
        this.f221987d = mPCollapseTextLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/brandservice/ui/widget/MPCollapseTextLayout$processContent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MPCollapseTextLayout mPCollapseTextLayout = this.f221987d;
        if (mPCollapseTextLayout.f89216e) {
            mPCollapseTextLayout.a(mPCollapseTextLayout.f89218g);
            mPCollapseTextLayout.b(mPCollapseTextLayout.f89231w);
        } else {
            MMNeat7extView mMNeat7extView = mPCollapseTextLayout.f89220i;
            if (mMNeat7extView != null) {
                mMNeat7extView.setMaxLines(Integer.MAX_VALUE);
            }
            TextView textView = mPCollapseTextLayout.f89221m;
            if (textView != null) {
                textView.setMaxLines(Integer.MAX_VALUE);
            }
            MMNeat7extView mMNeat7extView2 = mPCollapseTextLayout.f89220i;
            rb5.a aVarI = mMNeat7extView2 != null ? mMNeat7extView2.i(mPCollapseTextLayout.f89231w, Integer.MAX_VALUE) : null;
            mPCollapseTextLayout.d(aVarI, mPCollapseTextLayout.f89231w, aVarI != null ? ((NeatLayout) aVarI).L : 0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/brandservice/ui/widget/MPCollapseTextLayout$processContent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
