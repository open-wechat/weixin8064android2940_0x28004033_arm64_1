package fw4;

import android.content.res.Resources;
import android.view.View;
import android.widget.EditText;
import com.tencent.mm.ui.anim.RepairerSharedElementDemo2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerSharedElementDemo2 f233957d;

    public n(RepairerSharedElementDemo2 repairerSharedElementDemo2) {
        this.f233957d = repairerSharedElementDemo2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/anim/RepairerSharedElementDemo2$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RepairerSharedElementDemo2 repairerSharedElementDemo2 = this.f233957d;
        repairerSharedElementDemo2.O6(Integer.parseInt(((EditText) ((oh5.n) repairerSharedElementDemo2.f185563h).getValue()).getText().toString()));
        ie0.a.h(this, "com/tencent/mm/ui/anim/RepairerSharedElementDemo2$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
