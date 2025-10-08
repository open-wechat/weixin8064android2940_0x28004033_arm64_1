package rq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class j3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f348049d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c5 f348050e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f348051f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(c5 c5Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f348050e = c5Var;
        this.f348051f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j3(this.f348050e, this.f348051f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348049d;
        c5 c5Var = this.f348050e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            c5Var.getClass();
            com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(this.f348051f));
            if (r6Var.m()) {
                r6Var.l();
            }
            com.tencent.mm.sdk.platformtools.m2.j("MovieComp.MainComposingUIC", "reportMaasExportCanceled", null);
            ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).cb("MCExport", "MJMovieComposing", "", 1);
            ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).cb("CompressVideo", "", "", 1);
            c5Var.C4();
            c5Var.g4();
            c5Var.J4(p1.f348235f);
            this.f348049d = 1;
            if (c5Var.E4(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                sq0.e eVar = c5Var.f347828p0;
                eVar.getClass();
                eVar.a(sq0.c.f357920m);
                js0.m7 m7Var = (js0.m7) c5Var.E3().O3();
                kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.z0(m7Var, null), 3, null);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        i3 i3Var = new i3(c5Var, null);
        this.f348049d = 2;
        if (kotlinx.coroutines.l.g(f3Var, i3Var, this) == aVar) {
            return aVar;
        }
        sq0.e eVar2 = c5Var.f347828p0;
        eVar2.getClass();
        eVar2.a(sq0.c.f357920m);
        js0.m7 m7Var2 = (js0.m7) c5Var.E3().O3();
        kotlinx.coroutines.l.d(m7Var2.ga(), null, null, new js0.z0(m7Var2, null), 3, null);
        return oh5.f0.f319900a;
    }
}
