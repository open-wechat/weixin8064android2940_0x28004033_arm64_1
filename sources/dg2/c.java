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
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BaseFinderFeed f211121d;

    /* renamed from: e */
    public final /* synthetic */ s0 f211122e;

    /* renamed from: f */
    public final /* synthetic */ e f211123f;

    public c(BaseFinderFeed baseFinderFeed, s0 s0Var, e eVar) {
        this.f211121d = baseFinderFeed;
        this.f211122e = s0Var;
        this.f211123f = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/live/convert/NearbyFinderRelatedLivingConvert$bindUserInfo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qa qaVar = (qa) n0.c(qa.class);
        s0 s0Var = this.f211122e;
        long adapterPosition = s0Var.getAdapterPosition();
        BaseFinderFeed baseFinderFeed = this.f211121d;
        ((h0) qaVar).sb(baseFinderFeed, adapterPosition, "94");
        o.f(s0Var.f20431e, "getContext(...)");
        this.f211123f.f211130h.invoke(baseFinderFeed.getFeedObject(), baseFinderFeed.getFeedObject().getUserName());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/live/convert/NearbyFinderRelatedLivingConvert$bindUserInfo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
