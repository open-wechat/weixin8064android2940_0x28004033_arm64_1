package s72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f352893d;

    /* renamed from: e, reason: collision with root package name */
    public int f352894e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f352895f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f352896g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(k kVar, long j16, Continuation continuation) {
        super(2, continuation);
        this.f352895f = kVar;
        this.f352896g = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f352895f, this.f352896g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f352894e;
        k kVar = this.f352895f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            qb2.h4 h4VarT3 = kVar.T3();
            String str2 = h4VarT3 != null ? h4VarT3.f334434a : null;
            this.f352893d = str2;
            this.f352894e = 1;
            if (kotlinx.coroutines.j1.b(this.f352896g, this) == aVar) {
                return aVar;
            }
            str = str2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.f352893d;
            ResultKt.throwOnFailure(obj);
        }
        qb2.h4 h4VarT32 = kVar.T3();
        if (kotlin.jvm.internal.o.b(str, h4VarT32 != null ? h4VarT32.f334434a : null)) {
            kVar.V3();
            d dVar = (d) kVar.A3(d.class);
            if (dVar != null) {
                dVar.f352868h = null;
            }
        }
        return oh5.f0.f319900a;
    }
}
