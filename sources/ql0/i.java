package ql0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f337937d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(x xVar, Continuation continuation) {
        super(2, continuation);
        this.f337937d = xVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f337937d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        cm0.p pVar = this.f337937d.f337973n;
        pVar.getClass();
        try {
            um0.g gVar = um0.i.f374260a;
            lm0.c cVar = pVar.f25103n;
            if (cVar == null) {
                return null;
            }
            return gVar.t(cVar.f298746e, cVar.f298751m, cVar.f298752n);
        } catch (Exception e16) {
            m2.n("MicroMsg.Camera.CameraRenderPipeline", e16, "getCurrentFrame error", new Object[0]);
            return null;
        }
    }
}
