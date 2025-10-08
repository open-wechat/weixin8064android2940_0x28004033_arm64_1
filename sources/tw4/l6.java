package tw4;

import android.view.View;
import com.tencent.mm.ui.base.MMTagPanel;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class l6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMTagPanel f367720d;

    public l6(MMTagPanel mMTagPanel) {
        this.f367720d = mMTagPanel;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/MMTagPanel$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MMTagPanel mMTagPanel = this.f367720d;
        mMTagPanel.h();
        t6 t6Var = mMTagPanel.C;
        if (t6Var != null) {
            t6Var.c();
        }
        ie0.a.h(this, "com/tencent/mm/ui/base/MMTagPanel$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
