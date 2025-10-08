package in;

import android.content.Context;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a05.c f271186d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hl.j0 f271187e;

    public p(a05.c cVar, hl.j0 j0Var) {
        this.f271186d = cVar;
        this.f271187e = j0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatting/viewfactory/ChattingFunctionGuideItemView$onUpdateViewModel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("onClick, viewModel: ");
        a05.c cVar = this.f271186d;
        sb6.append(cVar);
        m2.j("MicroMsg.ChattingFunctionGuideItemView", sb6.toString(), null);
        String str = cVar.f104f;
        if (str != null) {
            if (!(wk5.n0.q0(str).toString().length() > 0)) {
                str = null;
            }
            if (str != null) {
                p70.i iVar = (p70.i) bv4.n0.c(p70.i.class);
                Context context = this.f271187e.f262710a.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                ((xt.c0) iVar).Ia(context, str, null);
                ie0.a.h(this, "com/tencent/mm/chatting/viewfactory/ChattingFunctionGuideItemView$onUpdateViewModel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
        }
        ie0.a.h(this, "com/tencent/mm/chatting/viewfactory/ChattingFunctionGuideItemView$onUpdateViewModel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
