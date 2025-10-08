package w32;

import android.view.View;
import bv4.n0;
import c75.s0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import pp2.qa;
import yc2.h0;

/* loaded from: classes2.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f388786d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f388787e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f388788f;

    public c(BaseFinderFeed baseFinderFeed, s0 s0Var, f fVar) {
        this.f388786d = baseFinderFeed;
        this.f388787e = s0Var;
        this.f388788f = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/live/FinderLiveSquareLiveFeedConvert$bindUserInfo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qa qaVar = (qa) n0.c(qa.class);
        s0 s0Var = this.f388787e;
        long adapterPosition = s0Var.getAdapterPosition();
        BaseFinderFeed baseFinderFeed = this.f388786d;
        ((h0) qaVar).sb(baseFinderFeed, adapterPosition, "94");
        o.f(s0Var.f20431e, "getContext(...)");
        this.f388788f.f388798i.invoke(baseFinderFeed, baseFinderFeed.getFeedObject().getUserName());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/live/FinderLiveSquareLiveFeedConvert$bindUserInfo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
