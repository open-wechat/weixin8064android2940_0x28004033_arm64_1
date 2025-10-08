package o62;

import android.view.View;
import bv4.n0;
import c75.s0;
import com.tencent.mm.plugin.finder.live.plugin.xb;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import yc2.p0;

/* loaded from: classes3.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f316850d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yd2.c f316851e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f316852f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f316853g;

    public q(s0 s0Var, yd2.c cVar, String str, View view) {
        this.f316850d = s0Var;
        this.f316851e = cVar;
        this.f316852f = str;
        this.f316853g = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z16;
        tb2.e eVarS0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/comment/BoxCommentHelper$setBoxCommentLikeListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (z16) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/comment/BoxCommentHelper$setBoxCommentLikeListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        s0 s0Var = this.f316850d;
        Object tag = s0Var.l().getTag();
        xb xbVar = tag instanceof xb ? (xb) tag : null;
        String str = this.f316852f;
        if (xbVar == null || (eVarS0 = xbVar.S0()) == null) {
            m2.e(str, "setBoxCommentLikeListener but buContext is null!", null);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/comment/BoxCommentHelper$setBoxCommentLikeListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        yd2.c cVar = this.f316851e;
        if (!cVar.f434886g) {
            u.f316865a.t(s0Var.f20430d, this.f316853g, new p(str, eVarS0, cVar));
        } else if (u.f316865a.d(str, eVarS0, cVar)) {
            ((p0) n0.c(p0.class)).Mb(18, 1, cVar.a(), cVar.j());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/comment/BoxCommentHelper$setBoxCommentLikeListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
