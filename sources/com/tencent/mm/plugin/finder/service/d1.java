package com.tencent.mm.plugin.finder.service;

import java.util.concurrent.ConcurrentHashMap;
import pp2.ua;

/* loaded from: classes9.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f118581d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f118582e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(t1 t1Var, String str) {
        super(1);
        this.f118581d = t1Var;
        this.f118582e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ua it = (ua) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ConcurrentHashMap concurrentHashMap = this.f118581d.f118770i;
        String str = this.f118582e;
        concurrentHashMap.remove(str);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ContactService", "[checkContactExpired#result] talker=" + str + " nick=" + ((b32.s1) it).G0(), null);
        return oh5.f0.f319900a;
    }
}
