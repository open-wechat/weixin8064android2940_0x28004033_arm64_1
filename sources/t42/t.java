package t42;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f361237d;

    /* renamed from: e */
    public final /* synthetic */ y42.l0 f361238e;

    /* renamed from: f */
    public final /* synthetic */ f1 f361239f;

    public t(c75.s0 s0Var, y42.l0 l0Var, f1 f1Var) {
        this.f361237d = s0Var;
        this.f361238e = l0Var;
        this.f361239f = f1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver$onBindView$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y42.t2 t2Var = y42.t2.f429717a;
        c75.s0 s0Var = this.f361237d;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        t2Var.f(context, this.f361238e, 1, s0Var);
        f1.H(this.f361239f, s0Var, fk2.y2.f230700e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver$onBindView$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
