package ql0;

import android.os.Process;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f337953d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f337954e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(x xVar, Continuation continuation) {
        super(2, continuation);
        this.f337954e = xVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f337954e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objA;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f337953d;
        f0 f0Var = f0.f319900a;
        x xVar = this.f337954e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            xVar.f337974o = um0.g.l(um0.i.f374260a, null, null, 1, 1, null, 16, null);
            cm0.p pVar = xVar.f337973n;
            pVar.f25098f = xVar.f337974o;
            this.f337953d = 1;
            pVar.getClass();
            m2.j("MicroMsg.Camera.CameraRenderPipeline", "setUpInGLEnv", null);
            pVar.f25099g = new rm0.f(0, 0, 0, 0, 2, 2);
            pVar.f25100h = new rm0.c(0, 0, 0, 0, 2, 2);
            pVar.f25101i = new rm0.e(0, 0, 0, 0, 0, 0, 48, null);
            c cVar = pVar.f25102m;
            if (cVar == null || (objA = cVar.a(this)) != aVar) {
                objA = f0Var;
            }
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Continuation continuation = xVar.f337976q;
        if (continuation != null) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(f0Var));
        }
        xVar.f337976q = null;
        m2.j("MicroMsg.Camera.GLEnvBuilder", "gl env set up finish,thread-id:[" + Process.myTid() + "] name:" + Thread.currentThread().getName(), null);
        return f0Var;
    }
}
