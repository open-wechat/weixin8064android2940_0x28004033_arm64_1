package com.tencent.mm.ui;

import android.graphics.Bitmap;
import android.graphics.Color;
import com.tencent.mm.plugin.newtips.NormalIconNewTipPreference;
import com.tencent.mm.ui.base.preference.IconPreference;

/* loaded from: classes9.dex */
public class m4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IconPreference f195944d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ mh4.z2 f195945e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FindMoreFriendsUI f195946f;

    public m4(FindMoreFriendsUI findMoreFriendsUI, IconPreference iconPreference, mh4.z2 z2Var) {
        this.f195946f = findMoreFriendsUI;
        this.f195944d = iconPreference;
        this.f195945e = z2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() {
        int i16;
        IconPreference iconPreference = this.f195944d;
        if (iconPreference == 0) {
            return;
        }
        FindMoreFriendsUI findMoreFriendsUI = this.f195946f;
        findMoreFriendsUI.F0("find_friends_by_search", false);
        com.tencent.mm.plugin.newtips.model.a aVar = (com.tencent.mm.plugin.newtips.model.a) iconPreference;
        mh4.z2 z2Var = this.f195945e;
        if (aVar.j(z2Var != null && z2Var.a() && (i16 = z2Var.f305341f) >= 1 && i16 <= 4)) {
            return;
        }
        iconPreference.g0(8);
        if (z2Var == null) {
            iconPreference.i0(8);
            return;
        }
        if (z2Var.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "show red %s", iconPreference.f186184h);
            int i17 = z2Var.f305341f;
            if (i17 == 1) {
                iconPreference.i0(0);
                iconPreference.h0(8);
                aVar.p(com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT, true);
            } else if (i17 == 2) {
                iconPreference.i0(8);
                iconPreference.h0(0);
                iconPreference.j0(z2Var.f305342g, -1, Color.parseColor("#8c8c8c"));
                iconPreference.k0(true);
                iconPreference.d0(8);
                aVar.p(com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT_TITLE, true);
            } else if (i17 == 3) {
                iconPreference.d0(0);
                iconPreference.a0(0);
                iconPreference.b0(0);
                iconPreference.k0(false);
                Bitmap bitmapFa = ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).fa(z2Var.f305343h);
                if (bitmapFa != null) {
                    findMoreFriendsUI.B = null;
                    iconPreference.Y(bitmapFa);
                } else {
                    ((c30.i) ((d30.m0) bv4.n0.c(d30.m0.class))).sa(z2Var.f305343h, findMoreFriendsUI.f185065v1);
                    findMoreFriendsUI.B = z2Var.f305343h;
                }
                aVar.p(com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT_ICON, true);
            } else if (i17 != 4) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FindMoreFriendsUI", "search unknown red type %d", Integer.valueOf(i17));
            } else {
                iconPreference.d0(0);
                iconPreference.a0(0);
                iconPreference.b0(0);
                iconPreference.h0(0);
                iconPreference.k0(false);
                iconPreference.j0(z2Var.f305342g, -1, Color.parseColor("#8c8c8c"));
                Bitmap bitmapFa2 = ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).fa(z2Var.f305343h);
                if (bitmapFa2 != null) {
                    findMoreFriendsUI.B = null;
                    iconPreference.Y(bitmapFa2);
                } else {
                    ((c30.i) ((d30.m0) bv4.n0.c(d30.m0.class))).sa(z2Var.f305343h, findMoreFriendsUI.f185065v1);
                    findMoreFriendsUI.B = z2Var.f305343h;
                }
                aVar.p(com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT_TITLE_ICON, true);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "hide red %s", iconPreference.f186184h);
            iconPreference.i0(8);
            iconPreference.h0(8);
            iconPreference.d0(8);
            iconPreference.M(0);
            if (iconPreference instanceof NormalIconNewTipPreference) {
                ((NormalIconNewTipPreference) iconPreference).m0();
            }
        }
        findMoreFriendsUI.F0("find_friends_by_search", z2Var.a());
        findMoreFriendsUI.f185066w.notifyDataSetChanged();
    }
}
