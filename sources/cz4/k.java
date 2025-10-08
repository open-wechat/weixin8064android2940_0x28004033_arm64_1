package cz4;

import android.view.View;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f207162d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f207163e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(z zVar, View view, Continuation continuation) {
        super(2, continuation);
        this.f207162d = zVar;
        this.f207163e = view;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f207162d, this.f207163e, continuation);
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
        z zVar = this.f207162d;
        r3 r3Var = zVar.f207294h;
        boolean z16 = false;
        if (r3Var != null && r3Var.isShowing()) {
            z16 = true;
        }
        if (z16) {
            r3 r3Var2 = zVar.f207294h;
            if (r3Var2 != null) {
                r3Var2.dismiss();
            }
            zVar.f207294h = null;
        }
        zVar.J3(this.f207163e);
        return oh5.f0.f319900a;
    }
}
