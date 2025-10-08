package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class d0 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f100662d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f100663e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f100664f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f100665g;

    public d0(l0 l0Var, BaseFinderFeed baseFinderFeed, com.tencent.mm.ui.widget.dialog.i1 i1Var, c75.s0 s0Var) {
        this.f100662d = l0Var;
        this.f100663e = baseFinderFeed;
        this.f100664f = i1Var;
        this.f100665g = s0Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.d(g4Var);
        this.f100662d.k(this.f100663e, g4Var, this.f100664f, this.f100665g);
        fk2.n3.f230498a.b(g4Var);
    }
}
