package p52;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import tw4.u7;

/* loaded from: classes.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f324420d;

    public b(View view) {
        this.f324420d = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/gallery/convert/MaskUILogic$refresh$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f324420d;
        u7.g(view2.getContext(), view2.getContext().getString(R.string.elc));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/gallery/convert/MaskUILogic$refresh$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
