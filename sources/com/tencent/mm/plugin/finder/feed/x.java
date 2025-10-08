package com.tencent.mm.plugin.finder.feed;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f105172d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0 f105173e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MenuItem f105174f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f105175g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(BaseFinderFeed baseFinderFeed, l0 l0Var, MenuItem menuItem, int i16) {
        super(1);
        this.f105172d = baseFinderFeed;
        this.f105173e = l0Var;
        this.f105174f = menuItem;
        this.f105175g = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        String userName = (String) obj;
        kotlin.jvm.internal.o.g(userName, "userName");
        BaseFinderFeed baseFinderFeed = this.f105172d;
        boolean zIsLiveFeed = baseFinderFeed.getFeedObject().isLiveFeed();
        MenuItem menuItem = this.f105174f;
        l0 l0Var = this.f105173e;
        if (zIsLiveFeed) {
            ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).Mc(l0Var.f101370d, userName, (tw4.h4) menuItem, baseFinderFeed.getFeedObject(), new w(baseFinderFeed));
        } else {
            ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).Jc(l0Var.f101370d, userName, (tw4.h4) menuItem, baseFinderFeed.getFeedObject(), null);
        }
        fk2.n3.f230498a.e(l0Var.f101370d, userName, baseFinderFeed.getItemId(), this.f105175g);
        dz0.qa qaVar = (dz0.qa) bv4.n0.c(dz0.qa.class);
        yc2.q1 q1Var = yc2.q1.f434306p;
        MMActivity activity = l0Var.f101370d;
        kotlin.jvm.internal.o.g(activity, "activity");
        ((f12.a1) qaVar).hb(q1Var, baseFinderFeed, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3());
        return oh5.f0.f319900a;
    }
}
