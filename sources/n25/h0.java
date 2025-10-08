package n25;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f308458d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qn4.c f308459e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(Context context, qn4.c cVar) {
        super(1);
        this.f308458d = context;
        this.f308459e = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ku0.c it = (ku0.c) obj;
        kotlin.jvm.internal.o.g(it, "it");
        View view = it.f294052a;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue = ((Integer) arrayList.get(0)).intValue();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/ui/msgviewfactory/view/ChattingUrlView$onUpdateViewModel$1$2", "invoke", "(Lcom/tencent/mm/modelchatting/basiswidget/SourceViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/msgviewfactory/view/ChattingUrlView$onUpdateViewModel$1$2", "invoke", "(Lcom/tencent/mm/modelchatting/basiswidget/SourceViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ie0.a.f(view, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        pz4.l lVar = pz4.l.f331996a;
        Context context = this.f308458d;
        kotlin.jvm.internal.o.f(context, "$context");
        qn4.c cVar = this.f308459e;
        lVar.g(context, it, pz4.m.a(cVar));
        lVar.h(context, it, pz4.m.b(cVar));
        return oh5.f0.f319900a;
    }
}
