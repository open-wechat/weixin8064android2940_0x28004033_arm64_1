package th1;

import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f364486d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r3 f364487e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(v vVar, r3 r3Var, Continuation continuation) {
        super(2, continuation);
        this.f364486d = vVar;
        this.f364487e = r3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f364486d, this.f364487e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k kVar = (k) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        kVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        r3 dialog = this.f364487e;
        kotlin.jvm.internal.o.f(dialog, "$dialog");
        v vVar = this.f364486d;
        vVar.getClass();
        com.tencent.mm.plugin.backup.roambackup.q0.f87256a.l(vVar.f364542i, new p(System.currentTimeMillis(), vVar, dialog));
        return oh5.f0.f319900a;
    }
}
