package com.tencent.mm.ui;

import com.tencent.mm.plugin.finder.extension.reddot.render.RenderView;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes9.dex */
public class t5 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderIconViewTipPreference f196669d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FindMoreFriendsUI f196670e;

    public t5(FindMoreFriendsUI findMoreFriendsUI, FinderIconViewTipPreference finderIconViewTipPreference) {
        this.f196670e = findMoreFriendsUI;
        this.f196669d = finderIconViewTipPreference;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws JSONException {
        RenderView renderView;
        oh5.l lVar = (oh5.l) obj;
        if (((Boolean) lVar.f319908e).booleanValue()) {
            int iIntValue = ((Integer) lVar.f319907d).intValue();
            FinderIconViewTipPreference finderIconViewTipPreference = this.f196669d;
            p42.h hVar = finderIconViewTipPreference.K2;
            if ((hVar == null || (renderView = ((p42.k) hVar).f324292d) == null || iIntValue != renderView.hashCode()) ? false : true) {
                pp2.i9 i9Var = (pp2.i9) bv4.n0.c(pp2.i9.class);
                List list = FindMoreFriendsUI.K1;
                FindMoreFriendsUI findMoreFriendsUI = this.f196670e;
                ((dz0.a8) i9Var).Ma("DslRender", true, true, findMoreFriendsUI.l0(finderIconViewTipPreference));
                ((dz0.x7) ((pp2.w8) bv4.n0.c(pp2.w8.class))).da(findMoreFriendsUI, this, true);
                findMoreFriendsUI.C1 = null;
            }
        }
    }
}
