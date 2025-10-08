package a02;

import di5.p;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class d extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f68d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f69e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f70f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f71g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(l lVar, List list, di5.l lVar2, Continuation continuation) {
        super(2, continuation);
        this.f69e = lVar;
        this.f70f = list;
        this.f71g = lVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f69e, this.f70f, this.f71g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f68d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f68d = 1;
            obj = this.f69e.I3(this.f70f, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f71g.invoke(Boolean.valueOf(((Boolean) obj).booleanValue()));
        return f0.f319900a;
    }
}
