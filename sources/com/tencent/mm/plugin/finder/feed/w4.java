package com.tencent.mm.plugin.finder.feed;

import android.view.View;

/* loaded from: classes2.dex */
public final class w4 implements bw.i1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b7 f105089a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f105090b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f105091c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f105092d;

    public w4(b7 b7Var, boolean z16, sf2.y0 y0Var, View view) {
        this.f105089a = b7Var;
        this.f105090b = z16;
        this.f105091c = y0Var;
        this.f105092d = view;
    }

    @Override // bw.i1
    public void onResult(Object obj) {
        b7 b7Var;
        tn2.n nVar;
        Boolean bool = (Boolean) obj;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "privacy result " + bool, null);
        kotlin.jvm.internal.o.d(bool);
        if (!bool.booleanValue() || (nVar = (b7Var = this.f105089a).f100482o) == null) {
            return;
        }
        nVar.n().postDelayed(new v4(b7Var, this.f105091c, this.f105092d), this.f105090b ? 0L : 300L);
    }
}
