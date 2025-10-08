package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class s3 extends zk2.r6 implements e72.j {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f113107d;

    /* renamed from: e, reason: collision with root package name */
    public final aj0.c f113108e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.plugin.i f113109f;

    /* renamed from: g, reason: collision with root package name */
    public final String f113110g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f113111h;

    /* renamed from: i, reason: collision with root package name */
    public final View f113112i;

    /* renamed from: m, reason: collision with root package name */
    public final String f113113m;

    public s3(ViewGroup root, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f113107d = root;
        this.f113108e = statusMonitor;
        this.f113109f = basePlugin;
        this.f113110g = "Finder.FinderLiveAnchoMusicEntranceWidget";
        this.f113111h = true;
        this.f113112i = root.findViewById(R.id.jzu);
        this.f113113m = "anchorlive.bottom.music";
        root.setOnClickListener(new q3(this));
        xc2.e eVar = xc2.e.f422337a;
        Object context = root.getContext();
        eVar.k(context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null, "anchorlive.bottom.music", new r3(this));
    }

    @Override // e72.h, e72.o
    public void c() throws JSONException {
        ViewGroup viewGroup = this.f113107d;
        if (viewGroup.getVisibility() != 0 || this.f113111h) {
            this.f113111h = false;
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.w4((pp2.qa) mVarC, yc2.r1.R, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
            xc2.e.f422337a.j(this.f113113m, false);
        }
        viewGroup.setVisibility(0);
    }

    @Override // e72.j, e72.l
    public oh5.l d() {
        return new oh5.l(Integer.valueOf(R.raw.music_regular), Integer.valueOf(R.string.due));
    }

    @Override // e72.h, e72.o
    public void e() {
        this.f113107d.setVisibility(8);
    }

    @Override // e72.j, e72.m
    public void f(int i16) {
        this.f113107d.performClick();
    }

    @Override // e72.h, e72.o
    public boolean g() {
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f113109f;
        if (((zd2.x0) iVar.P0(zd2.x0.class)).N3()) {
            return false;
        }
        boolean z16 = ((zd2.v0) iVar.P0(zd2.v0.class)).P4;
        boolean z17 = di0.b.T1 != null;
        boolean zO = ((zd2.x0) iVar.P0(zd2.x0.class)).M3() ? ((zd2.g2) iVar.P0(zd2.g2.class)).f443795q : rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_ACCOUNT_LIVE_HAS_SING_SONG_ABILITY_SETTING_BOOLEAN_SYNC, false);
        boolean z18 = ((Number) x52.nl.f420402a.j().p()).intValue() == 1;
        boolean z19 = zO || z18;
        md2.k4 k4Var = md2.k4.f304092a;
        boolean z26 = k4Var.M(iVar.S0()) && k4Var.A1();
        if ((z17 && z19 && !z16) || !z26) {
            ViewGroup viewGroup = this.f113107d;
            ((WeImageView) viewGroup.findViewById(R.id.fcq)).setImageDrawable(com.tencent.mm.ui.gk.e(viewGroup.getContext(), R.raw.icon_song_filled, viewGroup.getContext().getResources().getColor(R.color.BW_100_Alpha_0_8)));
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f113110g, "checkVisible enableSingSongListFromBack: " + zO + ", enableSwitch: " + z18 + ", isGameLive: " + z16 + ", isSecond: " + z17, null);
        if (z17) {
            if ((!z16 || (!z26 && !z19)) && !z19) {
                return false;
            }
        } else if (!z26 && !z19) {
            return false;
        }
        return true;
    }

    @Override // zk2.r6
    public View i() {
        return this.f113107d.findViewById(R.id.jyy);
    }

    @Override // zk2.r6
    public ImageView j() {
        View viewFindViewById = this.f113107d.findViewById(R.id.fcq);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return (ImageView) viewFindViewById;
    }

    @Override // e72.h, e72.o
    public int type() {
        return 8;
    }
}
