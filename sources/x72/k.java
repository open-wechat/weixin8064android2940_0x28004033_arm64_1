package x72;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.plugin.finder.live.view.kc;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f421218d;

    /* renamed from: e, reason: collision with root package name */
    public Object f421219e;

    /* renamed from: f, reason: collision with root package name */
    public int f421220f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f421221g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l f421222h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, Continuation continuation) {
        super(2, continuation);
        this.f421222h = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        k kVar = new k(this.f421222h, continuation);
        kVar.f421221g = obj;
        return kVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        l lVar;
        x0 x0Var;
        ViewGroup viewGroup;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f421220f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var2 = (x0) this.f421221g;
            lVar = this.f421222h;
            ViewGroup viewGroup2 = lVar.f421223m;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
                this.f421221g = x0Var2;
                this.f421218d = lVar;
                this.f421219e = viewGroup2;
                this.f421220f = 1;
                if (l.N3(lVar, 3, this) == aVar) {
                    return aVar;
                }
                x0Var = x0Var2;
                viewGroup = viewGroup2;
            }
            return f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        viewGroup = (ViewGroup) this.f421219e;
        lVar = (l) this.f421218d;
        x0Var = (x0) this.f421221g;
        ResultKt.throwOnFailure(obj);
        viewGroup.setVisibility(8);
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        kc kcVar = lVar.f208501e;
        s.a(context, kcVar instanceof k0 ? (k0) kcVar : null, x0Var, null);
        return f0.f319900a;
    }
}
