package e52;

import com.tencent.mm.plugin.finder.feed.model.loader.DataLoader;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes2.dex */
public final class e extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f218666d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f218667e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ DataLoader f218668f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g f218669g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(DataLoader dataLoader, g gVar, Continuation continuation) {
        super(2, continuation);
        this.f218668f = dataLoader;
        this.f218669g = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        e eVar = new e(this.f218668f, this.f218669g, continuation);
        eVar.f218667e = obj;
        return eVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f218666d;
        f0 f0Var2 = f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f218668f.getClass();
            f0Var = null;
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0Var2;
            }
            ResultKt.throwOnFailure(obj);
            f0Var = f0Var2;
        }
        if (f0Var == null) {
            this.f218667e = null;
            this.f218666d = 2;
            if (this.f218669g.a(this) == aVar) {
                return aVar;
            }
        }
        return f0Var2;
    }
}
