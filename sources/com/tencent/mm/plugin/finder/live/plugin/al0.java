package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;
import wq4.o02;

/* loaded from: classes3.dex */
public final class al0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f105989d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f105990e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z52.h f105991f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o02 f105992g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ cl0 f105993h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f105994i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f105995m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ vk0 f105996n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f105997o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ pn f105998p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public al0(z52.h hVar, o02 o02Var, cl0 cl0Var, String str, int i16, vk0 vk0Var, String str2, pn pnVar, Continuation continuation) {
        super(2, continuation);
        this.f105991f = hVar;
        this.f105992g = o02Var;
        this.f105993h = cl0Var;
        this.f105994i = str;
        this.f105995m = i16;
        this.f105996n = vk0Var;
        this.f105997o = str2;
        this.f105998p = pnVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        al0 al0Var = new al0(this.f105991f, this.f105992g, this.f105993h, this.f105994i, this.f105995m, this.f105996n, this.f105997o, this.f105998p, continuation);
        al0Var.f105990e = obj;
        return al0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((al0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00e5  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.al0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
