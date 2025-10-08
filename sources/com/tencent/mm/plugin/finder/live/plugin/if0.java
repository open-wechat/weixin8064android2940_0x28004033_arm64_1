package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class if0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lf0 f107002d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public if0(lf0 lf0Var) {
        super(0);
        this.f107002d = lf0Var;
    }

    @Override // di5.a
    public Object invoke() {
        lf0 lf0Var = this.f107002d;
        com.tencent.mm.sdk.platformtools.m2.j(lf0Var.f107318q, "dynamicCardServerLost", null);
        lf0Var.f107322u = true;
        return oh5.f0.f319900a;
    }
}
