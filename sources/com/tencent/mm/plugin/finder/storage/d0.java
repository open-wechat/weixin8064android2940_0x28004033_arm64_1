package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes9.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final d0 f119506d = new d0();

    public d0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_SYNC_KEYBUF2_STRING_SYNC, "");
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_MY_FINDER_USERNAME_STRING_SYNC, "");
        k12.b bVar = k12.b.f285577e;
        String strM0 = bVar.m0();
        q12.j jVar = q12.j.f332241w;
        bVar.s0(strM0, jVar);
        q12.f fVar = new q12.f();
        fVar.d().set(1, null);
        bVar.B0(fVar, jVar);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_MY_FINDER_LOCAL_COVER_IMG_STRING_SYNC, "");
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_FIRST_CREATE_USER_BOOLEAN, Boolean.FALSE);
        return oh5.f0.f319900a;
    }
}
