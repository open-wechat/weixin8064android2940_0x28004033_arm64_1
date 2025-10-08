package dg2;

import android.view.View;
import bv4.n0;
import c75.s0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import pp2.qa;
import yc2.h0;

/* loaded from: classes2.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f211124d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f211125e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f211126f;

    public d(BaseFinderFeed baseFinderFeed, s0 s0Var, e eVar) {
        this.f211124d = baseFinderFeed;
        this.f211125e = s0Var;
        this.f211126f = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/live/convert/NearbyFinderRelatedLivingConvert$bindUserInfo$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qa qaVar = (qa) n0.c(qa.class);
        s0 s0Var = this.f211125e;
        long adapterPosition = s0Var.getAdapterPosition();
        BaseFinderFeed baseFinderFeed = this.f211124d;
        ((h0) qaVar).sb(baseFinderFeed, adapterPosition, "94");
        o.f(s0Var.f20431e, "getContext(...)");
        this.f211126f.f211130h.invoke(baseFinderFeed.getFeedObject(), baseFinderFeed.getFeedObject().getUserName());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/live/convert/NearbyFinderRelatedLivingConvert$bindUserInfo$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
