package b15;

import android.view.View;
import androidx.lifecycle.k0;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.FindMoreFriendsUI;
import com.tencent.mm.ui.FinderIconViewTipPreference;
import com.tencent.mm.ui.base.preference.h0;
import dz0.w6;
import pp2.f5;

/* loaded from: classes9.dex */
public final class d implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f11108d;

    public d(h hVar) {
        this.f11108d = hVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        com.tencent.mm.plugin.finder.extension.reddot.a aVar = (com.tencent.mm.plugin.finder.extension.reddot.a) obj;
        h hVar = this.f11108d;
        FinderIconViewTipPreference finderIconViewTipPreference = hVar.f11119i;
        if (finderIconViewTipPreference == null) {
            m2.j("FinderLiveEntryPreferenceMgr", "handleFinderLiveMentionRedDot return for null", null);
            return;
        }
        FindMoreFriendsUI findMoreFriendsUI = hVar.f11112b;
        h0 h0Var = findMoreFriendsUI.f185066w;
        if (h0Var != null && !h0Var.q(hVar.b())) {
            m2.j("FinderLiveEntryPreferenceMgr", "handleFinderLiveMentionRedDot return for not show ".concat(hVar.b()), null);
            return;
        }
        if (aVar == null) {
            m2.j("FinderLiveEntryPreferenceMgr", "handleFinderLiveMentionRedDot preference:" + finderIconViewTipPreference + ' ' + Integer.valueOf(finderIconViewTipPreference.hashCode()) + " return for null", null);
            return;
        }
        if (!((g12.h) ((op2.e) n0.c(op2.e.class))).da()) {
            m2.j("FinderLiveEntryPreferenceMgr", "handleFinderLiveMentionRedDot return for isEnableFindLive", null);
            return;
        }
        if (aVar.f99558b == null) {
            m2.s("FinderLiveEntryPreferenceMgr", "handleFinderLiveMentionRedDot info is null", null);
            return;
        }
        boolean zH = ((w6) ((f5) n0.c(f5.class))).ke().H();
        m2.j("FinderLiveEntryPreferenceMgr", "handleFinderLiveMentionRedDot: [onChanged] preference=" + finderIconViewTipPreference + ' ' + finderIconViewTipPreference.hashCode() + ", isEnableShowNearByEntranceRedDot=" + zH + ", isInFinderEntrance=" + findMoreFriendsUI.F + ", result=" + aVar, null);
        View view = finderIconViewTipPreference.R1;
        if (view != null) {
            view.setContentDescription(hVar.f11111a.getString(R.string.dcl));
        }
        hVar.j(aVar, finderIconViewTipPreference);
        a[] aVarArr = a.f11105d;
        hVar.g(1);
        sr.c.f358002d = zH;
    }
}
