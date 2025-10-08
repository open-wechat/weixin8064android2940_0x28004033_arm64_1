package com.tencent.mm.plugin.finder.service;

import pp2.ua;

/* loaded from: classes9.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f118588d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t1 f118589e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(String str, t1 t1Var) {
        super(1);
        this.f118588d = str;
        this.f118589e = t1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ua it = (ua) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder("[checkContactExpired#result] talker=");
        String str = this.f118588d;
        sb6.append(str);
        sb6.append(" nick=");
        sb6.append(((b32.s1) it).G0());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ContactService", sb6.toString(), null);
        this.f118589e.f118770i.remove(str);
        return oh5.f0.f319900a;
    }
}
