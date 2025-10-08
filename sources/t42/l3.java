package t42;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class l3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f361063d;

    /* renamed from: e */
    public final /* synthetic */ y42.l0 f361064e;

    public l3(c75.s0 s0Var, y42.l0 l0Var) {
        this.f361063d = s0Var;
        this.f361064e = l0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/component/FeedJumperCnyWishPagObserver$bindCnyPag$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y42.t2 t2Var = y42.t2.f429717a;
        Context context = this.f361063d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        y42.t2.g(t2Var, context, this.f361064e, 0, this.f361063d, 4, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/component/FeedJumperCnyWishPagObserver$bindCnyPag$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
