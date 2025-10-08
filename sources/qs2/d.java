package qs2;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.r;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes7.dex */
public final class d extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f339513d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f339514e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f339515f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LifecycleScope f339516g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g f339517h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(o oVar, String str, LifecycleScope lifecycleScope, g gVar, Continuation continuation) {
        super(2, continuation);
        this.f339514e = oVar;
        this.f339515f = str;
        this.f339516g = lifecycleScope;
        this.f339517h = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f339514e, this.f339515f, this.f339516g, this.f339517h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f339513d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            zt0.c cVar = zt0.d.f447376a;
            o commReqResp = this.f339514e;
            kotlin.jvm.internal.o.f(commReqResp, "$commReqResp");
            kotlinx.coroutines.flow.j jVarA = cVar.a(commReqResp);
            c cVar2 = new c(this.f339515f, this.f339516g, this.f339517h);
            this.f339513d = 1;
            if (((r) jVarA).a(cVar2, this) == aVar) {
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
