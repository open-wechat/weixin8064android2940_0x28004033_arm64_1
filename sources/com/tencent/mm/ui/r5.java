package com.tencent.mm.ui;

import com.tencent.mm.plugin.finder.extension.reddot.render.RenderView;
import org.json.JSONException;

/* loaded from: classes9.dex */
public class r5 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderIconViewTipPreference f196413d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.y f196414e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f196415f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FindMoreFriendsUI f196416g;

    public r5(FindMoreFriendsUI findMoreFriendsUI, FinderIconViewTipPreference finderIconViewTipPreference, androidx.lifecycle.y yVar, boolean z16) {
        this.f196416g = findMoreFriendsUI;
        this.f196413d = finderIconViewTipPreference;
        this.f196414e = yVar;
        this.f196415f = z16;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws JSONException {
        FinderIconViewTipPreference finderIconViewTipPreference;
        RenderView renderView;
        oh5.l lVar = (oh5.l) obj;
        if (!((Boolean) lVar.f319908e).booleanValue() || (finderIconViewTipPreference = this.f196413d) == null) {
            return;
        }
        int iIntValue = ((Integer) lVar.f319907d).intValue();
        p42.h hVar = finderIconViewTipPreference.K2;
        if ((hVar == null || (renderView = ((p42.k) hVar).f324292d) == null || iIntValue != renderView.hashCode()) ? false : true) {
            ((dz0.x7) ((pp2.w8) bv4.n0.c(pp2.w8.class))).da(this.f196414e, this.f196416g.B1, true);
            ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).Ka(this.f196415f, finderIconViewTipPreference.K0(), finderIconViewTipPreference.D0(), finderIconViewTipPreference.E0());
        }
    }
}
