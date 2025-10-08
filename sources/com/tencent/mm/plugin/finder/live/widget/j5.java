package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.bd0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class j5 extends zk2.r6 implements e72.i {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f112159d;

    /* renamed from: e, reason: collision with root package name */
    public final aj0.c f112160e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.plugin.i f112161f;

    /* renamed from: g, reason: collision with root package name */
    public final String f112162g;

    /* renamed from: h, reason: collision with root package name */
    public final View f112163h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f112164i;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f112165m;

    /* renamed from: n, reason: collision with root package name */
    public final View f112166n;

    /* renamed from: o, reason: collision with root package name */
    public final TextView f112167o;

    /* renamed from: p, reason: collision with root package name */
    public final View f112168p;

    /* renamed from: q, reason: collision with root package name */
    public final String f112169q;

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.i1 f112170r;

    /* renamed from: s, reason: collision with root package name */
    public final tw4.t4 f112171s;

    public j5(ViewGroup root, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f112159d = root;
        this.f112160e = statusMonitor;
        this.f112161f = basePlugin;
        this.f112162g = "Finder.FinderLiveAnchorMicEntranceWidget";
        View viewFindViewById = root.findViewById(R.id.f41097ek2);
        this.f112163h = viewFindViewById;
        this.f112164i = (TextView) root.findViewById(R.id.f41100ek5);
        ImageView imageView = (ImageView) root.findViewById(R.id.f41096ek1);
        this.f112165m = imageView;
        this.f112166n = root.findViewById(R.id.f41099ek4);
        this.f112167o = (TextView) root.findViewById(R.id.f41098ek3);
        View viewFindViewById2 = root.findViewById(R.id.i2z);
        this.f112168p = viewFindViewById2;
        this.f112169q = "anchorlive.bottom.connectmic";
        this.f112171s = new i5(this);
        Drawable drawable = root.getContext().getResources().getDrawable(R.raw.finder_icons_filled_link_mic);
        com.tencent.mm.ui.gk.f(drawable, root.getContext().getResources().getColor(R.color.BW_100_Alpha_0_8));
        imageView.setImageDrawable(drawable);
        viewFindViewById.setOnClickListener(new f5(this));
        xc2.e eVar = xc2.e.f422337a;
        Object context = root.getContext();
        xc2.e.l(eVar, context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null, "anchorlive.bottom.connectmic", viewFindViewById2, null, null, 24, null);
    }

    @Override // e72.h, e72.o
    public void c() {
        this.f112159d.setVisibility(0);
    }

    @Override // e72.h, e72.o
    public void e() {
        this.f112159d.setVisibility(8);
    }

    @Override // e72.h, e72.o
    public boolean g() {
        zd2.x0 x0Var = (zd2.x0) qb2.nc.f334681a.i(zd2.x0.class);
        boolean z16 = x0Var != null && x0Var.R3();
        String str = this.f112162g;
        com.tencent.mm.sdk.platformtools.m2.j(str, "#checkVisible isScreenCastGameMode=" + z16, null);
        ViewGroup viewGroup = this.f112159d;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f112161f;
        if (!z16) {
            if ((di0.b.T1 != null) || md2.k4.f304092a.M1(iVar.S0()) || ((!((zd2.d4) iVar.P0(zd2.d4.class)).U3() && !((Boolean) ((kotlinx.coroutines.flow.g3) ((zd2.d4) iVar.P0(zd2.d4.class)).G).getValue()).booleanValue()) || ((zd2.v0) iVar.P0(zd2.v0.class)).M6() || !((zd2.v0) iVar.P0(zd2.v0.class)).W4())) {
                viewGroup.setVisibility(8);
            } else {
                if (viewGroup.getVisibility() != 0) {
                    bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    pp2.qa.w4((pp2.qa) mVarC, yc2.r1.f434474y, null, null, null, null, null, false, 126, null);
                    bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    pp2.qa.w4((pp2.qa) mVarC2, yc2.r1.Q, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
                }
                if (((zd2.v0) iVar.P0(zd2.v0.class)).P4) {
                    viewGroup.setVisibility(8);
                } else {
                    viewGroup.setVisibility(0);
                }
            }
        } else if (md2.k4.f304092a.M1(iVar.S0())) {
            viewGroup.setVisibility(8);
            com.tencent.mm.sdk.platformtools.m2.s(str, "setVisible return for isDisableLinkMic", null);
        } else {
            viewGroup.setVisibility(8);
        }
        return viewGroup.getVisibility() == 0;
    }

    @Override // zk2.r6
    public View i() {
        return this.f112163h;
    }

    @Override // zk2.r6
    public ImageView j() {
        ImageView linkMicIcon = this.f112165m;
        kotlin.jvm.internal.o.f(linkMicIcon, "linkMicIcon");
        return linkMicIcon;
    }

    public final void k() throws Resources.NotFoundException {
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f112161f;
        List list = ((zd2.d4) iVar.P0(zd2.d4.class)).f443698o;
        kotlin.jvm.internal.o.f(list, "<get-linkMicUserList>(...)");
        boolean zM = m(list);
        ImageView imageView = this.f112165m;
        View view = this.f112163h;
        ViewGroup viewGroup = this.f112159d;
        if (!zM && !((zd2.d4) iVar.P0(zd2.d4.class)).q4() && !((zd2.d4) iVar.P0(zd2.d4.class)).p4() && ((zd2.d4) iVar.P0(zd2.d4.class)).Y == null) {
            List list2 = ((zd2.d4) iVar.P0(zd2.d4.class)).f443714w;
            kotlin.jvm.internal.o.f(list2, "<get-audienceLinkMicUserList>(...)");
            if (!m(list2)) {
                List list3 = ((zd2.d4) iVar.P0(zd2.d4.class)).f443706s;
                kotlin.jvm.internal.o.f(list3, "<get-anchorPkMicUserList>(...)");
                if (!m(list3)) {
                    Drawable drawable = viewGroup.getContext().getResources().getDrawable(l());
                    com.tencent.mm.ui.gk.f(drawable, viewGroup.getContext().getResources().getColor(R.color.BW_100_Alpha_0_8));
                    imageView.setImageDrawable(drawable);
                    view.setBackground(viewGroup.getContext().getResources().getDrawable(R.drawable.a6z));
                    com.tencent.mm.plugin.finder.live.plugin.s3 s3Var = (com.tencent.mm.plugin.finder.live.plugin.s3) iVar.W0(com.tencent.mm.plugin.finder.live.plugin.s3.class);
                    if (s3Var != null) {
                        int i16 = s3Var.f106299r;
                        if (view != null) {
                            ah0.v.V(new bd0(view, i16));
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
        Drawable drawable2 = viewGroup.getContext().getResources().getDrawable(l());
        com.tencent.mm.ui.gk.f(drawable2, viewGroup.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
        imageView.setImageDrawable(drawable2);
        view.setBackground(viewGroup.getContext().getResources().getDrawable(R.drawable.f38548a70));
    }

    public final int l() {
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f112161f;
        if (((zd2.x0) iVar.P0(zd2.x0.class)).N3()) {
            return R.raw.icon_join_singing_filled;
        }
        qb2.h4 h4Var = ((zd2.d4) iVar.P0(zd2.d4.class)).Y;
        return h4Var != null ? (h4Var.k() || h4Var.g()) ? R.raw.icons_live_connectmic_pk_icon : R.raw.finder_icons_filled_link_mic : R.raw.finder_icons_filled_link_mic;
    }

    public final boolean m(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            xd2.p pVar = (xd2.p) obj;
            if (true ^ (pVar.f422744z > 0 && nt0.kc.c() > pVar.f422744z)) {
                arrayList.add(obj);
            }
        }
        return !arrayList.isEmpty();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n() {
        /*
            Method dump skipped, instructions count: 529
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.j5.n():void");
    }

    @Override // e72.h, e72.o
    public int type() {
        return 10;
    }
}
