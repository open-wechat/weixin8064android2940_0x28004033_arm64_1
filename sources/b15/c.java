package b15;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.k0;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.FindMoreFriendsUI;
import com.tencent.mm.ui.FinderIconViewTipPreference;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.mm.ui.base.preference.h0;
import dz0.w6;
import org.json.JSONException;
import pp2.f5;
import wq4.kr2;

/* loaded from: classes9.dex */
public final class c implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f11107d;

    public c(h hVar) {
        this.f11107d = hVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws JSONException {
        com.tencent.mm.plugin.finder.extension.reddot.a aVar = (com.tencent.mm.plugin.finder.extension.reddot.a) obj;
        h hVar = this.f11107d;
        FinderIconViewTipPreference finderIconViewTipPreference = hVar.f11119i;
        if (finderIconViewTipPreference == null) {
            m2.j("FinderLiveEntryPreferenceMgr", "handleFinderLiveRedDot return for null", null);
            return;
        }
        FindMoreFriendsUI findMoreFriendsUI = hVar.f11112b;
        h0 h0Var = findMoreFriendsUI.f185066w;
        if (h0Var != null && !h0Var.q(hVar.b())) {
            m2.j("FinderLiveEntryPreferenceMgr", "handleFinderLiveRedDot return for not show ".concat(hVar.b()), null);
            return;
        }
        if (aVar == null) {
            m2.j("FinderLiveEntryPreferenceMgr", "handleFinderLiveRedDot preference:" + finderIconViewTipPreference + ' ' + Integer.valueOf(finderIconViewTipPreference.hashCode()) + " return for null", null);
            return;
        }
        if (!((g12.h) ((op2.e) n0.c(op2.e.class))).da()) {
            m2.j("FinderLiveEntryPreferenceMgr", "handleFinderLiveRedDot return for isEnableFindLive", null);
            return;
        }
        kr2 kr2Var = aVar.f99558b;
        if (kr2Var == null) {
            m2.s("FinderLiveEntryPreferenceMgr", "handleFinderLiveRedDot info is null", null);
            return;
        }
        boolean zH = ((w6) ((f5) n0.c(f5.class))).ke().H();
        m2.j("FinderLiveEntryPreferenceMgr", "handleFinderLiveRedDot: [onChanged] preference=" + finderIconViewTipPreference + ' ' + finderIconViewTipPreference.hashCode() + ", isEnableShowNearByEntranceRedDot=" + zH + ", isInFinderEntrance=" + findMoreFriendsUI.F + ", result=" + aVar, null);
        View view = finderIconViewTipPreference.R1;
        Context context = hVar.f11111a;
        if (view != null) {
            view.setContentDescription(context.getString(R.string.dcl));
        }
        if (kr2Var.f403372d == 6) {
            finderIconViewTipPreference.i(false);
            finderIconViewTipPreference.g0(0);
            finderIconViewTipPreference.U = context.getString(R.string.f46472wv);
            finderIconViewTipPreference.V = R.drawable.asx;
            hVar.a();
        } else {
            finderIconViewTipPreference.a0(8);
            finderIconViewTipPreference.g0(8);
            finderIconViewTipPreference.U = "";
            finderIconViewTipPreference.V = -1;
            hVar.j(aVar, finderIconViewTipPreference);
            m2.j("FinderLiveEntryPreferenceMgr", "currentTabIndex: " + LauncherUI.getCurrentTabIndex(), null);
            if (LauncherUI.getCurrentTabIndex() == 2) {
                findMoreFriendsUI.S0("handleFinderLiveRedDot", Boolean.FALSE);
            }
            hVar.c(aVar);
        }
        sr.c.f358002d = zH;
    }
}
