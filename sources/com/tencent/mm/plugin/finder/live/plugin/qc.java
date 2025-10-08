package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.z05;

/* loaded from: classes3.dex */
public final class qc extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f107972d;

    /* renamed from: e */
    public int f107973e;

    /* renamed from: f */
    public final /* synthetic */ wc f107974f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc(wc wcVar, Continuation continuation) {
        super(2, continuation);
        this.f107974f = wcVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new qc(this.f107974f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((qc) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        wc wcVar;
        wq4.h40 h40VarA;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f107973e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            wc wcVar2 = this.f107974f;
            com.tencent.mm.protobuf.g gVar = ((zd2.g0) wcVar2.P0(zd2.g0.class)).f443781g;
            if (gVar != null) {
                bv4.m mVarC = bv4.n0.c(pp2.f5.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                Context context = wcVar2.f3734d.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                this.f107972d = wcVar2;
                this.f107973e = 1;
                obj = ((dz0.w6) ((pp2.f5) mVarC)).de(context, gVar, false, this);
                if (obj == aVar) {
                    return aVar;
                }
                wcVar = wcVar2;
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        wcVar = (wc) this.f107972d;
        ResultKt.throwOnFailure(obj);
        z05 z05Var = (z05) obj;
        if (z05Var != null && (h40VarA = com.tencent.mm.plugin.finder.assist.n9.a(z05Var)) != null) {
            TextView textView = wcVar.f108854t;
            if (textView != null) {
                textView.setTextSize(14.0f);
            }
            TextView textView2 = wcVar.f108854t;
            if (textView2 != null) {
                textView2.setAlpha(0.5f);
            }
            TextView textView3 = wcVar.f108853s;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            TextView textView4 = wcVar.f108853s;
            if (textView4 != null) {
                textView4.setText(h40VarA.getString(1));
            }
            View view = wcVar.f108852r;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveChargePayLazyPlugin$initView$6", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveChargePayLazyPlugin$initView$6", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ImageView imageView = wcVar.f108851q;
            if (imageView != null) {
                vu0.a.b().g(h40VarA.getString(2), imageView);
            }
            TextView textView5 = wcVar.f108853s;
            if (textView5 != null) {
                int width = wcVar.f3734d.getWidth();
                ViewGroup viewGroup = wcVar.f108857w;
                textView5.setMaxWidth((width - (viewGroup != null ? viewGroup.getWidth() : 0)) - s65.x.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 72.0f));
            }
        }
        return oh5.f0.f319900a;
    }
}
