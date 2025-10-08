package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.aj1;
import wq4.zv1;

/* loaded from: classes.dex */
public final class qr extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f112951d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zs f112952e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f112953f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qr(m82.h hVar, Continuation continuation, zs zsVar, kotlin.jvm.internal.c0 c0Var) {
        super(2, continuation);
        this.f112951d = hVar;
        this.f112952e = zsVar;
        this.f112953f = c0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new qr(this.f112951d, continuation, this.f112952e, this.f112953f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        qr qrVar = (qr) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        qrVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f112951d).f303333b;
        String str = this.f112952e.f113832J;
        StringBuilder sb6 = new StringBuilder("[cgiDelLottery] fail, errCode = ");
        ch0.j jVar = aVar2.f303331a;
        sb6.append(jVar != null ? new Integer(jVar.f23798f) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        ch0.j jVar2 = aVar2.f303331a;
        if (jVar2 != null) {
            md2.k4 k4Var = md2.k4.f304092a;
            int i16 = jVar2.f23797e;
            int i17 = jVar2.f23798f;
            com.tencent.mm.protobuf.f fVar = jVar2.f23800h;
            zv1 zv1Var = fVar instanceof zv1 ? (zv1) fVar : null;
            k4Var.p1(i16, i17, zv1Var != null ? (aj1) zv1Var.getCustom(1) : null, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null);
        }
        this.f112953f.f292771d = false;
        return oh5.f0.f319900a;
    }
}
