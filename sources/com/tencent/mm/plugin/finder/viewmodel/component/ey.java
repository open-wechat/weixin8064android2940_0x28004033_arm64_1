package com.tencent.mm.plugin.finder.viewmodel.component;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ey extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f126267d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f126268e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qy f126269f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f126270g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey(qy qyVar, long j16, Continuation continuation) {
        super(2, continuation);
        this.f126269f = qyVar;
        this.f126270g = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        ey eyVar = new ey(this.f126269f, this.f126270g, continuation);
        eyVar.f126268e = obj;
        return eyVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ey) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00ee  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.ey.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
