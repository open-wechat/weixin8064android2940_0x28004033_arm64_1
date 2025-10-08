package u75;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f370975d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f370976e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f370977f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a85.r f370978g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, int i16, a85.r rVar, Continuation continuation) {
        super(2, continuation);
        this.f370976e = jVar;
        this.f370977f = i16;
        this.f370978g = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f370976e, this.f370977f, this.f370978g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Exception {
        Object objInvoke;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f370975d;
        int i17 = this.f370977f;
        a85.r rVar = this.f370978g;
        j jVar = this.f370976e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            di5.q qVar = jVar.f371009h;
            Integer num = new Integer(i17);
            g gVar = new g(jVar, rVar);
            this.f370975d = 1;
            objInvoke = qVar.invoke(num, gVar, this);
            if (objInvoke == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
            objInvoke = obj;
        }
        Surface surface = new Surface((SurfaceTexture) objInvoke);
        a85.m mVar = (a85.m) rVar;
        String tag = mVar.f1612c;
        if (mVar.f1610a) {
            kotlin.jvm.internal.o.g(tag, "tag");
            n85.c.f309425a.e(tag, "setSurface: encode mode can not set surface", new Object[0]);
            throw new Exception("encode mode can not set surface");
        }
        kotlin.jvm.internal.o.g(tag, "tag");
        n85.c.f309425a.i(tag, "setSurface: set surface", new Object[0]);
        mVar.f1614e = surface;
        kotlinx.coroutines.l.d(jVar.f371010i, null, null, new e(rVar, i17, jVar, null), 3, null);
        e85.h hVar = jVar.f371008g;
        f fVar = new f(rVar, null);
        this.f370975d = 2;
        if (kotlinx.coroutines.l.g(hVar, fVar, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
