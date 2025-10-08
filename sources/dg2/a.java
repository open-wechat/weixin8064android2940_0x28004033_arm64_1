package dg2;

import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.z3;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import dz0.d2;
import dz0.pa;
import java.util.ArrayList;
import mz.m;
import nz.r;
import yc2.q1;

/* loaded from: classes2.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f211117d;

    /* renamed from: e */
    public final /* synthetic */ Object f211118e;

    /* renamed from: f */
    public final /* synthetic */ BaseFinderFeed f211119f;

    public a(String str, Object obj, BaseFinderFeed baseFinderFeed) {
        this.f211117d = str;
        this.f211118e = obj;
        this.f211119f = baseFinderFeed;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/live/convert/NearbyFinderRelatedLivingConvert$bindLive$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z3 z3Var = z3.f97244a;
        ((m) ((r) n0.c(r.class))).getClass();
        String strC = fx1.b.c();
        q1 q1Var = q1.f434282e;
        z3Var.b("94", strC, "square_card_friend_like_word", this.f211117d);
        pa paVar = (pa) n0.c(pa.class);
        ((d2) paVar).Qb(this.f211118e, this.f211119f.getFeedObject());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/live/convert/NearbyFinderRelatedLivingConvert$bindLive$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
