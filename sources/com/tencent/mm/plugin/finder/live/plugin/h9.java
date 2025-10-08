package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class h9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s9 f106846d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h9(s9 s9Var) {
        super(0);
        this.f106846d = s9Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCoreAnchor", "onTouchUp", null);
        this.f106846d.f108238x = false;
        return oh5.f0.f319900a;
    }
}
