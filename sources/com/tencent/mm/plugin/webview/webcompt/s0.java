package com.tencent.mm.plugin.webview.webcompt;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qo4.i2;
import wq4.zr3;

/* loaded from: classes6.dex */
public final class s0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f177710d;

    /* renamed from: e, reason: collision with root package name */
    public Object f177711e;

    /* renamed from: f, reason: collision with root package name */
    public Object f177712f;

    /* renamed from: g, reason: collision with root package name */
    public Object f177713g;

    /* renamed from: h, reason: collision with root package name */
    public Object f177714h;

    /* renamed from: i, reason: collision with root package name */
    public int f177715i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ f1 f177716m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ i2 f177717n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ lf0.g f177718o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ zr3 f177719p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f177720q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.r f177721r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(f1 f1Var, i2 i2Var, lf0.g gVar, zr3 zr3Var, kotlin.jvm.internal.h0 h0Var, com.tencent.mm.plugin.appbrand.jsruntime.r rVar, Continuation continuation) {
        super(2, continuation);
        this.f177716m = f1Var;
        this.f177717n = i2Var;
        this.f177718o = gVar;
        this.f177719p = zr3Var;
        this.f177720q = h0Var;
        this.f177721r = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s0(this.f177716m, this.f177717n, this.f177718o, this.f177719p, this.f177720q, this.f177721r, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f177715i;
        i2 i2Var = this.f177717n;
        f1 f1Var = this.f177716m;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            j0 j0Var = j0.f177642i;
            h0 h0Var = f1.f177608e;
            f1Var.l(i2Var, j0Var);
            f1 f1Var2 = this.f177716m;
            lf0.g gVar = this.f177718o;
            zr3 zr3Var = this.f177719p;
            kotlin.jvm.internal.h0 h0Var2 = this.f177720q;
            com.tencent.mm.plugin.appbrand.jsruntime.r rVar = this.f177721r;
            this.f177710d = f1Var2;
            this.f177711e = gVar;
            this.f177712f = zr3Var;
            this.f177713g = h0Var2;
            this.f177714h = rVar;
            this.f177715i = 1;
            th5.n nVar = new th5.n(uh5.f.b(this));
            h0 h0Var3 = f1.f177608e;
            ah0.v.K("MicroMsg.WebComponent", true, new r0(f1Var2, gVar, zr3Var, nVar, h0Var2, rVar));
            obj = nVar.a();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        f1.a(f1Var, i2Var, j0.f177642i);
        return obj;
    }
}
