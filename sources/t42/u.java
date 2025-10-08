package t42;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f361269d;

    /* renamed from: e */
    public final /* synthetic */ y42.l0 f361270e;

    /* renamed from: f */
    public final /* synthetic */ f1 f361271f;

    public u(c75.s0 s0Var, y42.l0 l0Var, f1 f1Var) {
        this.f361269d = s0Var;
        this.f361270e = l0Var;
        this.f361271f = f1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver$onBindView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y42.t2 t2Var = y42.t2.f429717a;
        c75.s0 s0Var = this.f361269d;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        t2Var.f(context, this.f361270e, 1, s0Var);
        f1.H(this.f361271f, s0Var, fk2.y2.f230701f);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver$onBindView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
