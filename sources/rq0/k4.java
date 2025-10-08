package rq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class k4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f348083d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f348084e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(c5 c5Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f348083d = c5Var;
        this.f348084e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k4(this.f348083d, this.f348084e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        c5 c5Var = this.f348083d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var2 = c5Var.Z;
        oh5.f0 f0Var = oh5.f0.f319900a;
        String str = this.f348084e;
        boolean z16 = false;
        if (r3Var2 == null) {
            c5Var.Z = com.tencent.mm.ui.widget.dialog.r3.g(c5Var.getContext(), str, false, 3, null);
            return f0Var;
        }
        if (r3Var2 != null) {
            if (str == null) {
                str = "";
            }
            r3Var2.setMessage(str);
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var3 = c5Var.Z;
        if (r3Var3 != null && r3Var3.isShowing()) {
            z16 = true;
        }
        if (!z16 && (r3Var = c5Var.Z) != null) {
            r3Var.show();
        }
        return f0Var;
    }
}
