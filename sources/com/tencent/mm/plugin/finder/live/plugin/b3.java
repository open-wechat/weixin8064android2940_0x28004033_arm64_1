package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes.dex */
public final class b3 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f106046d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xd2.b f106047e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(l3 l3Var, xd2.b bVar) {
        super(4);
        this.f106046d = l3Var;
        this.f106047e = bVar;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        String path = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
        kotlin.jvm.internal.o.g(path, "path");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", "genCallback triggered with path: " + path + ", needGenHighLight: " + zBooleanValue + ", isChecked: " + zBooleanValue2 + ", onlyMember: " + zBooleanValue3, null);
        l3 l3Var = this.f106046d;
        ld2.u.n(l3Var, null, null, new a3(l3Var, path, zBooleanValue2, zBooleanValue3, zBooleanValue, this.f106047e, null), 3, null);
        return oh5.f0.f319900a;
    }
}
