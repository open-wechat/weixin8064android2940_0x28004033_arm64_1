package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class i9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f106978d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s9 f106979e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i9(s9 s9Var, Continuation continuation) {
        super(2, continuation);
        this.f106979e = s9Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i9(this.f106979e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f106978d;
        s9 s9Var = this.f106979e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f106978d = 1;
            if (kotlinx.coroutines.j1.b(1000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                s9.s1(s9Var);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        s9.t1(s9Var, 1);
        View view = s9Var.f108234t;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorPreviewPlugin$checkFrameScaleTipsShow$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorPreviewPlugin$checkFrameScaleTipsShow$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f106978d = 2;
        if (kotlinx.coroutines.j1.b(5000L, this) == aVar) {
            return aVar;
        }
        s9.s1(s9Var);
        return oh5.f0.f319900a;
    }
}
