package b95;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f13591d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f13592e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f13593f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d95.q f13594g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, int i16, d95.q qVar, Continuation continuation) {
        super(2, continuation);
        this.f13592e = jVar;
        this.f13593f = i16;
        this.f13594g = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f13592e, this.f13593f, this.f13594g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Exception {
        Object objInvoke;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f13591d;
        int i17 = this.f13593f;
        d95.q qVar = this.f13594g;
        j jVar = this.f13592e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            di5.q qVar2 = jVar.f13611h;
            Integer num = new Integer(i17);
            g gVar = new g(jVar, qVar);
            this.f13591d = 1;
            objInvoke = qVar2.invoke(num, gVar, this);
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
        d95.l lVar = (d95.l) qVar;
        String str = lVar.f209330c;
        if (lVar.f209328a) {
            m2.e(str, "setSurface: encode mode can not set surface", null);
            throw new Exception("encode mode can not set surface");
        }
        m2.j(str, "setSurface: set surface", null);
        lVar.f209332e = surface;
        kotlinx.coroutines.l.d(jVar.f13612i, null, null, new e(qVar, i17, jVar, null), 3, null);
        h95.h hVar = jVar.f13610g;
        f fVar = new f(qVar, null);
        this.f13591d = 2;
        if (kotlinx.coroutines.l.g(hVar, fVar, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
