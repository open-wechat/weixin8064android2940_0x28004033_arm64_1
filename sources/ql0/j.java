package ql0;

import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f337938d;

    /* renamed from: e */
    public final /* synthetic */ x f337939e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(x xVar, Continuation continuation) {
        super(2, continuation);
        this.f337939e = xVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f337939e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f337938d;
        x xVar = this.f337939e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Surface surface = xVar.f337971i;
            if (!(surface != null && surface.isValid())) {
                this.f337938d = 1;
                if (xVar.m("getGLInputTexture", new k(xVar, true, null), this) == aVar) {
                    return aVar;
                }
            }
            return xVar.f337971i;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        xVar.f337971i = new Surface(xVar.f337970h);
        StringBuilder sb6 = new StringBuilder("create texture:[");
        sb6.append(xVar.f337969g);
        sb6.append("] surface:[");
        Surface surface2 = xVar.f337971i;
        sb6.append(surface2 != null ? new Integer(surface2.hashCode()) : null);
        sb6.append("] name:");
        sb6.append(Thread.currentThread().getName());
        m2.j("MicroMsg.Camera.GLEnvBuilder", sb6.toString(), null);
        return xVar.f337971i;
    }
}
