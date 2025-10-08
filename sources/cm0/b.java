package cm0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class b extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f25039d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f25040e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Runnable f25041f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, boolean z16, Runnable runnable, Continuation continuation) {
        super(2, continuation);
        this.f25039d = cVar;
        this.f25040e = z16;
        this.f25041f = runnable;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f25039d, this.f25040e, this.f25041f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        um0.h hVar = this.f25039d.f25046h;
        f0 f0Var = f0.f319900a;
        if (hVar == null && this.f25040e) {
            m2.j("MicroMsg.BaseCustomRenderCallback", "renderLaunch not exec for egl not ready", null);
            return f0Var;
        }
        this.f25041f.run();
        return f0Var;
    }
}
