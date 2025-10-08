package t65;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class j0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f361863d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(r0 r0Var, Continuation continuation) {
        super(2, continuation);
        this.f361863d = r0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j0(this.f361863d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j0 j0Var = (j0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.j("MicroMsg.ImageQueryMainUIC", "init engine done", null);
        yo.n nVar = yo.o.f438025c;
        r0 r0Var = this.f361863d;
        if (nVar != null) {
            nVar.a(r0Var.getActivity());
        }
        r3 r3Var = r0Var.f361895f;
        boolean z16 = false;
        if (r3Var != null && r3Var.isShowing()) {
            z16 = true;
        }
        if (z16) {
            r3 r3Var2 = r0Var.f361895f;
            if (r3Var2 != null) {
                r3Var2.dismiss();
            }
            r0Var.f361895f = null;
        }
        return oh5.f0.f319900a;
    }
}
