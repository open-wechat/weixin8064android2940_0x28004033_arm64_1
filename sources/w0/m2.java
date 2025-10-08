package w0;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class m2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f387971d;

    /* renamed from: e, reason: collision with root package name */
    public Object f387972e;

    /* renamed from: f, reason: collision with root package name */
    public Object f387973f;

    /* renamed from: g, reason: collision with root package name */
    public Object f387974g;

    /* renamed from: h, reason: collision with root package name */
    public int f387975h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f387976i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ k2 f387977m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ n2 f387978n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ di5.p f387979o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f387980p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(k2 k2Var, n2 n2Var, di5.p pVar, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f387977m = k2Var;
        this.f387978n = n2Var;
        this.f387979o = pVar;
        this.f387980p = obj;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        m2 m2Var = new m2(this.f387977m, this.f387978n, this.f387979o, this.f387980p, continuation);
        m2Var.f387976i = obj;
        return m2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        n2 n2Var;
        l2 l2Var;
        boolean z16;
        Object obj2;
        l2 l2Var2;
        kotlinx.coroutines.sync.d dVar;
        di5.p pVar;
        l2 l2Var3;
        n2 n2Var2;
        Throwable th6;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        uh5.a aVar = uh5.a.f373049d;
        ?? r16 = this.f387975h;
        try {
            try {
                if (r16 == 0) {
                    ResultKt.throwOnFailure(obj);
                    th5.l f7257e = ((kotlinx.coroutines.x0) this.f387976i).getF7257e();
                    int i16 = kotlinx.coroutines.q2.K0;
                    th5.i iVar = f7257e.get(kotlinx.coroutines.p2.f293217d);
                    kotlin.jvm.internal.o.d(iVar);
                    l2 l2Var4 = new l2(this.f387977m, (kotlinx.coroutines.q2) iVar);
                    do {
                        n2Var = this.f387978n;
                        AtomicReference atomicReference3 = n2Var.f387994a;
                        l2Var = (l2) atomicReference3.get();
                        z16 = false;
                        if (l2Var != null) {
                            if (!(l2Var4.f387967a.compareTo(l2Var.f387967a) >= 0)) {
                                throw new CancellationException("Current mutation had a higher priority");
                            }
                        }
                        while (true) {
                            if (atomicReference3.compareAndSet(l2Var, l2Var4)) {
                                z16 = true;
                                break;
                            }
                            if (atomicReference3.get() != l2Var) {
                                break;
                            }
                        }
                    } while (!z16);
                    if (l2Var != null) {
                        kotlinx.coroutines.o2.a(l2Var.f387968b, null, 1, null);
                    }
                    kotlinx.coroutines.sync.d dVar2 = n2Var.f387995b;
                    this.f387976i = l2Var4;
                    this.f387971d = dVar2;
                    di5.p pVar2 = this.f387979o;
                    this.f387972e = pVar2;
                    Object obj3 = this.f387980p;
                    this.f387973f = obj3;
                    this.f387974g = n2Var;
                    this.f387975h = 1;
                    kotlinx.coroutines.sync.k kVar = (kotlinx.coroutines.sync.k) dVar2;
                    if (kVar.b(null, this) == aVar) {
                        return aVar;
                    }
                    obj2 = obj3;
                    l2Var2 = l2Var4;
                    dVar = kVar;
                    pVar = pVar2;
                } else {
                    if (r16 != 1) {
                        if (r16 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n2Var2 = (n2) this.f387972e;
                        dVar = (kotlinx.coroutines.sync.d) this.f387971d;
                        l2Var3 = (l2) this.f387976i;
                        try {
                            ResultKt.throwOnFailure(obj);
                            atomicReference2 = n2Var2.f387994a;
                            while (!atomicReference2.compareAndSet(l2Var3, null) && atomicReference2.get() == l2Var3) {
                            }
                            ((kotlinx.coroutines.sync.k) dVar).d(null);
                            return obj;
                        } catch (Throwable th7) {
                            th6 = th7;
                            atomicReference = n2Var2.f387994a;
                            while (!atomicReference.compareAndSet(l2Var3, null)) {
                            }
                            throw th6;
                        }
                    }
                    n2 n2Var3 = (n2) this.f387974g;
                    obj2 = this.f387973f;
                    pVar = (di5.p) this.f387972e;
                    kotlinx.coroutines.sync.d dVar3 = (kotlinx.coroutines.sync.d) this.f387971d;
                    l2Var2 = (l2) this.f387976i;
                    ResultKt.throwOnFailure(obj);
                    n2Var = n2Var3;
                    dVar = dVar3;
                }
                this.f387976i = l2Var2;
                this.f387971d = dVar;
                this.f387972e = n2Var;
                this.f387973f = null;
                this.f387974g = null;
                this.f387975h = 2;
                Object objInvoke = pVar.invoke(obj2, this);
                if (objInvoke == aVar) {
                    return aVar;
                }
                n2Var2 = n2Var;
                obj = objInvoke;
                l2Var3 = l2Var2;
                atomicReference2 = n2Var2.f387994a;
                while (!atomicReference2.compareAndSet(l2Var3, null)) {
                }
                ((kotlinx.coroutines.sync.k) dVar).d(null);
                return obj;
            } catch (Throwable th8) {
                l2Var3 = l2Var2;
                n2Var2 = n2Var;
                th6 = th8;
                atomicReference = n2Var2.f387994a;
                while (!atomicReference.compareAndSet(l2Var3, null) && atomicReference.get() == l2Var3) {
                }
                throw th6;
            }
        } catch (Throwable th9) {
            ((kotlinx.coroutines.sync.k) r16).d(null);
            throw th9;
        }
    }
}
