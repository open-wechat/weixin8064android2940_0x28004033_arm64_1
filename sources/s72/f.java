package s72;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f352931d;

    /* renamed from: e, reason: collision with root package name */
    public int f352932e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f352933f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f352934g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(k kVar, long j16, Continuation continuation) {
        super(2, continuation);
        this.f352933f = kVar;
        this.f352934g = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f352933f, this.f352934g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f352932e;
        k kVar = this.f352933f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            qb2.h4 h4VarT3 = kVar.T3();
            String str2 = h4VarT3 != null ? h4VarT3.f334434a : null;
            this.f352931d = str2;
            this.f352932e = 1;
            if (kotlinx.coroutines.j1.b(this.f352934g, this) == aVar) {
                return aVar;
            }
            str = str2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.f352931d;
            ResultKt.throwOnFailure(obj);
        }
        qb2.h4 h4VarT32 = kVar.T3();
        if (kotlin.jvm.internal.o.b(str, h4VarT32 != null ? h4VarT32.f334434a : null)) {
            qb2.h4 h4VarT33 = kVar.T3();
            boolean z16 = false;
            if (h4VarT33 != null) {
                if (h4VarT33.f334438e == 4) {
                    z16 = true;
                }
            }
            if (z16) {
                qb2.h4 h4VarT34 = kVar.T3();
                if (h4VarT34 != null) {
                    h4VarT34.f334438e = 2;
                }
                BaseFinderFeed baseFinderFeed = kVar.f369882d.f369889h;
                kVar.N3(!kotlin.jvm.internal.o.b(str, (baseFinderFeed instanceof sf2.f1 ? (sf2.f1) baseFinderFeed : null) != null ? r8.f355338f : null));
            }
        }
        return oh5.f0.f319900a;
    }
}
