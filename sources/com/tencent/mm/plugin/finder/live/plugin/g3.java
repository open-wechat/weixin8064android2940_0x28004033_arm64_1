package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes.dex */
public final class g3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f106703d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f106704e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f106705f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f106706g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(l3 l3Var, boolean z16, boolean z17, boolean z18) {
        super(1);
        this.f106703d = l3Var;
        this.f106704e = z16;
        this.f106705f = z17;
        this.f106706g = z18;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", "set auto replay gen", null);
            l3 l3Var = this.f106703d;
            l3.u1(l3Var, this.f106704e, this.f106705f, this.f106706g, true, new f3(l3Var));
        }
        return oh5.f0.f319900a;
    }
}
