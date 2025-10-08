package tw4;

import android.view.View;
import com.tencent.mm.ui.base.MMViewPager;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class x7 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ MMViewPager f367871d;

    public x7(MMViewPager mMViewPager) {
        this.f367871d = mMViewPager;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/MMViewPager$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        b8 b8Var = this.f367871d.H;
        if (b8Var != null) {
            b8Var.a();
        }
        ie0.a.i(true, this, "com/tencent/mm/ui/base/MMViewPager$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
