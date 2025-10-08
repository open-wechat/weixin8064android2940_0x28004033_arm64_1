package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import android.view.MenuItem;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class i0 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f101098d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f101099e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f101100f;

    public i0(l0 l0Var, BaseFinderFeed baseFinderFeed, c75.s0 s0Var) {
        this.f101098d = l0Var;
        this.f101099e = baseFinderFeed;
        this.f101100f = s0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException, Resources.NotFoundException {
        l0 l0Var = this.f101098d;
        BaseFinderFeed baseFinderFeed = this.f101099e;
        kotlin.jvm.internal.o.d(menuItem);
        l0Var.n(baseFinderFeed, menuItem, i16, 3, this.f101100f);
    }
}
