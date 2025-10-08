package v53;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f378802d;

    /* renamed from: e */
    public final /* synthetic */ p f378803e;

    /* renamed from: f */
    public final /* synthetic */ h f378804f;

    /* renamed from: g */
    public final /* synthetic */ List f378805g;

    /* renamed from: h */
    public final /* synthetic */ x0 f378806h;

    /* renamed from: i */
    public final /* synthetic */ di5.l f378807i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(p pVar, h hVar, List list, x0 x0Var, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f378803e = pVar;
        this.f378804f = hVar;
        this.f378805g = list;
        this.f378806h = x0Var;
        this.f378807i = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f378803e, this.f378804f, this.f378805g, this.f378806h, this.f378807i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f378802d;
        p pVar = this.f378803e;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.sync.m mVar = pVar.f378860a;
                this.f378802d = 1;
                if (((kotlinx.coroutines.sync.o) mVar).a(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    if (i16 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return (List) obj;
                }
                ResultKt.throwOnFailure(obj);
            }
            int i17 = pVar.f378861b + 1;
            pVar.f378861b = i17;
            pVar.f378862c = Math.max(i17, pVar.f378862c);
            h hVar = this.f378804f;
            hVar.f378797b++;
            p pVar2 = this.f378803e;
            List list = this.f378805g;
            x0 x0Var = this.f378806h;
            di5.l lVar = this.f378807i;
            this.f378802d = 2;
            obj = p.b(pVar2, list, x0Var, lVar, hVar, this);
            if (obj == aVar) {
                return aVar;
            }
            return (List) obj;
        } finally {
            pVar.f378861b--;
            ((kotlinx.coroutines.sync.o) pVar.f378860a).b();
        }
    }
}
