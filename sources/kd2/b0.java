package kd2;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.v1;
import java.util.ArrayList;
import pp2.f5;
import y42.l0;
import y42.t2;

/* loaded from: classes.dex */
public final class b0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f288445d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f288446e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderJumpInfo f288447f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v1 f288448g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ us4.n f288449h;

    public b0(g0 g0Var, TextView textView, FinderJumpInfo finderJumpInfo, v1 v1Var, us4.n nVar) {
        this.f288445d = g0Var;
        this.f288446e = textView;
        this.f288447f = finderJumpInfo;
        this.f288448g = v1Var;
        this.f288449h = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/ui/livepost/FinderLivePostHelper$showEligibilityDialog$2$1$3$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g0 g0Var = this.f288445d;
        m2.j(g0Var.f288471d, "eligibilityJumpInfo click ok", null);
        ((f5) n0.c(f5.class)).getClass();
        Context context = this.f288446e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        FinderJumpInfo info = this.f288447f;
        kotlin.jvm.internal.o.g(info, "info");
        t2 t2Var = t2.f429717a;
        l0 l0Var = new l0(info);
        l0Var.f429624n = 0;
        t2.g(t2Var, context, l0Var, 0, null, 8, null);
        g0Var.f288474g.a();
        ah0.v.T(1000L, new a0(g0Var, this.f288448g, this.f288449h));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/ui/livepost/FinderLivePostHelper$showEligibilityDialog$2$1$3$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
