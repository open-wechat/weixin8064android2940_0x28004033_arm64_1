package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.FadeOutLinearLayout;
import com.tencent.mm.ui.widget.FlowTextMixView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.al2;

/* loaded from: classes2.dex */
public final class z0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f128437d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wq4.na f128438e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f128439f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b1 f128440g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f128441h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(wq4.na naVar, BaseFinderFeed baseFinderFeed, b1 b1Var, c75.s0 s0Var, Continuation continuation) {
        super(2, continuation);
        this.f128438e = naVar;
        this.f128439f = baseFinderFeed;
        this.f128440g = b1Var;
        this.f128441h = s0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z0(this.f128438e, this.f128439f, this.f128440g, this.f128441h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f128437d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            wq4.na naVar = this.f128438e;
            if (naVar == null) {
                naVar = (wq4.na) ((y42.i0) d05.u.f207372a.e(pp2.f5.class).a(y42.i0.class)).D3(this.f128439f.getItemId()).getValue();
            }
            b1 b1Var = this.f128440g;
            c75.s0 s0Var = this.f128441h;
            BaseFinderFeed baseFinderFeed = this.f128439f;
            this.f128437d = 1;
            oh5.g gVar = b1.f125801n;
            if (b1Var.P3(s0Var, baseFinderFeed, naVar)) {
                View viewFindViewById = s0Var.itemView.findViewById(R.id.dz5);
                if (!(viewFindViewById instanceof FrameLayout)) {
                    viewFindViewById = null;
                }
                FrameLayout frameLayout = (FrameLayout) viewFindViewById;
                if (frameLayout != null) {
                    View viewFindViewById2 = frameLayout.findViewById(R.id.gac);
                    if (!(viewFindViewById2 instanceof View)) {
                        viewFindViewById2 = null;
                    }
                    if (viewFindViewById2 != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(8);
                        Collections.reverse(arrayList);
                        View view = viewFindViewById2;
                        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderAccountUpdateInfoUIC", "hideFollowLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderAccountUpdateInfoUIC", "hideFollowLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View viewFindViewById3 = s0Var.itemView.findViewById(R.id.f41976i44);
                    if (!(viewFindViewById3 instanceof TextView)) {
                        viewFindViewById3 = null;
                    }
                    TextView textView = (TextView) viewFindViewById3;
                    if (textView != null) {
                        textView.setVisibility(8);
                    }
                    View viewFindViewById4 = frameLayout.findViewById(R.id.che);
                    if (!(viewFindViewById4 instanceof FadeOutLinearLayout)) {
                        viewFindViewById4 = null;
                    }
                    FadeOutLinearLayout fadeOutLinearLayout = (FadeOutLinearLayout) viewFindViewById4;
                    if (fadeOutLinearLayout != null) {
                        long itemId = baseFinderFeed.getItemId();
                        int i17 = FadeOutLinearLayout.f123073n;
                        fadeOutLinearLayout.b(0, itemId, 0);
                    }
                    View viewFindViewById5 = s0Var.itemView.findViewById(R.id.a8p);
                    if (!(viewFindViewById5 instanceof TextView)) {
                        viewFindViewById5 = null;
                    }
                    TextView textView2 = (TextView) viewFindViewById5;
                    if (textView2 != null) {
                        textView2.setMaxLines(1);
                    }
                    View viewFindViewById6 = s0Var.itemView.findViewById(R.id.g9g);
                    if (!(viewFindViewById6 instanceof FlowTextMixView)) {
                        viewFindViewById6 = null;
                    }
                    FlowTextMixView flowTextMixView = (FlowTextMixView) viewFindViewById6;
                    if (flowTextMixView != null) {
                        flowTextMixView.setOneLineMode(true);
                    }
                    frameLayout.requestLayout();
                    frameLayout.invalidate();
                }
                String string = naVar != null ? naVar.getString(0) : null;
                View viewFindViewById7 = s0Var.itemView.findViewById(R.id.ggt);
                if (!(viewFindViewById7 instanceof TextView)) {
                    viewFindViewById7 = null;
                }
                TextView textView3 = (TextView) viewFindViewById7;
                if (textView3 != null) {
                    textView3.setText(string);
                    textView3.setVisibility(0);
                    textView3.setTag(R.id.svl, Boolean.TRUE);
                }
                baseFinderFeed.c1(true);
                x0 x0Var = b1Var.f125804g;
                if (x0Var != null) {
                    b32.s1 contact = baseFinderFeed.getContact();
                    String strO0 = contact != null ? contact.O0() : "";
                    ad0.f fVar = new ad0.f();
                    fVar.f2488a = strO0;
                    fVar.f2489b = Long.valueOf(nt0.kc.c());
                    bv4.m mVarC = bv4.n0.c(ap.i.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    long jA = x0Var.a();
                    eo5.p pVar = eo5.p.f222559a;
                    synchronized (pVar) {
                        try {
                            pVar.d().deleteObjects(ad0.a.f2460d.le(jA));
                            pVar.c().clear();
                            Collection allObjects = pVar.d().getAllObjects();
                            kotlin.jvm.internal.o.f(allObjects, "getAllObjects(...)");
                            Iterator it = allObjects.iterator();
                            while (it.hasNext()) {
                                eo5.p.f222559a.c().add((ad0.f) it.next());
                            }
                        } catch (Exception unused) {
                            com.tencent.mm.sdk.platformtools.m2.e("Finder.WCFinderWCDB", "cleanFinderAccountUpdateHistoryRecord fail", null);
                        }
                    }
                    bv4.m mVarC2 = bv4.n0.c(ap.i.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    eo5.p pVar2 = eo5.p.f222559a;
                    synchronized (pVar2) {
                        try {
                            pVar2.c().add(fVar);
                            pVar2.d().insertOrReplaceObject(fVar);
                        } catch (Exception unused2) {
                            com.tencent.mm.sdk.platformtools.m2.e("Finder.WCFinderWCDB", "insertFinderAccountUpdateHistoryRecord fail", null);
                        }
                    }
                }
                StringBuilder sb6 = new StringBuilder("checkShowAccountUpdateInfoTips: ");
                sb6.append(j42.w.e(baseFinderFeed, true));
                sb6.append(' ');
                sb6.append(naVar != null ? naVar.getString(0) : null);
                sb6.append(' ');
                sb6.append(b1Var.f125804g);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderAccountUpdateInfoUIC", sb6.toString(), null);
                AppCompatActivity activity = b1Var.getActivity();
                kotlin.jvm.internal.o.g(activity, "activity");
                al2 al2VarJ3 = ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3();
                lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
                oh5.l[] lVarArr = new oh5.l[7];
                lVarArr[0] = new oh5.l("view_id", "avatat_outer_tips");
                oh5.g gVar2 = j42.i0.f276623a;
                lVarArr[1] = new oh5.l("feed_id", ah0.v.t(baseFinderFeed.getItemId()));
                lVarArr[2] = new oh5.l("finder_context_id", al2VarJ3.getString(1));
                lVarArr[3] = new oh5.l("finder_tab_context_id", al2VarJ3.getString(2));
                lVarArr[4] = new oh5.l("comment_scene", new Integer(al2VarJ3.getInteger(5)));
                String sessionBuffer = baseFinderFeed.getFeedObject().getFeedObject().getSessionBuffer();
                if (sessionBuffer == null) {
                    sessionBuffer = "";
                }
                lVarArr[5] = new oh5.l("session_buffer", sessionBuffer);
                lVarArr[6] = new oh5.l("show_word", string);
                ((kq1.a) vVar).lc("view_exp", ph5.c1.j(lVarArr), 25496);
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = oh5.f0.f319900a;
            }
            if (f0Var == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
