package wf1;

import bv4.n0;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import rt.b0;

/* loaded from: classes7.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f391554d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f391555e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f391556f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(String str, Map map, Continuation continuation) {
        super(2, continuation);
        this.f391555e = str;
        this.f391556f = map;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f391555e, this.f391556f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f391554d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            bv4.m mVarC = n0.c(b0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            String str = this.f391555e;
            Map map = this.f391556f;
            this.f391554d = 1;
            if (b0.If((b0) mVarC, str, null, 0.0f, map, this, 4, null) == aVar) {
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
