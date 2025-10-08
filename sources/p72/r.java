package p72;

import com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ShellView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f325630d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShellView f325631e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(ShellView shellView, Continuation continuation) {
        super(2, continuation);
        this.f325631e = shellView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f325631e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f325630d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f325630d = 1;
            if (ShellView.b(this.f325631e, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
