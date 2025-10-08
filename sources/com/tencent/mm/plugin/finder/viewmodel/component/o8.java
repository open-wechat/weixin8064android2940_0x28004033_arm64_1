package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class o8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f127268d;

    /* renamed from: e */
    public final /* synthetic */ FinderJumpInfo f127269e;

    public o8(c75.s0 s0Var, FinderJumpInfo finderJumpInfo) {
        this.f127268d = s0Var;
        this.f127269e = finderJumpInfo;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderControversialAlertUIC$updateControversialAlert$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y42.t2 t2Var = y42.t2.f429717a;
        Context context = this.f127268d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        FinderJumpInfo it = this.f127269e;
        kotlin.jvm.internal.o.f(it, "$it");
        y42.t2.I(t2Var, context, new y42.l0(it), null, null, null, 28, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderControversialAlertUIC$updateControversialAlert$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
