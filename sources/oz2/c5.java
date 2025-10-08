package oz2;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class c5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i5 f323288d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(i5 i5Var, Continuation continuation) {
        super(2, continuation);
        this.f323288d = i5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c5(this.f323288d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c5 c5Var = (c5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        c5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        i5 i5Var = this.f323288d;
        i5Var.f323337u.append((CharSequence) (" (" + i5Var.A.size() + ')'));
        TextView textView = (TextView) ((oh5.n) i5Var.f323340x).getValue();
        if (textView != null) {
            textView.setText(i5Var.f323337u);
        }
        View view = (View) ((oh5.n) i5Var.f323339w).getValue();
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/label/ui/LabelDetailDialog$initView$2$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/label/ui/LabelDetailDialog$initView$2$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ((x4) ((oh5.n) i5Var.B).getValue()).notifyDataSetChanged();
        return oh5.f0.f319900a;
    }
}
