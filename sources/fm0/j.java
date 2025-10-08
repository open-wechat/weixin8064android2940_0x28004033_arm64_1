package fm0;

import com.tencent.mm.media.camera.view.control.ImproveCameraFocusView;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class j extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveCameraFocusView f231633d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(ImproveCameraFocusView improveCameraFocusView, Continuation continuation) {
        super(2, continuation);
        this.f231633d = improveCameraFocusView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f231633d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j jVar = (j) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        jVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ImproveCameraFocusView improveCameraFocusView = this.f231633d;
        improveCameraFocusView.f64917t = false;
        improveCameraFocusView.invalidate();
        return f0.f319900a;
    }
}
