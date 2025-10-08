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
import yc2.r1;

/* loaded from: classes2.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k f211140d;

    /* renamed from: e */
    public final /* synthetic */ String f211141e;

    /* renamed from: f */
    public final /* synthetic */ Object f211142f;

    /* renamed from: g */
    public final /* synthetic */ BaseFinderFeed f211143g;

    public i(k kVar, String str, Object obj, BaseFinderFeed baseFinderFeed) {
        this.f211140d = kVar;
        this.f211141e = str;
        this.f211142f = obj;
        this.f211143g = baseFinderFeed;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/live/convert/NearbyFinderSquareLiveFeedConvert$bindLive$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z3 z3Var = z3.f97244a;
        String strValueOf = String.valueOf(this.f211140d.f211146m);
        ((m) ((r) n0.c(r.class))).getClass();
        String strC = fx1.b.c();
        r1 r1Var = r1.f434423e;
        z3Var.b(strValueOf, strC, "square_card_friend_like_word", this.f211141e);
        pa paVar = (pa) n0.c(pa.class);
        ((d2) paVar).Qb(this.f211142f, this.f211143g.getFeedObject());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/live/convert/NearbyFinderSquareLiveFeedConvert$bindLive$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
