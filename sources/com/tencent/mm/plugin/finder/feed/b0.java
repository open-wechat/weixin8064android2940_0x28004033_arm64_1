package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class b0 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f100451d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f100452e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f100453f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f100454g;

    public b0(l0 l0Var, BaseFinderFeed baseFinderFeed, com.tencent.mm.ui.widget.dialog.i1 i1Var, int i16) {
        this.f100451d = l0Var;
        this.f100452e = baseFinderFeed;
        this.f100453f = i1Var;
        this.f100454g = i16;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.d(g4Var);
        this.f100451d.i(this.f100452e, g4Var, this.f100453f, this.f100454g);
    }
}
