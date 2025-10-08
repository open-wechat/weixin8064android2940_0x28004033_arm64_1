package com.tencent.mm.plugin.finder.feed;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;

/* renamed from: com.tencent.mm.plugin.finder.feed.do, reason: invalid class name */
/* loaded from: classes.dex */
public final class Cdo extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f100727d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gp f100728e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MenuItem f100729f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f100730g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Cdo(BaseFinderFeed baseFinderFeed, gp gpVar, MenuItem menuItem, int i16) {
        super(1);
        this.f100727d = baseFinderFeed;
        this.f100728e = gpVar;
        this.f100729f = menuItem;
        this.f100730g = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        String userName = (String) obj;
        kotlin.jvm.internal.o.g(userName, "userName");
        BaseFinderFeed baseFinderFeed = this.f100727d;
        boolean zIsLiveFeed = baseFinderFeed.getFeedObject().isLiveFeed();
        MenuItem menuItem = this.f100729f;
        gp gpVar = this.f100728e;
        if (zIsLiveFeed) {
            dz0.pa paVar = (dz0.pa) bv4.n0.c(dz0.pa.class);
            MMActivity mMActivity = gpVar.f100963d;
            kotlin.jvm.internal.o.f(menuItem, "$menuItem");
            ((dz0.d2) paVar).Mc(mMActivity, userName, (tw4.h4) menuItem, baseFinderFeed.getFeedObject(), new co(baseFinderFeed));
        } else {
            dz0.pa paVar2 = (dz0.pa) bv4.n0.c(dz0.pa.class);
            MMActivity mMActivity2 = gpVar.f100963d;
            kotlin.jvm.internal.o.f(menuItem, "$menuItem");
            ((dz0.d2) paVar2).Jc(mMActivity2, userName, (tw4.h4) menuItem, baseFinderFeed.getFeedObject(), null);
        }
        fk2.n3.f230498a.e(gpVar.f100963d, userName, baseFinderFeed.getItemId(), this.f100730g);
        dz0.qa qaVar = (dz0.qa) bv4.n0.c(dz0.qa.class);
        yc2.q1 q1Var = yc2.q1.f434306p;
        MMActivity activity = gpVar.f100963d;
        kotlin.jvm.internal.o.g(activity, "activity");
        ((f12.a1) qaVar).hb(q1Var, baseFinderFeed, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3());
        return oh5.f0.f319900a;
    }
}
