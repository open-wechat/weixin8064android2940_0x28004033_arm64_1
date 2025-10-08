package com.tencent.mm.plugin.finder.feed;

import wq4.il1;
import wq4.th1;

/* loaded from: classes3.dex */
public final class di implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f100705a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ th1 f100706b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.l f100707c;

    public di(String str, th1 th1Var, di5.l lVar) {
        this.f100705a = str;
        this.f100706b = th1Var;
        this.f100707c = lVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        th1 th1Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveProfileWidgetJumpEmptyUIC", "doGetFinderLiveContact success:" + (fVar.f66520a == 0 && fVar.f66521b == 0) + " username:" + this.f100705a, null);
        il1 il1Var = (il1) fVar.f66523d;
        if (il1Var == null || (th1Var = (th1) il1Var.getCustom(1)) == null) {
            th1Var = this.f100706b;
        }
        kotlin.jvm.internal.o.d(th1Var);
        this.f100707c.invoke(th1Var);
        return oh5.f0.f319900a;
    }
}
