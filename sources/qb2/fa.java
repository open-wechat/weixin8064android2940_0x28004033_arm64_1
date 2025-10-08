package qb2;

import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class fa extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f334363d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ha f334364e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMFinderUI f334365f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa(ha haVar, MMFinderUI mMFinderUI, Continuation continuation) {
        super(2, continuation);
        this.f334364e = haVar;
        this.f334365f = mMFinderUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new fa(this.f334364e, this.f334365f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((fa) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f334363d;
        ha haVar = this.f334364e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            MMFinderUI this_apply = this.f334365f;
            kotlin.jvm.internal.o.f(this_apply, "$this_apply");
            this.f334363d = 1;
            obj = ha.a(haVar, this_apply, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!zBooleanValue) {
            com.tencent.mm.sdk.platformtools.m2.j(haVar.f334458b, "changeScreenToUserLandscape failed, no permission", null);
        }
        return f0Var;
    }
}
