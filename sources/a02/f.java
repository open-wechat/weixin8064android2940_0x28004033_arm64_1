package a02;

import di5.p;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class f extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f76d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f77e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f78f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f79g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(l lVar, List list, di5.l lVar2, Continuation continuation) {
        super(2, continuation);
        this.f77e = lVar;
        this.f78f = list;
        this.f79g = lVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f77e, this.f78f, this.f79g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f76d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f76d = 1;
            obj = this.f77e.L3(this.f78f, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f79g.invoke(Boolean.valueOf(((Boolean) obj).booleanValue()));
        return f0.f319900a;
    }
}
