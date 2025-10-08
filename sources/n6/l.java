package n6;

import android.content.Context;
import android.graphics.drawable.Drawable;
import coil.size.OriginalSize;
import coil.size.PixelSize;
import coil.target.ImageViewTarget;
import j1.p4;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import oh5.f0;
import t6.c0;

/* loaded from: classes12.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f309085d;

    /* renamed from: e */
    public int f309086e;

    /* renamed from: f */
    public final /* synthetic */ s f309087f;

    /* renamed from: g */
    public final /* synthetic */ f f309088g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(s sVar, f fVar, Continuation continuation) {
        super(2, continuation);
        this.f309087f = sVar;
        this.f309088g = fVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f309087f, this.f309088g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        s sVar;
        Object hVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f309086e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s sVar2 = this.f309087f;
            k6.j jVar = (k6.j) ((p4) sVar2.f309110w).getValue();
            f fVar = this.f309088g;
            v6.j jVar2 = fVar.f309077b;
            Context context = jVar2.f379180a;
            jVar2.getClass();
            kotlin.jvm.internal.o.g(context, "context");
            v6.h hVar2 = new v6.h(jVar2, context);
            hVar2.f379157d = new r(sVar2);
            hVar2.H = null;
            hVar2.I = null;
            hVar2.f379153J = null;
            v6.d dVar = jVar2.G;
            if (dVar.f379137b == null) {
                long j16 = z1.k.f441026c;
                long j17 = fVar.f309078c;
                if (j17 != j16) {
                    hVar2.f379168o = new w6.e(new PixelSize(fi5.d.b(z1.k.d(j17)), fi5.d.b(z1.k.b(j17))));
                    hVar2.H = null;
                    hVar2.I = null;
                    hVar2.f379153J = null;
                } else {
                    hVar2.f379168o = new w6.e(OriginalSize.f25613d);
                    hVar2.H = null;
                    hVar2.I = null;
                    hVar2.f379153J = null;
                }
            }
            if (dVar.f379138c == null) {
                hVar2.f379169p = w6.g.FILL;
            }
            if (dVar.f379141f != w6.d.EXACT) {
                hVar2.f379172s = w6.d.INEXACT;
            }
            v6.j jVarA = hVar2.a();
            this.f309085d = sVar2;
            this.f309086e = 1;
            k6.p pVar = (k6.p) jVar;
            pVar.getClass();
            x6.b bVar = jVarA.f379182c;
            if (bVar instanceof x6.c) {
                c0 c0VarB = z6.d.b(((ImageViewTarget) ((x6.c) bVar)).f25616d);
                th5.i iVar = getContext().get(p2.f293217d);
                kotlin.jvm.internal.o.d(iVar);
                c0VarB.a((q2) iVar);
            }
            o0 o0Var = p1.f293214a;
            Object objG = kotlinx.coroutines.l.g(((yk5.a) b0.f293133a).f437514h, new k6.l(pVar, jVarA, null), this);
            if (objG == aVar) {
                return aVar;
            }
            sVar = sVar2;
            obj = objG;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sVar = (s) this.f309085d;
            ResultKt.throwOnFailure(obj);
        }
        v6.l lVar = (v6.l) obj;
        if (lVar instanceof v6.q) {
            v6.q qVar = (v6.q) lVar;
            hVar = new j(x.b(qVar.f379214a), qVar);
        } else {
            if (!(lVar instanceof v6.f)) {
                throw new oh5.j();
            }
            Drawable drawableA = lVar.a();
            hVar = new h(drawableA != null ? x.b(drawableA) : null, (v6.f) lVar);
        }
        ((p4) sVar.f309108u).setValue(hVar);
        return f0.f319900a;
    }
}
