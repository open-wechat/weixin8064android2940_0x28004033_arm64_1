package u32;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class v0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w0 f369509d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f369510e;

    public v0(w0 w0Var, c75.s0 s0Var) {
        this.f369509d = w0Var;
        this.f369510e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/comment/FinderCommentImageFlowConvert$onCreateViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l lVar = this.f369509d.f369527i;
        Object obj = this.f369510e.f20435i;
        kotlin.jvm.internal.o.f(obj, "getAssociatedObject(...)");
        lVar.invoke(obj);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/comment/FinderCommentImageFlowConvert$onCreateViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
