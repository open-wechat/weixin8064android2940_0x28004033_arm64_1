package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class ii extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ki f107008d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii(ki kiVar) {
        super(0);
        this.f107008d = kiVar;
    }

    @Override // di5.a
    public Object invoke() {
        ki kiVar = this.f107008d;
        com.tencent.mm.sdk.platformtools.m2.j(kiVar.f107178h, "dynamicCardServerLost", null);
        aj0.c.e(kiVar.f107176f, aj0.b.f3847z2, null, 2, null);
        return oh5.f0.f319900a;
    }
}
