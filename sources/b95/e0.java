package b95;

import com.tencent.tavkit.component.TAVExporter;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes12.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ int f13573d;

    /* renamed from: e */
    public final /* synthetic */ g0 f13574e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(int i16, g0 g0Var, Continuation continuation) {
        super(2, continuation);
        this.f13573d = i16;
        this.f13574e = g0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e0(this.f13573d, this.f13574e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e0 e0Var = (e0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        e0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        rd4.a aVar;
        uh5.a aVar2 = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        g0 g0Var = this.f13574e;
        int i16 = this.f13573d;
        if (i16 == 480) {
            rd4.a aVar3 = g0Var.f13581f;
            if (aVar3 != null) {
                aVar3.g(640, 480);
            }
        } else if (i16 == 720 && (aVar = g0Var.f13581f) != null) {
            aVar.g(1280, TAVExporter.VIDEO_EXPORT_WIDTH);
        }
        return oh5.f0.f319900a;
    }
}
