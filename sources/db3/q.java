package db3;

import android.view.View;
import c75.s0;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b0 f209798d;

    /* renamed from: e */
    public final /* synthetic */ s0 f209799e;

    /* renamed from: f */
    public final /* synthetic */ e f209800f;

    public q(b0 b0Var, s0 s0Var, e eVar) {
        this.f209798d = b0Var;
        this.f209799e = s0Var;
        this.f209800f = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/convert/MvItemConvert$initMvInfo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b0.n(this.f209798d, this.f209799e, this.f209800f, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert$initMvInfo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
