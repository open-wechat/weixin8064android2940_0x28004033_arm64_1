package cc2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f22761d;

    public x(View view) {
        this.f22761d = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/moreaction/AnchorCommentOption$addItem$2$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f22761d;
        Context context = view2.getContext();
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b4Var.f198353c = view2.getContext().getString(R.string.nhd);
        b4Var.c();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/moreaction/AnchorCommentOption$addItem$2$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
