package u75;

import android.opengl.GLES20;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class u3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c4 f371210d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(c4 c4Var, Continuation continuation) {
        super(2, continuation);
        this.f371210d = c4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u3(this.f371210d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        u3 u3Var = (u3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        u3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        f85.j jVar;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        c4 c4Var = this.f371210d;
        c4Var.f370894p.a();
        oh5.g gVar = c4Var.f370896r;
        if (gVar.isInitialized() && (jVar = (f85.j) gVar.getValue()) != null) {
            jVar.a();
        }
        c4Var.f370891m.getClass();
        f85.l lVar = c4Var.f370892n;
        lVar.getClass();
        n85.c.f309425a.i("MicroMsg.YuvRenderLogic", "release", new Object[0]);
        GLES20.glDeleteProgram(((g85.a) ((oh5.n) lVar.f227390a).getValue()).f236766m);
        return oh5.f0.f319900a;
    }
}
