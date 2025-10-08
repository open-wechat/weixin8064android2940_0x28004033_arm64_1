package a95;

import android.opengl.GLES20;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class s0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ a1 f1944d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(a1 a1Var, Continuation continuation) {
        super(2, continuation);
        this.f1944d = a1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s0(this.f1944d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s0 s0Var = (s0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        s0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        i95.i iVar;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        a1 a1Var = this.f1944d;
        a1Var.f1826p.a();
        oh5.g gVar = a1Var.f1828r;
        if (gVar.isInitialized() && (iVar = (i95.i) gVar.getValue()) != null) {
            iVar.a();
        }
        a1Var.f1823m.getClass();
        i95.k kVar = a1Var.f1824n;
        kVar.getClass();
        m2.j("MicroMsg.YuvRenderLogic", "release", null);
        GLES20.glDeleteProgram(((j95.a) ((oh5.n) kVar.f268598a).getValue()).f278727m);
        return oh5.f0.f319900a;
    }
}
