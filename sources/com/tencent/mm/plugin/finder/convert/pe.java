package com.tencent.mm.plugin.finder.convert;

import java.util.Map;

/* loaded from: classes2.dex */
public final class pe implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ xe f98554a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ sf2.f1 f98555b;

    public pe(xe xeVar, sf2.f1 f1Var) {
        this.f98554a = xeVar;
        this.f98555b = f1Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        return this.f98554a.L1(this.f98555b.getFeedObject().getLiveInfo());
    }
}
