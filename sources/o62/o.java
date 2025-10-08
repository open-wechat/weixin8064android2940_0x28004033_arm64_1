package o62;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.xb;
import com.tencent.mm.plugin.finder.view.db;
import com.tencent.mm.plugin.finder.view.eb;
import com.tencent.mm.plugin.finder.view.nb;
import com.tencent.thumbplayer.core.common.TPPixelFormat;
import java.util.ArrayList;
import md2.k4;
import tw4.h4;
import wq4.th1;
import zd2.v0;

/* loaded from: classes3.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f316843d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yd2.c f316844e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s0 f316845f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f316846g;

    public o(String str, yd2.c cVar, s0 s0Var, boolean z16) {
        this.f316843d = str;
        this.f316844e = cVar;
        this.f316845f = s0Var;
        this.f316846g = z16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/comment/BoxCommentHelper$setBoxCommentActionListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k4 k4Var = k4.f304092a;
        StringBuilder sb6 = new StringBuilder("boxCommentLikeTrack onSingleTapConfirmed selfLike:");
        yd2.c cVar = this.f316844e;
        sb6.append(cVar.f434886g);
        k4Var.M2(this.f316843d, sb6.toString());
        s0 s0Var = this.f316845f;
        Object tag = s0Var.l().getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.plugin.FinderLiveBoxCommentPlugin");
        d dVar = (d) ((oh5.n) ((xb) tag).f108979y).getValue();
        kotlin.jvm.internal.o.d(view);
        dVar.getClass();
        if (!this.f316846g && e.f316820a.a(cVar)) {
            nb nbVar = nb.f124668a;
            nbVar.a();
            dVar.f316818d = view.getBackground();
            u uVar = u.f316865a;
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            String tag2 = dVar.f316817c;
            kotlin.jvm.internal.o.g(tag2, "tag");
            nbVar.e(new m(cVar, context, tag2), new b(s0Var, dVar, cVar, view), new c(view, dVar), new eb(view, null, (th1) cVar.f434884e.getCustom(13), ((v0) dVar.f316816b.S0().a(v0.class)).Q, true, true, cVar.a(), cVar.j(), 2, null), (32 & 16) != 0 ? null : new db(true, new h4(view.getContext(), TPPixelFormat.TP_PIX_FMT_MEDIACODEC, 0), true), (32 & 32) != 0 ? null : null);
            if (k4Var.A(cVar) || k4Var.C(cVar)) {
                view.setBackground(view.getContext().getDrawable(R.drawable.a16));
            } else {
                view.setBackground(view.getContext().getDrawable(R.drawable.a1l));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/comment/BoxCommentHelper$setBoxCommentActionListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
