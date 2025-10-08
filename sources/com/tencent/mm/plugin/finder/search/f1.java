package com.tencent.mm.plugin.finder.search;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import dz0.pa;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f118249d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderFeedSearchUI f118250e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MenuItem f118251f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f118252g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(BaseFinderFeed baseFinderFeed, FinderFeedSearchUI finderFeedSearchUI, MenuItem menuItem, int i16) {
        super(1);
        this.f118249d = baseFinderFeed;
        this.f118250e = finderFeedSearchUI;
        this.f118251f = menuItem;
        this.f118252g = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        String userName = (String) obj;
        kotlin.jvm.internal.o.g(userName, "userName");
        BaseFinderFeed baseFinderFeed = this.f118249d;
        boolean zIsLiveFeed = baseFinderFeed.getFeedObject().isLiveFeed();
        MenuItem menuItem = this.f118251f;
        FinderFeedSearchUI finderFeedSearchUI = this.f118250e;
        if (zIsLiveFeed) {
            pa paVar = (pa) bv4.n0.c(pa.class);
            AppCompatActivity context = finderFeedSearchUI.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            kotlin.jvm.internal.o.f(menuItem, "$menuItem");
            ((dz0.d2) paVar).Mc(context, userName, (tw4.h4) menuItem, baseFinderFeed.getFeedObject(), new e1(baseFinderFeed));
        } else {
            pa paVar2 = (pa) bv4.n0.c(pa.class);
            AppCompatActivity context2 = finderFeedSearchUI.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            kotlin.jvm.internal.o.f(menuItem, "$menuItem");
            ((dz0.d2) paVar2).Jc(context2, userName, (tw4.h4) menuItem, baseFinderFeed.getFeedObject(), null);
        }
        fk2.n3 n3Var = fk2.n3.f230498a;
        finderFeedSearchUI.getClass();
        n3Var.e(finderFeedSearchUI, userName, baseFinderFeed.getItemId(), this.f118252g);
        return oh5.f0.f319900a;
    }
}
