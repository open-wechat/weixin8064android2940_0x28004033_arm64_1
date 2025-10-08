package al5;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes11.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f4273d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.j[] f4274e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4275f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f4276g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ zk5.w f4277h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(kotlinx.coroutines.flow.j[] jVarArr, int i16, AtomicInteger atomicInteger, zk5.w wVar, Continuation continuation) {
        super(2, continuation);
        this.f4274e = jVarArr;
        this.f4275f = i16;
        this.f4276g = atomicInteger;
        this.f4277h = wVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z(this.f4274e, this.f4275f, this.f4276g, this.f4277h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f4273d;
        AtomicInteger atomicInteger = this.f4276g;
        zk5.w wVar = this.f4277h;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.j[] jVarArr = this.f4274e;
                int i17 = this.f4275f;
                kotlinx.coroutines.flow.j jVar = jVarArr[i17];
                y yVar = new y(wVar, i17);
                this.f4273d = 1;
                if (jVar.a(yVar, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                zk5.x0.a(wVar, null, 1, null);
            }
            return oh5.f0.f319900a;
        } finally {
            if (atomicInteger.decrementAndGet() == 0) {
                zk5.x0.a(wVar, null, 1, null);
            }
        }
    }
}
