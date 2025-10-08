package a02;

import di5.p;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class h extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f83d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f84e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f85f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f86g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(l lVar, List list, di5.l lVar2, Continuation continuation) {
        super(2, continuation);
        this.f84e = lVar;
        this.f85f = list;
        this.f86g = lVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f84e, this.f85f, this.f86g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f83d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f83d = 1;
            obj = this.f84e.M3(this.f85f, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f86g.invoke(Boolean.valueOf(((Boolean) obj).booleanValue()));
        return f0.f319900a;
    }
}
