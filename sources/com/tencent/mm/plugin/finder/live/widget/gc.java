package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class gc extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f111889d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ic f111890e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f111891f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc(ic icVar, View view, Continuation continuation) {
        super(2, continuation);
        this.f111890e = icVar;
        this.f111891f = view;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new gc(this.f111890e, this.f111891f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((gc) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f111889d;
        ic icVar = this.f111890e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            cc ccVar = icVar.f112071a.f111332j;
            cc ccVar2 = cc.f111427d;
            ImageView imageView = icVar.f112075e;
            ImageView imageView2 = icVar.f112074d;
            if (ccVar == ccVar2) {
                imageView2.setVisibility(0);
                imageView.setVisibility(8);
            } else {
                imageView2.setVisibility(8);
                imageView.setVisibility(0);
            }
            View view = icVar.f112072b;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveCommonGuideWidget$showWidget$2$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCommonGuideWidget$showWidget$2$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setAlpha", "(F)V");
            PopupWindow popupWindow = icVar.f112073c;
            View view2 = this.f111891f;
            popupWindow.showAtLocation(view2, 51, 0, 0);
            popupWindow.setOnDismissListener(null);
            icVar.f112072b.getViewTreeObserver().addOnPreDrawListener(new fc(icVar, view2));
            long j16 = icVar.f112071a.f111333k;
            this.f111889d = 1;
            if (kotlinx.coroutines.j1.b(j16, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        icVar.f112071a.f111324b.invoke();
        icVar.f112073c.dismiss();
        kotlinx.coroutines.q2 q2Var = icVar.f112077g;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        return oh5.f0.f319900a;
    }
}
