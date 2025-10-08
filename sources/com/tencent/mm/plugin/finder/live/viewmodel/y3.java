package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveTaskBannerView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import gl.dd;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.oc2;
import x52.nl;

/* loaded from: classes2.dex */
public final class y3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f111069d;

    /* renamed from: e */
    public final /* synthetic */ d4 f111070e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(d4 d4Var, Continuation continuation) {
        super(2, continuation);
        this.f111070e = d4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y3(this.f111070e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f111069d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
            Boolean bool = Boolean.TRUE;
            this.f111069d = 1;
            ((dz0.w6) f5Var).getClass();
            th5.n nVar = new th5.n(uh5.f.b(this));
            bv4.m mVarC = bv4.n0.c(ap.i.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            String username = np2.c.e(context);
            dz0.h6 h6Var = new dz0.h6(nVar);
            dz0.i6 i6Var = new dz0.i6(nVar);
            kotlin.jvm.internal.o.g(username, "username");
            zo.y yVar = new zo.y(1, 2, username, bool);
            ah0.v.S(yVar.j(), new ap.u(h6Var, yVar, i6Var));
            Object objA = nVar.a();
            if (objA != aVar) {
                objA = f0Var;
            }
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Cursor all = ((dd2.k) ((oh5.n) ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).D).getValue()).getAll();
        LinkedList linkedList = new LinkedList();
        while (all.moveToNext()) {
            dd ddVar = new dd();
            ddVar.convertFrom(all);
            linkedList.add(ddVar);
        }
        LinkedList linkedList2 = new LinkedList(ph5.n0.D0(linkedList, new dd2.j()));
        d4 d4Var = this.f111070e;
        d4Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j(d4Var.f110574d, "[addMentionListAndRefresh] list.size = " + linkedList2.size(), null);
        LinkedList linkedList3 = d4Var.f110582o;
        linkedList3.addAll(0, linkedList2);
        if (((Boolean) ((q32.a) ((oh5.n) nl.f420473i6).getValue()).p()).booleanValue()) {
            dd ddVar2 = new dd();
            oc2 oc2Var = new oc2();
            oc2Var.set(0, "test");
            ddVar2.field_notify = oc2Var;
            linkedList3.add(ddVar2);
        }
        if (linkedList3.size() > 0) {
            View view = d4Var.f110576f;
            if (view == null) {
                kotlin.jvm.internal.o.o("mentionRootView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveMentionUIC", "addMentionListAndRefresh", "(Ljava/util/LinkedList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveMentionUIC", "addMentionListAndRefresh", "(Ljava/util/LinkedList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            WxRecyclerView wxRecyclerView = d4Var.f110577g;
            if (wxRecyclerView == null) {
                kotlin.jvm.internal.o.o("mentionRv");
                throw null;
            }
            wxRecyclerView.setVisibility(0);
            d4Var.I3(0);
            AppCompatActivity activity = d4Var.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            FinderLiveTaskBannerView finderLiveTaskBannerView = ((w7) d05.z.f207384a.a(activity).a(w7.class)).f111041x;
            if (finderLiveTaskBannerView != null) {
                finderLiveTaskBannerView.setVisibility(8);
            }
            d4Var.f110579i.postValue(Boolean.FALSE);
        } else {
            d4Var.F3();
        }
        return f0Var;
    }
}
