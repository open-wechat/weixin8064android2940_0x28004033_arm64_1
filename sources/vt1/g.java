package vt1;

import com.tencent.mm.plugin.emoji.editor.widgets.CircularProgressBar;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f386029d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i2 f386030e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CircularProgressBar f386031f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i2 i2Var, CircularProgressBar circularProgressBar, Continuation continuation) {
        super(2, continuation);
        this.f386030e = i2Var;
        this.f386031f = circularProgressBar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f386030e, this.f386031f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f386029d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f fVar = new f(this.f386031f);
            this.f386029d = 1;
            if (((g3) this.f386030e).a(fVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
