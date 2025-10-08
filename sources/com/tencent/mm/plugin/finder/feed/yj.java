package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import android.view.MenuItem;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class yj implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zk f105295d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f105296e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f105297f;

    public yj(zk zkVar, BaseFinderFeed baseFinderFeed, c75.s0 s0Var) {
        this.f105295d = zkVar;
        this.f105296e = baseFinderFeed;
        this.f105297f = s0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException, Resources.NotFoundException {
        zk zkVar = this.f105295d;
        BaseFinderFeed baseFinderFeed = this.f105296e;
        kotlin.jvm.internal.o.d(menuItem);
        zkVar.c(baseFinderFeed, menuItem, i16, 3, this.f105297f);
    }
}
