package com.tencent.mm.plugin.finder.playlist;

import kotlin.coroutines.Continuation;
import sf2.q6;

/* loaded from: classes2.dex */
public final class d1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f115375d;

    /* renamed from: e, reason: collision with root package name */
    public int f115376e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t1 f115377f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q6 f115378g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f115379h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Long f115380i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(t1 t1Var, q6 q6Var, di5.l lVar, Long l16, Continuation continuation) {
        super(2, continuation);
        this.f115377f = t1Var;
        this.f115378g = q6Var;
        this.f115379h = lVar;
        this.f115380i = l16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d1(this.f115377f, this.f115378g, this.f115379h, this.f115380i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0178  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.playlist.d1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
