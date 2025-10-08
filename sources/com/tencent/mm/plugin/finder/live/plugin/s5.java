package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class s5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v5 f108218d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5(v5 v5Var) {
        super(0);
        this.f108218d = v5Var;
    }

    @Override // di5.a
    public Object invoke() {
        v5 v5Var = this.f108218d;
        com.tencent.mm.sdk.platformtools.m2.j(v5Var.f108639q, "dynamicCardServerLost", null);
        v5Var.f108642t = true;
        return oh5.f0.f319900a;
    }
}
