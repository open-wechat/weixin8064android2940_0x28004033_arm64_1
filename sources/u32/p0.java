package u32;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class p0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w0 f369429d;

    /* renamed from: e */
    public final /* synthetic */ sf2.y0 f369430e;

    public p0(w0 w0Var, sf2.y0 y0Var) {
        this.f369429d = w0Var;
        this.f369430e = y0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/comment/FinderCommentImageFlowConvert$bindReplyButton$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f369429d.f369527i.invoke(this.f369430e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/comment/FinderCommentImageFlowConvert$bindReplyButton$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
