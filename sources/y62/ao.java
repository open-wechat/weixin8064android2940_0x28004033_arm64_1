package y62;

import android.content.res.Resources;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ao extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ to f430246d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao(to toVar, Continuation continuation) {
        super(2, continuation);
        this.f430246d = toVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ao(this.f430246d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        ao aoVar = (ao) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        aoVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.plugin.finder.live.view.kc kcVar = this.f430246d.f208501e;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null;
        if (k0Var != null) {
            String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.nmj);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            k0Var.showCenterCustomizeToast(string, R.raw.icons_outlined_done);
        }
        return oh5.f0.f319900a;
    }
}
