package cc2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class s4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f22630d;

    public s4(View view) {
        this.f22630d = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/moreaction/AssistantCommentOption$addItem$2$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f22630d;
        Context context = view2.getContext();
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b4Var.f198353c = view2.getContext().getString(R.string.nhd);
        b4Var.c();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/moreaction/AssistantCommentOption$addItem$2$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
