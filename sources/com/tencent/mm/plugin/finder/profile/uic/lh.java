package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import wq4.al2;

/* loaded from: classes2.dex */
public final class lh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ po2.i f117100d;

    /* renamed from: e */
    public final /* synthetic */ FinderProfileTabUIC f117101e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lh(po2.i iVar, FinderProfileTabUIC finderProfileTabUIC) {
        super(0);
        this.f117100d = iVar;
        this.f117101e = finderProfileTabUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderHomeTabFragment finderHomeTabFragment;
        StringBuilder sb6 = new StringBuilder("onTabSelected, tab: ");
        po2.i iVar = this.f117100d;
        sb6.append(iVar);
        sb6.append(", tabType: ");
        boolean z16 = iVar instanceof ag;
        ag agVar = z16 ? (ag) iVar : null;
        sb6.append(agVar != null ? Integer.valueOf(agVar.f116601k) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", sb6.toString(), null);
        ag agVar2 = z16 ? (ag) iVar : null;
        if (agVar2 != null) {
            StringBuilder sb7 = new StringBuilder("onTabSelected, tabType: ");
            int i16 = agVar2.f116601k;
            sb7.append(i16);
            sb7.append(", tabName: ");
            FinderProfileTabUIC finderProfileTabUIC = this.f117101e;
            sb7.append(finderProfileTabUIC.s4(i16));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", sb7.toString(), null);
            Activity context = finderProfileTabUIC.getContext();
            int i17 = ((ag) iVar).f116601k;
            int i18 = i17 != 1 ? i17 != 2 ? 0 : 11 : 10;
            kotlin.jvm.internal.o.g(context, "context");
            View viewFindViewById = context.findViewById(R.id.fz8);
            if (viewFindViewById != null) {
                viewFindViewById.setTag(R.id.rld, Integer.valueOf(i18));
                if (i18 != 10 && i18 != 11) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(4);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC$Companion", "setCurrentTabType", "(Landroid/app/Activity;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC$Companion", "setCurrentTabType", "(Landroid/app/Activity;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            Iterator it = finderProfileTabUIC.M3().iterator();
            while (true) {
                if (!it.hasNext()) {
                    finderHomeTabFragment = null;
                    break;
                }
                finderHomeTabFragment = (FinderHomeTabFragment) it.next();
                if (finderHomeTabFragment.f121580p == i16) {
                    break;
                }
            }
            if (!(!(finderHomeTabFragment instanceof FinderProfileEmptyLoadingFragment))) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", "checkTabFragment, tabType: " + i16, null);
                switch (i16) {
                    case 1:
                        ah0.v.V(new ng(finderProfileTabUIC));
                        break;
                    case 2:
                        ah0.v.V(new ih(finderProfileTabUIC));
                        break;
                    case 4:
                        if (!((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode()) {
                            finderProfileTabUIC.w4(4, new FinderProfileReplayFragment());
                            break;
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", "checkLiveTab return for teenMode!", null);
                            break;
                        }
                    case 5:
                        ah0.v.V(new fh(finderProfileTabUIC));
                        break;
                    case 6:
                        ah0.v.V(new hh(finderProfileTabUIC));
                        break;
                    case 7:
                        Activity context2 = finderProfileTabUIC.getContext();
                        kotlin.jvm.internal.o.g(context2, "context");
                        d05.z zVar = d05.z.f207384a;
                        if (!(context2 instanceof AppCompatActivity)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        n2 n2Var = (n2) zVar.a((AppCompatActivity) context2).e(n2.class);
                        if (n2Var != null) {
                            n2Var.B3(8460, 3, 7);
                        }
                        rg0.j1.d().a(8460, new dh(finderProfileTabUIC));
                        finderProfileTabUIC.p4();
                        break;
                    case 9:
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", "checkEmojiFragment start", null);
                        if (finderProfileTabUIC.u4()) {
                            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", "checkEmojiFragment enable", null);
                            d05.e.launch$default(finderProfileTabUIC, null, null, new tg(finderProfileTabUIC, null), 3, null);
                            break;
                        }
                        break;
                    case 10:
                        Activity context3 = finderProfileTabUIC.getContext();
                        kotlin.jvm.internal.o.g(context3, "context");
                        d05.z zVar2 = d05.z.f207384a;
                        if (!(context3 instanceof AppCompatActivity)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        n2 n2Var2 = (n2) zVar2.a((AppCompatActivity) context3).e(n2.class);
                        if (n2Var2 != null) {
                            n2Var2.B3(10923, 8, 10);
                        }
                        d05.e.launch$default(finderProfileTabUIC, null, null, new ch(finderProfileTabUIC, null), 3, null);
                        break;
                    case 12:
                        finderProfileTabUIC.n4();
                        break;
                    case 14:
                        a20 a20Var = a20.f118939a;
                        if (((Number) ((o32.g) ((oh5.n) a20.f119114la).getValue()).p()).intValue() == 1) {
                            if (!((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode()) {
                                bv4.m mVarC = bv4.n0.c(ap.i.class);
                                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                                String finderUsername = finderProfileTabUIC.t4();
                                AppCompatActivity activity = finderProfileTabUIC.getActivity();
                                kotlin.jvm.internal.o.g(activity, "activity");
                                al2 al2VarJ3 = ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3();
                                pg pgVar = new pg(finderProfileTabUIC);
                                qg qgVar = qg.f117260d;
                                kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
                                new zo.j(finderUsername, null, al2VarJ3, 0).j().i(new ap.p(pgVar, finderUsername, qgVar));
                                break;
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", "checkCourseTab isTeenMode!", null);
                                break;
                            }
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", "checkCourseTab unSupport course tab!", null);
                            break;
                        }
                    case 15:
                        a20 a20Var2 = a20.f118939a;
                        if (((Number) ((o32.g) ((oh5.n) a20.f119114la).getValue()).p()).intValue() == 1) {
                            if (!((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode()) {
                                bv4.m mVarC2 = bv4.n0.c(ap.i.class);
                                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                                String finderUsername2 = finderProfileTabUIC.t4();
                                AppCompatActivity activity2 = finderProfileTabUIC.getActivity();
                                kotlin.jvm.internal.o.g(activity2, "activity");
                                al2 al2VarJ32 = ((jz) d05.z.f207384a.a(activity2).a(jz.class)).J3();
                                yg ygVar = new yg(finderProfileTabUIC);
                                zg zgVar = zg.f117570d;
                                kotlin.jvm.internal.o.g(finderUsername2, "finderUsername");
                                new zo.j0(finderUsername2, null, al2VarJ32, 0).j().i(new ap.w(ygVar, finderUsername2, zgVar));
                                break;
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", "checkPaidCollectionTab isTeenMode!", null);
                                break;
                            }
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", "checkPaidCollectionTab unSupport paidCollection tab!", null);
                            break;
                        }
                    case 16:
                        AppCompatActivity activity3 = finderProfileTabUIC.getActivity();
                        kotlin.jvm.internal.o.g(activity3, "activity");
                        al2 al2VarJ33 = ((jz) d05.z.f207384a.a(activity3).a(jz.class)).J3();
                        bv4.m mVarC3 = bv4.n0.c(ap.i.class);
                        kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                        String finderUsername3 = finderProfileTabUIC.t4();
                        ug ugVar = new ug(finderProfileTabUIC);
                        vg vgVar = new vg(finderProfileTabUIC);
                        kotlin.jvm.internal.o.g(finderUsername3, "finderUsername");
                        ah0.v.S(new zo.h0(al2VarJ33, finderUsername3, 0, null).j(), new ap.h0(ugVar, vgVar));
                        break;
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
