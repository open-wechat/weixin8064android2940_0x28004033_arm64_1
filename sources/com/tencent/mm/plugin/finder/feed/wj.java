package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import android.view.MenuItem;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class wj implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f105142d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zk f105143e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f105144f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f105145g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f105146h;

    public wj(di5.a aVar, zk zkVar, BaseFinderFeed baseFinderFeed, int i16, c75.s0 s0Var) {
        this.f105142d = aVar;
        this.f105143e = zkVar;
        this.f105144f = baseFinderFeed;
        this.f105145g = i16;
        this.f105146h = s0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException, Resources.NotFoundException {
        di5.a aVar = this.f105142d;
        if (aVar != null) {
            aVar.invoke();
        }
        zk zkVar = this.f105143e;
        BaseFinderFeed baseFinderFeed = this.f105144f;
        kotlin.jvm.internal.o.d(menuItem);
        zkVar.c(baseFinderFeed, menuItem, i16, this.f105145g, this.f105146h);
    }
}
