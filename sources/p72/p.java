package p72;

import com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ShellView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f325627d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShellView f325628e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(ShellView shellView, Continuation continuation) {
        super(2, continuation);
        this.f325628e = shellView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f325628e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f325627d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f325627d = 1;
            if (ShellView.a(this.f325628e, this) == aVar) {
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
