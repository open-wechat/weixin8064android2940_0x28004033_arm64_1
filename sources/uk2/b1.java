package uk2;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wk2.h4;

/* loaded from: classes3.dex */
public final class b1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f373610d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f373611e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f373612f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(m82.h hVar, Continuation continuation, h1 h1Var, boolean z16) {
        super(2, continuation);
        this.f373610d = hVar;
        this.f373611e = h1Var;
        this.f373612f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b1(this.f373610d, continuation, this.f373611e, this.f373612f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        b1 b1Var = (b1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        b1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        h1 h1Var = this.f373611e;
        int iU0 = h1Var.f373700h.u0();
        boolean z16 = this.f373612f;
        if (iU0 == 0 || h1Var.u(z16)) {
            if (h1Var.u(z16)) {
                h1Var.K();
            }
            h1Var.n().setVisibility(0);
            h1Var.l().setVisibility(8);
            View viewA = h1Var.k().A();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewA, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal", "onGetShoppingListFail", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewA.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewA, "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal", "onGetShoppingListFail", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            h1Var.p().setVisibility(8);
            h4 h4Var = h1Var.f373705p;
            if (h4Var != null) {
                h4Var.a(false, h1Var.v(), false);
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "onGetShoppingListFail", null);
            h1Var.k().g();
        }
        return oh5.f0.f319900a;
    }
}
