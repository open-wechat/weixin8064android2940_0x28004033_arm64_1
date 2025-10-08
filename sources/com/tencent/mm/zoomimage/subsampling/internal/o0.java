package com.tencent.mm.zoomimage.subsampling.internal;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class o0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f201661d;

    /* renamed from: e */
    public Object f201662e;

    /* renamed from: f */
    public long f201663f;

    /* renamed from: g */
    public int f201664g;

    /* renamed from: h */
    public /* synthetic */ Object f201665h;

    /* renamed from: i */
    public final /* synthetic */ va5.k f201666i;

    /* renamed from: m */
    public final /* synthetic */ va5.g f201667m;

    /* renamed from: n */
    public final /* synthetic */ va5.c f201668n;

    /* renamed from: o */
    public final /* synthetic */ long f201669o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(va5.k kVar, va5.g gVar, va5.c cVar, long j16, Continuation continuation) {
        super(2, continuation);
        this.f201666i = kVar;
        this.f201667m = gVar;
        this.f201668n = cVar;
        this.f201669o = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        o0 o0Var = new o0(this.f201666i, this.f201667m, this.f201668n, this.f201669o, continuation);
        o0Var.f201665h = obj;
        return o0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        va5.k subsamplingImage;
        va5.g gVar;
        va5.c cVar;
        long j16;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f201664g;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                subsamplingImage = this.f201666i;
                gVar = this.f201667m;
                va5.c cVar2 = this.f201668n;
                long j17 = this.f201669o;
                Result.Companion companion = Result.INSTANCE;
                va5.d dVar = subsamplingImage.f380710a;
                this.f201665h = subsamplingImage;
                this.f201661d = gVar;
                this.f201662e = cVar2;
                this.f201663f = j17;
                this.f201664g = 1;
                va5.f fVar = ((va5.e) dVar).f380705a;
                if (fVar == aVar) {
                    return aVar;
                }
                cVar = cVar2;
                obj = fVar;
                j16 = j17;
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j16 = this.f201663f;
                cVar = (va5.c) this.f201662e;
                gVar = (va5.g) this.f201661d;
                subsamplingImage = (va5.k) this.f201665h;
                ResultKt.throwOnFailure(obj);
            }
            va5.f imageSource = (va5.f) obj;
            ((a) gVar).getClass();
            kotlin.jvm.internal.o.g(subsamplingImage, "subsamplingImage");
            kotlin.jvm.internal.o.g(imageSource, "imageSource");
            d dVar2 = new d(subsamplingImage, imageSource, subsamplingImage.f380711b);
            try {
                va5.c cVar3 = (va5.c) ((oh5.n) dVar2.f201556i).getValue();
                if (cVar == null || !kotlin.jvm.internal.o.b(cVar, cVar3)) {
                    q0.a(cVar3, gVar, j16);
                }
                dVar2.a();
                objM311constructorimpl = Result.m311constructorimpl(dVar2);
            } catch (Exception e16) {
                try {
                    dVar2.close();
                } catch (RuntimeException e17) {
                    throw e17;
                } catch (Exception unused) {
                }
                throw e16;
            }
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        return Result.m310boximpl(objM311constructorimpl);
    }
}
