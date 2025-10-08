package com.tencent.mm.ui.chatting.gallery;

import com.tencent.mm.autogen.mmdata.rpt.TPVideoPlayReportStruct;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class q9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f189276d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f189277e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w9 f189278f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ga f189279g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189280h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f189281i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ d74.d f189282m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ aw0.t2 f189283n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f189284o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q9(w9 w9Var, ga gaVar, com.tencent.mm.storage.i8 i8Var, int i16, d74.d dVar, aw0.t2 t2Var, int i17, Continuation continuation) {
        super(2, continuation);
        this.f189278f = w9Var;
        this.f189279g = gaVar;
        this.f189280h = i8Var;
        this.f189281i = i16;
        this.f189282m = dVar;
        this.f189283n = t2Var;
        this.f189284o = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        q9 q9Var = new q9(this.f189278f, this.f189279g, this.f189280h, this.f189281i, this.f189282m, this.f189283n, this.f189284o, continuation);
        q9Var.f189277e = obj;
        return q9Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        oh5.f0 f0Var;
        String str = "Failed to wait video to be downloaded: ";
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f189276d;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        try {
            try {
                if (i16 == 0) {
                    ResultKt.throwOnFailure(obj);
                    w9 w9Var = this.f189278f;
                    t64.u uVar = w9Var.f189499v;
                    if (uVar != null) {
                        ((t64.k) uVar).f361787i = w9Var.P();
                    }
                    t64.u uVar2 = this.f189278f.f189499v;
                    if (uVar2 != null) {
                        ((t64.k) uVar2).m();
                        f0Var = f0Var2;
                    } else {
                        f0Var = null;
                    }
                    if (f0Var == null) {
                        w9 w9Var2 = this.f189278f;
                        com.tencent.mm.storage.i8 i8Var = this.f189280h;
                        aw0.t2 t2Var = this.f189283n;
                        if (w9Var2.P()) {
                            TPVideoPlayReportStruct tPVideoPlayReportStruct = new TPVideoPlayReportStruct();
                            tPVideoPlayReportStruct.f58132i = i8Var.P0();
                            c74.c cVar = new c74.c(w9Var2.f189494q);
                            kotlin.jvm.internal.o.d(t2Var);
                            t64.k kVar = (t64.k) w9.A(w9Var2, i8Var, t2Var, cVar, tPVideoPlayReportStruct);
                            kVar.f361779a.f(0);
                            o.f189202a.b();
                            kVar.o();
                        }
                    }
                    if (this.f189278f.P()) {
                        t64.u uVar3 = this.f189278f.f189499v;
                        if (uVar3 != null) {
                            ((t64.k) uVar3).f361787i = true;
                        }
                        this.f189278f.f188867d.f189142g.m9(r.f189290f, this.f189279g.f188953c);
                    }
                    this.f189278f.K(this.f189279g, aw0.b3.f(m0.s(this.f189280h)));
                    ((rd5.t0) rd5.t0.f344539d).g(new p9(this.f189278f, this.f189284o));
                    int i17 = this.f189281i;
                    if (i17 == 2) {
                        this.f189278f.getClass();
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 14L, 1L, false);
                    } else if (i17 == 1) {
                        this.f189278f.getClass();
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 11L, 1L, false);
                    }
                    w9 w9Var3 = this.f189278f;
                    w9Var3.f189498u = true;
                    com.tencent.mm.storage.i8 i8Var2 = this.f189280h;
                    this.f189276d = 1;
                    Object objG = w9Var3.G(i8Var2, this);
                    str = objG;
                    if (objG == aVar) {
                        return aVar;
                    }
                } else {
                    if (i16 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    str = str;
                }
                if (this.f189278f.P()) {
                    w9 w9Var4 = this.f189278f;
                    if (w9Var4.f189498u) {
                        w9Var4.K(this.f189279g, aw0.b3.f(m0.s(this.f189280h)));
                        w9.C(this.f189278f, this.f189279g);
                    }
                } else {
                    this.f189278f.L(this.f189279g, true);
                }
                int i18 = this.f189281i;
                if (i18 == 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "do restransmit video", null);
                    this.f189278f.getClass();
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 15L, 1L, false);
                    this.f189278f.f188867d.p(this.f189280h);
                    this.f189278f.f188867d.f189142g.G8(-1L);
                    if (this.f189282m.getIsOnlineVideo()) {
                        aw0.b3.y(this.f189283n.d(), this.f189282m.getCurrentPosition(), true);
                    }
                } else if (i18 == 2) {
                    this.f189278f.getClass();
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 16L, 1L, false);
                    w9 w9Var5 = this.f189278f;
                    if (w9Var5.f189498u) {
                        n0.m(w9Var5.f188867d.f189142g, this.f189280h, true, null);
                    }
                    this.f189278f.f188867d.f189142g.G8(-1L);
                    if (this.f189282m.getIsOnlineVideo()) {
                        aw0.b3.y(this.f189283n.d(), this.f189282m.getCurrentPosition(), true);
                    }
                }
                this.f189278f.f189498u = false;
                return f0Var2;
            } catch (IllegalStateException e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Imagegallery.handler.video.tp", str + e16.getMessage(), null);
                if (this.f189278f.P()) {
                    w9 w9Var6 = this.f189278f;
                    if (w9Var6.f189498u) {
                        w9Var6.K(this.f189279g, aw0.b3.f(m0.s(this.f189280h)));
                        w9.C(this.f189278f, this.f189279g);
                    }
                } else {
                    this.f189278f.L(this.f189279g, true);
                }
                return f0Var2;
            }
        } catch (Throwable th6) {
            if (this.f189278f.P()) {
                w9 w9Var7 = this.f189278f;
                if (w9Var7.f189498u) {
                    w9Var7.K(this.f189279g, aw0.b3.f(m0.s(this.f189280h)));
                    w9.C(this.f189278f, this.f189279g);
                }
            } else {
                this.f189278f.L(this.f189279g, true);
            }
            throw th6;
        }
    }
}
