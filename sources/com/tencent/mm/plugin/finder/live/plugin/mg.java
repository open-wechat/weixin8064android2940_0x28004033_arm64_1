package com.tencent.mm.plugin.finder.live.plugin;

import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class mg extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f107438d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sg f107439e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ oh5.o f107440f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mg(sg sgVar, oh5.o oVar, Continuation continuation) {
        super(2, continuation);
        this.f107439e = sgVar;
        this.f107440f = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new mg(this.f107439e, this.f107440f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((mg) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        Boolean boolValueOf;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f107438d;
        sg sgVar = this.f107439e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            sc2.e eVar = sgVar.f108269t;
            this.f107438d = 1;
            if (eVar.b(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        TextView textView = sgVar.f108270u;
        if (textView != null) {
            boolValueOf = Boolean.valueOf(textView.getVisibility() == 0);
        } else {
            boolValueOf = null;
        }
        TextView textView2 = sgVar.f108270u;
        if (textView2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(textView2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommonInfoPlugin$refreshViews$1$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(textView2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommonInfoPlugin$refreshViews$1$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView3 = sgVar.f108268s;
        if (textView3 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(textView3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommonInfoPlugin$refreshViews$1$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(textView3, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommonInfoPlugin$refreshViews$1$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (kotlin.jvm.internal.o.b(boolValueOf, Boolean.FALSE)) {
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ((yc2.p0) mVarC).Ke(1, (24 & 2) != 0 ? null : null, (24 & 4) != 0 ? null : null, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null);
        }
        TextView textView4 = sgVar.f108270u;
        if (textView4 != null) {
            textView4.setText((CharSequence) this.f107440f.f319917f);
        }
        sg.s1(sgVar);
        return oh5.f0.f319900a;
    }
}
