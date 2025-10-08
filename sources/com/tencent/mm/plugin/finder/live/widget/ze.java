package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import com.tencent.mm.plugin.finder.live.plugin.pe0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.m02;

/* loaded from: classes3.dex */
public final class ze extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f113788d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jf f113789e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f113790f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f113791g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ qb2.g f113792h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f113793i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f113794m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f113795n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ze(jf jfVar, long j16, long j17, qb2.g gVar, String str, int i16, int i17, Continuation continuation) {
        super(2, continuation);
        this.f113789e = jfVar;
        this.f113790f = j16;
        this.f113791g = j17;
        this.f113792h = gVar;
        this.f113793i = str;
        this.f113794m = i16;
        this.f113795n = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ze(this.f113789e, this.f113790f, this.f113791g, this.f113792h, this.f113793i, this.f113794m, this.f113795n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ze) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        th5.n nVar;
        qb2.dd ddVarV0;
        com.tencent.mm.protobuf.g gVarB;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f113788d;
        if (i16 != 0) {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        jf jfVar = this.f113789e;
        long j16 = this.f113790f;
        long j17 = this.f113791g;
        qb2.g gVar = this.f113792h;
        String str = this.f113793i;
        int i17 = this.f113794m;
        int i18 = this.f113795n;
        this.f113788d = 1;
        int i19 = jf.f112184z;
        jfVar.getClass();
        th5.n nVar2 = new th5.n(uh5.f.b(this));
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFansJoinWidget", "pay, giftId:" + str + " price:" + i17 + ",comboId:" + gVar.f334374b + ",liveId:" + j16 + ",objectId:" + j17 + ", fromScene:" + jfVar.f112198x, null);
        boolean z16 = jfVar.f112198x == pe0.f107840m;
        com.tencent.mm.plugin.finder.live.plugin.i basePlugin = jfVar.getBasePlugin();
        if (basePlugin == null || (ddVarV0 = basePlugin.V0()) == null) {
            nVar = nVar2;
        } else {
            Context context = jfVar.f112188n.getContext();
            com.tencent.mm.plugin.finder.live.plugin.i basePlugin2 = jfVar.getBasePlugin();
            String str2 = basePlugin2 != null ? ((zd2.x0) basePlugin2.P0(zd2.x0.class)).f444322v : null;
            com.tencent.mm.plugin.finder.live.plugin.i basePlugin3 = jfVar.getBasePlugin();
            byte[] bArr = basePlugin3 != null ? ((zd2.x0) basePlugin3.P0(zd2.x0.class)).f444314n : null;
            ph5.p0 p0Var = ph5.p0.f327427d;
            if (z16) {
                m02 m02Var = new m02();
                m02Var.set(0, 10);
                gVarB = com.tencent.mm.protobuf.g.b(m02Var.toByteArray());
            } else {
                gVarB = null;
            }
            bf bfVar = new bf(jfVar, i17, nVar2);
            kotlin.jvm.internal.o.d(context);
            nVar = nVar2;
            qb2.dd.c(ddVarV0, context, j16, j17, str, i18, i17, gVar, "", 4, gVarB, p0Var, null, null, str2, bArr, bfVar, 6144, null);
        }
        Object objA = nVar.a();
        return objA == aVar ? aVar : objA;
    }
}
