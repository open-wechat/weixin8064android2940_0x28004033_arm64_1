package com.tencent.mm.plugin.finder.playlist;

import kotlin.coroutines.Continuation;
import sf2.q6;

/* loaded from: classes2.dex */
public final class m1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f115461d;

    /* renamed from: e, reason: collision with root package name */
    public int f115462e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f115463f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t1 f115464g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ q6 f115465h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(boolean z16, t1 t1Var, q6 q6Var, Continuation continuation) {
        super(2, continuation);
        this.f115463f = z16;
        this.f115464g = t1Var;
        this.f115465h = q6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m1(this.f115463f, this.f115464g, this.f115465h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0124  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.playlist.m1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
