package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderShowInWXProfileStruct;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveOperationUI;
import com.tencent.mm.plugin.finder.nearby.NearbyUI;
import com.tencent.mm.plugin.finder.nearby.live.square.find.FinderLiveFindPageUI;
import com.tencent.mm.plugin.finder.nearby.live.square.more.NearbyLiveMoreUI;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.FinderLiveSquareNewEntranceUI;
import com.tencent.mm.plugin.finder.ui.FinderHomeUI;
import com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI;
import com.tencent.mm.ui.component.UIComponent;
import wq4.al2;
import wq4.pq2;

/* loaded from: classes9.dex */
public final class j70 extends UIComponent implements pp2.ja {

    /* renamed from: e */
    public static boolean f126739e;

    /* renamed from: d */
    public qo2.i f126740d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j70(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public void B3() {
        if (nt0.b2.X()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTeensGuideUIC", "checkTeensGuideShowByConfig: wechat user don't show teen guide", null);
            return;
        }
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        boolean zWc = ((l44.a0) bv4.n0.c(l44.a0.class)).wc();
        boolean zO = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USREINFO_FINDER_TEENS_GUIDE_DONT_REMIND_ME_BOOLEAN_SYNC, false);
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USREINFO_FINDER_TEENS_GUIDE_TIPS_LASTIME_LONG_SYNC;
        long jT = r2VarD.t(y2Var, 0L);
        long jA = md2.j4.f304079a.A();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTeensGuideUIC", "isTeenMode=" + zIsTeenMode + " lastime=" + jT + " todayStartTime=" + jA + " isHideTeenMode=" + zWc, null);
        if (zIsTeenMode || zWc || zO) {
            return;
        }
        if (jA < jT) {
            rg0.j1.u().d().x(y2Var, Long.valueOf(System.currentTimeMillis()));
            return;
        }
        pq2 pq2Var = (pq2) k12.b.f285577e.u1().d().getCustom(11);
        int integer = pq2Var != null ? pq2Var.getInteger(2) : 0;
        AppCompatActivity activity = getActivity();
        if (activity instanceof FinderHomeUI) {
            AppCompatActivity activity2 = getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity2).a(FinderHomeUIC.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            int iC3 = ((FinderHomeUIC) c1VarA).C3();
            if (iC3 == 1) {
                C3(integer, 2);
                return;
            } else if (iC3 == 3 || iC3 == 4) {
                C3(integer, 1);
                return;
            } else {
                C3(integer, 4);
                return;
            }
        }
        if (activity instanceof FinderShareFeedRelUI) {
            AppCompatActivity activity3 = getActivity();
            kotlin.jvm.internal.o.e(activity3, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI");
            if (((FinderShareFeedRelUI) activity3).getA() == 16) {
                C3(integer, 1);
                return;
            } else {
                C3(integer, 4);
                return;
            }
        }
        zp2.v0.f446720a.a(getActivity());
        AppCompatActivity activity4 = getActivity();
        kotlin.jvm.internal.o.g(activity4, "activity");
        ((vf2.q0) ((zp2.w0) bv4.n0.c(zp2.w0.class))).getClass();
        if (!((activity4 instanceof FinderLiveFindPageUI) || (activity4 instanceof FinderLiveSquareNewEntranceUI))) {
            AppCompatActivity activity5 = getActivity();
            kotlin.jvm.internal.o.g(activity5, "activity");
            ((vf2.q0) ((zp2.w0) bv4.n0.c(zp2.w0.class))).getClass();
            if (!(activity5 instanceof NearbyUI)) {
                AppCompatActivity activity6 = getActivity();
                kotlin.jvm.internal.o.g(activity6, "activity");
                ((vf2.q0) ((zp2.w0) bv4.n0.c(zp2.w0.class))).getClass();
                if (!((activity6 instanceof NearbyLiveMoreUI) || (activity6 instanceof FinderLiveOperationUI))) {
                    C3(integer, 4);
                    return;
                }
            }
        }
        C3(integer, 1);
    }

    public final void C3(int i16, int i17) {
        if (!((i16 & i17) > 0) || f126739e) {
            return;
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USREINFO_FINDER_TEENS_GUIDE_TIPS_LASTIME_LONG_SYNC, Long.valueOf(System.currentTimeMillis()));
        if (this.f126740d == null) {
            String string = getContext().getString(R.string.f7w);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTeensGuideUIC", "tips=".concat(string), null);
            qo2.i iVar = new qo2.i(getActivity());
            this.f126740d = iVar;
            iVar.f338398p = string;
        }
        qo2.i iVar2 = this.f126740d;
        if (iVar2 != null) {
            iVar2.f338400r = false;
            Activity activity = iVar2.f338389d;
            if (activity.isDestroyed() || activity.isFinishing()) {
                return;
            }
            iVar2.f338399q = SystemClock.uptimeMillis();
            iVar2.show();
            fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
            f3Var.getClass();
            d05.z zVar = d05.z.f207384a;
            if (!(activity instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) activity).a(jz.class)).J3();
            FinderShowInWXProfileStruct finderShowInWXProfileStruct = new FinderShowInWXProfileStruct();
            finderShowInWXProfileStruct.s(al2VarJ3.getString(0));
            finderShowInWXProfileStruct.f54988e = finderShowInWXProfileStruct.b("findercontextid", al2VarJ3.getString(1), true);
            finderShowInWXProfileStruct.p(String.valueOf(al2VarJ3.getInteger(5)));
            finderShowInWXProfileStruct.f54994k = finderShowInWXProfileStruct.b("clicktabcontextid", al2VarJ3.getString(2), true);
            finderShowInWXProfileStruct.f54990g = 0;
            finderShowInWXProfileStruct.q("teenagemode_set");
            finderShowInWXProfileStruct.r(String.valueOf(nt0.kc.c()));
            finderShowInWXProfileStruct.k();
            f3Var.Dg(finderShowInWXProfileStruct);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((vf2.q0) ((zp2.w0) bv4.n0.c(zp2.w0.class))).getClass();
        boolean z16 = false;
        if (!(activity instanceof NearbyUI)) {
            AppCompatActivity activity2 = getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            ((vf2.q0) ((zp2.w0) bv4.n0.c(zp2.w0.class))).getClass();
            if (!((activity2 instanceof FinderLiveFindPageUI) || (activity2 instanceof FinderLiveSquareNewEntranceUI)) && !(getActivity() instanceof FinderHomeUI)) {
                zp2.v0.f446720a.a(getActivity());
                z16 = true;
            }
        }
        if (z16) {
            B3();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        qo2.i iVar = this.f126740d;
        if (iVar != null) {
            iVar.b(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j70(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }
}
