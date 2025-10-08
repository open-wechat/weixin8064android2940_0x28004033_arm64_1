package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class p9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s9 f107803d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f107804e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p9(s9 s9Var, int i16) {
        super(0);
        this.f107803d = s9Var;
        this.f107804e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        s9 s9Var = this.f107803d;
        int i16 = this.f107804e;
        int iW1 = s9Var.w1(i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCoreAnchor", "mini preview cameraRotate: " + iW1 + ", contextRotate: " + i16, null);
        th0.q qVarA1 = s9Var.A1();
        if (qVarA1 != null) {
            qVarA1.v0(iW1);
        }
        return oh5.f0.f319900a;
    }
}
