package v0;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class g1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f377448d;

    /* renamed from: e, reason: collision with root package name */
    public Object f377449e;

    /* renamed from: f, reason: collision with root package name */
    public Object f377450f;

    /* renamed from: g, reason: collision with root package name */
    public int f377451g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f377452h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ e1 f377453i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ h1 f377454m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.l f377455n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(e1 e1Var, h1 h1Var, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f377453i = e1Var;
        this.f377454m = h1Var;
        this.f377455n = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        g1 g1Var = new g1(this.f377453i, this.f377454m, this.f377455n, continuation);
        g1Var.f377452h = obj;
        return g1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        h1 h1Var;
        f1 f1Var;
        boolean z16;
        di5.l lVar;
        f1 f1Var2;
        Object obj2;
        Object obj3;
        f1 f1Var3;
        h1 h1Var2;
        Throwable th6;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        uh5.a aVar = uh5.a.f373049d;
        ?? r16 = this.f377451g;
        try {
            try {
                if (r16 == 0) {
                    ResultKt.throwOnFailure(obj);
                    th5.l f7257e = ((kotlinx.coroutines.x0) this.f377452h).getF7257e();
                    int i16 = kotlinx.coroutines.q2.K0;
                    th5.i iVar = f7257e.get(kotlinx.coroutines.p2.f293217d);
                    kotlin.jvm.internal.o.d(iVar);
                    f1 f1Var4 = new f1(this.f377453i, (kotlinx.coroutines.q2) iVar);
                    do {
                        h1Var = this.f377454m;
                        AtomicReference atomicReference3 = h1Var.f377468a;
                        f1Var = (f1) atomicReference3.get();
                        z16 = false;
                        if (f1Var != null) {
                            if (!(f1Var4.f377438a.compareTo(f1Var.f377438a) >= 0)) {
                                throw new CancellationException("Current mutation had a higher priority");
                            }
                        }
                        while (true) {
                            if (atomicReference3.compareAndSet(f1Var, f1Var4)) {
                                z16 = true;
                                break;
                            }
                            if (atomicReference3.get() != f1Var) {
                                break;
                            }
                        }
                    } while (!z16);
                    if (f1Var != null) {
                        kotlinx.coroutines.o2.a(f1Var.f377439b, null, 1, null);
                    }
                    kotlinx.coroutines.sync.d dVar = h1Var.f377469b;
                    this.f377452h = f1Var4;
                    this.f377448d = dVar;
                    di5.l lVar2 = this.f377455n;
                    this.f377449e = lVar2;
                    this.f377450f = h1Var;
                    this.f377451g = 1;
                    kotlinx.coroutines.sync.k kVar = (kotlinx.coroutines.sync.k) dVar;
                    if (kVar.b(null, this) == aVar) {
                        return aVar;
                    }
                    lVar = lVar2;
                    f1Var2 = f1Var4;
                    obj2 = kVar;
                } else {
                    if (r16 != 1) {
                        if (r16 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        h1Var2 = (h1) this.f377449e;
                        obj3 = (kotlinx.coroutines.sync.d) this.f377448d;
                        f1Var3 = (f1) this.f377452h;
                        try {
                            ResultKt.throwOnFailure(obj);
                            atomicReference2 = h1Var2.f377468a;
                            while (!atomicReference2.compareAndSet(f1Var3, null) && atomicReference2.get() == f1Var3) {
                            }
                            ((kotlinx.coroutines.sync.k) obj3).d(null);
                            return obj;
                        } catch (Throwable th7) {
                            th6 = th7;
                            atomicReference = h1Var2.f377468a;
                            while (!atomicReference.compareAndSet(f1Var3, null)) {
                            }
                            throw th6;
                        }
                    }
                    h1 h1Var3 = (h1) this.f377450f;
                    lVar = (di5.l) this.f377449e;
                    Object obj4 = (kotlinx.coroutines.sync.d) this.f377448d;
                    f1Var2 = (f1) this.f377452h;
                    ResultKt.throwOnFailure(obj);
                    h1Var = h1Var3;
                    obj2 = obj4;
                }
                this.f377452h = f1Var2;
                this.f377448d = obj3;
                this.f377449e = h1Var;
                this.f377450f = null;
                this.f377451g = 2;
                Object objInvoke = lVar.invoke(this);
                if (objInvoke == aVar) {
                    return aVar;
                }
                h1Var2 = h1Var;
                obj = objInvoke;
                f1Var3 = f1Var2;
                atomicReference2 = h1Var2.f377468a;
                while (!atomicReference2.compareAndSet(f1Var3, null)) {
                }
                ((kotlinx.coroutines.sync.k) obj3).d(null);
                return obj;
            } catch (Throwable th8) {
                f1Var3 = f1Var2;
                h1Var2 = h1Var;
                th6 = th8;
                atomicReference = h1Var2.f377468a;
                while (!atomicReference.compareAndSet(f1Var3, null) && atomicReference.get() == f1Var3) {
                }
                throw th6;
            }
            obj3 = obj2;
        } catch (Throwable th9) {
            ((kotlinx.coroutines.sync.k) r16).d(null);
            throw th9;
        }
    }
}
