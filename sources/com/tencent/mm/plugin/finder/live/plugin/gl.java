package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class gl extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f106771d;

    /* renamed from: e, reason: collision with root package name */
    public Object f106772e;

    /* renamed from: f, reason: collision with root package name */
    public int f106773f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ll f106774g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f106775h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gl(ll llVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f106774g = llVar;
        this.f106775h = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new gl(this.f106774g, this.f106775h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((gl) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f106773f;
        ll llVar = this.f106774g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ll.s1(llVar);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPlugin", "playGiftAnimation launch timer by " + (llVar.f107352p.c() / 1000), null);
            llVar.f107352p.setVisibility(0);
            this.f106771d = llVar;
            String str = this.f106775h;
            this.f106772e = str;
            this.f106773f = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            llVar.f107352p.a(new fl(new kotlin.jvm.internal.c0(), llVar, rVar));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPlugin", "start random gift animation, playOnce!", null);
            yi.j jVarC = pe2.d.f326752a.c();
            if (str == null) {
                str = "";
            }
            yi.j.a(jVarC, str, llVar.f107352p, null, 4, null);
            if (rVar.i() == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        llVar.f107352p.setVisibility(8);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPlugin", "start random gift animation, playOnce end!", null);
        return oh5.f0.f319900a;
    }
}
