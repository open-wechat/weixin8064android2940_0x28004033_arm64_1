package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes.dex */
public final class pk0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVisitorRoleChooserPlugin f107859d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f107860e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pk0(FinderVisitorRoleChooserPlugin finderVisitorRoleChooserPlugin, int i16) {
        super(0);
        this.f107859d = finderVisitorRoleChooserPlugin;
        this.f107860e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        FinderVisitorRoleChooserPlugin finderVisitorRoleChooserPlugin = this.f107859d;
        ah0.v.V(new ok0(finderVisitorRoleChooserPlugin));
        k12.b bVar = k12.b.f285577e;
        q12.f fVar = new q12.f();
        fVar.set(4, Integer.valueOf(this.f107860e));
        com.tencent.mm.sdk.platformtools.m2.j(finderVisitorRoleChooserPlugin.getTAG(), "[changeRole] current_alias_role_type:" + fVar.getInteger(4), null);
        bVar.B0(fVar, q12.j.f332233o);
        return oh5.f0.f319900a;
    }
}
