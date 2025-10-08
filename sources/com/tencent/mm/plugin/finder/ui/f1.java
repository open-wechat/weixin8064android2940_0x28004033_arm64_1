package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class f1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderBlackListUI f121440d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(FinderBlackListUI finderBlackListUI, Continuation continuation) {
        super(2, continuation);
        this.f121440d = finderBlackListUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f1(this.f121440d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f1 f1Var = (f1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        f1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        View view;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        int i16 = FinderBlackListUI.A;
        FinderBlackListUI finderBlackListUI = this.f121440d;
        finderBlackListUI.T6();
        if (finderBlackListUI.f120820t.isEmpty() && (view = finderBlackListUI.f120825y) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderBlackListUI$doGetBlackListScene$2$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/ui/FinderBlackListUI$doGetBlackListScene$2$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
