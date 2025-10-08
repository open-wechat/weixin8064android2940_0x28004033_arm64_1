package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Resources;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import com.tencent.mm.plugin.finder.ui.FinderFinderMsgUI;
import com.tencent.mm.plugin.finder.view.tabcomp.FinderTabLayout;
import com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class or extends po2.h {

    /* renamed from: w, reason: collision with root package name */
    public int f127312w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public or(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public IFinderTabProvider K3() {
        wo2.d dVar = new wo2.d();
        int intExtra = getIntent().getIntExtra("key_mention_business_type", 0);
        this.f127312w = intExtra;
        if (intExtra == 1) {
            dVar.setTabs(ph5.c0.d(new wo2.b(R.string.erx, intExtra), new wo2.b(R.string.erv, this.f127312w), new wo2.b(R.string.erz, this.f127312w)));
        }
        return dVar;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public void X3() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMsgNotifyUIC", "unsetRedDot", null);
        String[] strArr = this.f127312w == 1 ? ds.f126146i : ds.f126147m;
        int length = strArr.length;
        int i16 = 0;
        int i17 = 0;
        while (i16 < length) {
            String str = strArr[i16];
            int i18 = i17 + 1;
            po2.i iVarP3 = P3(i17);
            if (iVarP3 instanceof wo2.b) {
                ((wo2.b) iVarP3).r("", false);
            }
            i16++;
            i17 = i18;
        }
    }

    public final String k4(int i16) {
        return this.f127312w == 1 ? i16 != 0 ? i16 != 1 ? i16 != 2 ? "" : "MemberNotificationCenterJoin" : "MemberNotificationCenterComment" : "MemberNotificationCenterLike" : i16 != 0 ? i16 != 1 ? i16 != 2 ? "" : "NotificationCenterFollow" : "NotificationCenterComment" : "NotificationCenterLike";
    }

    public final void l4(int i16) {
        int i17 = this.f127312w == 1 ? i16 + 4 : i16 + 1;
        oh5.l[] lVarArr = new oh5.l[4];
        fz fzVar = jz.f126821y1;
        jz jzVarF = fzVar.f(getContext());
        lVarArr[0] = new oh5.l("finder_context_id", jzVarF != null ? jzVarF.f126832o : null);
        jz jzVarF2 = fzVar.f(getContext());
        lVarArr[1] = new oh5.l("finder_tab_context_id", jzVarF2 != null ? jzVarF2.f126836q : null);
        jz jzVarF3 = fzVar.f(getContext());
        lVarArr[2] = new oh5.l("comment_scene", jzVarF3 != null ? Integer.valueOf(jzVarF3.f126830m) : null);
        lVarArr[3] = new oh5.l("finder_message_tab", Integer.valueOf(i17));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("finder_message_tab_list", "view_unexp", ph5.c1.j(lVarArr), 25496);
    }

    @Override // po2.h, com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        this.f127312w = getIntent().getIntExtra("key_mention_business_type", 0);
        androidx.appcompat.app.b supportActionBar = getActivity().getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        ArrayList arrayList = FinderFinderMsgUI.f120893q;
        int i16 = FinderFinderMsgUI.f120897u == 1 ? 2 : 1;
        androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(dz0.w6.class).a(to2.t1.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        int iA3 = ((to2.t1) c1VarA).A3("Finder.FinderMsgNotifyUIC", i16, np2.c.e(getContext()));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMsgNotifyUIC", "[findTabIndex] tabStateType:" + i16 + ",index=" + iA3, null);
        FinderTabUIC.h4(this, iA3, false, 2, null);
        FinderMsgContract.f115902a.a(getContext(), 3);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().o("FinderMessageEntryRight", lr.f127047d, false, np2.c.e(getContext()));
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().o("AuthorProfileNotify", mr.f127121d, false, np2.c.e(getContext()));
        FinderTabLayout finderTabLayout = this.f329202v;
        if (finderTabLayout != null) {
            nr nrVar = new nr(this);
            ArrayList arrayList = finderTabLayout.K;
            if (arrayList.contains(nrVar)) {
                return;
            }
            arrayList.add(nrVar);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        l4(L3());
    }
}
