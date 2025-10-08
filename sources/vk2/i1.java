package vk2;

import android.content.Context;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.b15;

/* loaded from: classes3.dex */
public final class i1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f383786d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b15 f383787e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(l1 l1Var, b15 b15Var, Continuation continuation) {
        super(2, continuation);
        this.f383786d = l1Var;
        this.f383787e = b15Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i1(this.f383786d, this.f383787e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i1 i1Var = (i1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        i1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Context context = this.f383786d.f383824h;
        int i16 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.f198353c = this.f383787e.getString(7);
        b4Var.c();
        return oh5.f0.f319900a;
    }
}
