package t42;

import android.view.View;
import java.util.ArrayList;
import wq4.mv0;

/* loaded from: classes2.dex */
public final class l0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f361057d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f361058e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ mv0 f361059f;

    public l0(f1 f1Var, c75.s0 s0Var, mv0 mv0Var) {
        this.f361057d = f1Var;
        this.f361058e = s0Var;
        this.f361059f = mv0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver$showCard$10$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        fk2.z2 z2Var = fk2.z2.f230713g;
        f1 f1Var = this.f361057d;
        f1Var.f360898s1 = z2Var;
        f1Var.O(this.f361058e, true, true, this.f361059f);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/component/CrossPlatformCardJumperObserver$showCard$10$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
