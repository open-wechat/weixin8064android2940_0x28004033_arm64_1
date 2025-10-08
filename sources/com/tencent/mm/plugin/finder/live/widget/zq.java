package com.tencent.mm.plugin.finder.live.widget;

import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.a72;
import wq4.qv3;
import wq4.rv3;

/* loaded from: classes3.dex */
public final class zq extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f113828d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cr f113829e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zq(cr crVar, Continuation continuation) {
        super(2, continuation);
        this.f113829e = crVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new zq(this.f113829e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((zq) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objI;
        List list;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f113828d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        cr crVar = this.f113829e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            TextView textView = crVar.S;
            if (textView == null) {
                kotlin.jvm.internal.o.o("poiTxt");
                throw null;
            }
            textView.setText("");
            FinderLiveLocSingleTagLayout finderLiveLocSingleTagLayout = crVar.T;
            if (finderLiveLocSingleTagLayout == null) {
                kotlin.jvm.internal.o.o("poiFlow");
                throw null;
            }
            if (finderLiveLocSingleTagLayout.getTagCount() > 0) {
                FinderLiveLocSingleTagLayout finderLiveLocSingleTagLayout2 = crVar.T;
                if (finderLiveLocSingleTagLayout2 != null) {
                    finderLiveLocSingleTagLayout2.setVisibility(0);
                    return f0Var;
                }
                kotlin.jvm.internal.o.o("poiFlow");
                throw null;
            }
            md2.k4 k4Var = md2.k4.f304092a;
            this.f113828d = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            d05.u uVar = d05.u.f207372a;
            if (((to2.c0) ((b32.i1) uVar.e(pp2.f5.class).c(b32.i1.class))).A3()) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostLocationWidget", "#requestLocationLikeByUser begin", null);
                oh5.l lVarC3 = ((to2.c0) ((b32.i1) uVar.e(pp2.f5.class).c(b32.i1.class))).C3();
                rv3 rv3Var = new rv3();
                rv3Var.f409327d = ((Number) lVarC3.f319907d).floatValue();
                rv3Var.f409328e = ((Number) lVarC3.f319908e).floatValue();
                rv3Var.f409332i = 0;
                rv3Var.f409329f = 1;
                ((vb3.f) ((yo4.f) bv4.n0.c(yo4.f.class))).aa(6, rv3Var, false, new md2.y2(rVar, rv3Var));
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostLocationWidget", "#requestLocationLikeByUser no permission", null);
                rVar.resumeWith(Result.m311constructorimpl(null));
            }
            objI = rVar.i();
            if (objI == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objI = obj;
        }
        oh5.l lVar = (oh5.l) objI;
        if (lVar == null || (list = (List) lVar.f319908e) == null || !(true ^ list.isEmpty())) {
            list = null;
        }
        a72 a72Var = lVar != null ? (a72) lVar.f319907d : null;
        if (a72Var == null || list == null) {
            FinderLiveLocSingleTagLayout finderLiveLocSingleTagLayout3 = crVar.T;
            if (finderLiveLocSingleTagLayout3 == null) {
                kotlin.jvm.internal.o.o("poiFlow");
                throw null;
            }
            finderLiveLocSingleTagLayout3.o();
            FinderLiveLocSingleTagLayout finderLiveLocSingleTagLayout4 = crVar.T;
            if (finderLiveLocSingleTagLayout4 == null) {
                kotlin.jvm.internal.o.o("poiFlow");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(finderLiveLocSingleTagLayout4, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue = ((Integer) arrayList.get(0)).intValue();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList2);
            ie0.a.d(finderLiveLocSingleTagLayout4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLivePostStrengthenPanel$refreshPoiView$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            finderLiveLocSingleTagLayout4.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(finderLiveLocSingleTagLayout4, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostStrengthenPanel$refreshPoiView$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ie0.a.f(finderLiveLocSingleTagLayout4, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            FinderLiveLocSingleTagLayout finderLiveLocSingleTagLayout5 = crVar.T;
            if (finderLiveLocSingleTagLayout5 == null) {
                kotlin.jvm.internal.o.o("poiFlow");
                throw null;
            }
            finderLiveLocSingleTagLayout5.o();
            int i17 = 0;
            for (Object obj2 : ph5.n0.I0(list, 5)) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                qv3 qv3Var = (qv3) obj2;
                FinderLiveLocSingleTagLayout finderLiveLocSingleTagLayout6 = crVar.T;
                if (finderLiveLocSingleTagLayout6 == null) {
                    kotlin.jvm.internal.o.o("poiFlow");
                    throw null;
                }
                String Title = qv3Var.f408527e;
                kotlin.jvm.internal.o.f(Title, "Title");
                finderLiveLocSingleTagLayout6.d(Title, false);
                i17 = i18;
            }
            FinderLiveLocSingleTagLayout finderLiveLocSingleTagLayout7 = crVar.T;
            if (finderLiveLocSingleTagLayout7 == null) {
                kotlin.jvm.internal.o.o("poiFlow");
                throw null;
            }
            finderLiveLocSingleTagLayout7.setOnTagClickListener(new yq(crVar, list, a72Var));
        }
        return f0Var;
    }
}
