package k22;

import android.content.Context;
import android.view.View;
import c75.s0;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import oh5.f0;
import y42.l0;
import y42.t2;

/* loaded from: classes2.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l22.a f285805d;

    /* renamed from: e */
    public final /* synthetic */ c f285806e;

    /* renamed from: f */
    public final /* synthetic */ s0 f285807f;

    public a(l22.a aVar, c cVar, s0 s0Var) {
        this.f285805d = aVar;
        this.f285806e = cVar;
        this.f285807f = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        f0 f0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/poi/convert/FinderDishesDetailConvert$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderJumpInfo finderJumpInfo = this.f285805d.f295297m;
        if (finderJumpInfo != null) {
            l0 l0Var = new l0(finderJumpInfo);
            t2 t2Var = t2.f429717a;
            s0 s0Var = this.f285807f;
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            t2.g(t2Var, context, l0Var, 0, null, 12, null);
            y42.n nVar = y42.n.f429654a;
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            y42.n.b(nVar, context2, view, l0Var, 0, null, null, null, null, 248, null);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.j(this.f285806e.f285813f, "jumpInfo is null.", null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/poi/convert/FinderDishesDetailConvert$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
