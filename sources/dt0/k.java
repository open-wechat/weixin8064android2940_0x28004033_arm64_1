package dt0;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import j1.p4;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import th5.n;

/* loaded from: classes12.dex */
public final class k extends vh5.l implements p {

    /* renamed from: d */
    public Object f215946d;

    /* renamed from: e */
    public int f215947e;

    /* renamed from: f */
    public final /* synthetic */ fj0.b f215948f;

    /* renamed from: g */
    public final /* synthetic */ l f215949g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(fj0.b bVar, l lVar, Continuation continuation) {
        super(2, continuation);
        this.f215948f = bVar;
        this.f215949g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f215948f, this.f215949g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f215947e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            fj0.b bVar = this.f215948f;
            this.f215946d = bVar;
            this.f215947e = 1;
            n nVar = new n(uh5.f.b(this));
            j jVar = new j(nVar);
            gj0.c cVar = (gj0.c) bVar;
            cVar.getClass();
            cVar.f247285d = jVar;
            bVar.a();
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
        Bitmap bitmap = (Bitmap) obj;
        f0 f0Var2 = f0.f319900a;
        if (bitmap != null) {
            d2.a aVar2 = new d2.a(a2.e.b(bitmap), 0L, 0L, 6, null);
            l lVar = this.f215949g;
            ((p4) lVar.f215951m).setValue(aVar2);
            ((p4) lVar.f215952n).setValue(Boolean.TRUE);
            m2.j("MicroMsg.ImageLoaderPainter", "get img from network " + lVar.f215950i, null);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.s("MicroMsg.ImageLoaderPainter", "get from network error", null);
        }
        return f0Var2;
    }
}
