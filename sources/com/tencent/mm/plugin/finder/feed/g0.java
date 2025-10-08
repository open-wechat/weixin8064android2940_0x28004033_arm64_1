package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import android.view.MenuItem;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class g0 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f100911d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0 f100912e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f100913f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f100914g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f100915h;

    public g0(di5.a aVar, l0 l0Var, BaseFinderFeed baseFinderFeed, int i16, c75.s0 s0Var) {
        this.f100911d = aVar;
        this.f100912e = l0Var;
        this.f100913f = baseFinderFeed;
        this.f100914g = i16;
        this.f100915h = s0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException, Resources.NotFoundException {
        di5.a aVar = this.f100911d;
        if (aVar != null) {
            aVar.invoke();
        }
        l0 l0Var = this.f100912e;
        BaseFinderFeed baseFinderFeed = this.f100913f;
        kotlin.jvm.internal.o.d(menuItem);
        l0Var.n(baseFinderFeed, menuItem, i16, this.f100914g, this.f100915h);
    }
}
