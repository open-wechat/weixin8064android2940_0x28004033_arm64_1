package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class u3 extends zk2.r6 implements e72.j {

    /* renamed from: d */
    public final ViewGroup f113261d;

    /* renamed from: e */
    public final aj0.c f113262e;

    /* renamed from: f */
    public final com.tencent.mm.plugin.finder.live.plugin.i f113263f;

    /* renamed from: g */
    public final String f113264g;

    /* renamed from: h */
    public final View f113265h;

    /* renamed from: i */
    public final ImageView f113266i;

    /* renamed from: m */
    public final TextView f113267m;

    /* renamed from: n */
    public final String f113268n;

    /* renamed from: o */
    public final String f113269o;

    /* renamed from: p */
    public boolean f113270p;

    /* renamed from: q */
    public final View f113271q;

    public u3(ViewGroup root, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f113261d = root;
        this.f113262e = statusMonitor;
        this.f113263f = basePlugin;
        this.f113264g = "Finder.FinderLiveAnchorCameraOptionWidget";
        View viewFindViewById = root.findViewById(R.id.er_);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f113265h = viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.erf);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById2;
        this.f113266i = imageView;
        View viewFindViewById3 = root.findViewById(R.id.b53);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f113267m = (TextView) viewFindViewById3;
        this.f113268n = "anchorlive.bottom.videosetting";
        this.f113269o = "anchorlive.bottom.audiosetting";
        this.f113270p = true;
        View viewFindViewById4 = root.findViewById(R.id.b59);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f113271q = viewFindViewById4;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById4, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorCameraOptionWidget", "<init>", "(Landroid/view/ViewGroup;Lcom/tencent/mm/live/plugin/ILiveStatus;Lcom/tencent/mm/plugin/finder/live/plugin/FinderBaseLivePlugin;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById4.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorCameraOptionWidget", "<init>", "(Landroid/view/ViewGroup;Lcom/tencent/mm/live/plugin/ILiveStatus;Lcom/tencent/mm/plugin/finder/live/plugin/FinderBaseLivePlugin;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setOnClickListener(new t3(this));
        Drawable drawable = root.getContext().getResources().getDrawable(R.raw.finder_live_view_setting_icon);
        com.tencent.mm.ui.gk.f(drawable, root.getContext().getResources().getColor(R.color.BW_100_Alpha_0_8));
        imageView.setImageDrawable(drawable);
    }

    @Override // e72.h, e72.o
    public void c() throws JSONException {
        ViewGroup viewGroup = this.f113261d;
        if (viewGroup.getVisibility() != 0 || this.f113270p) {
            this.f113270p = false;
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.w4((pp2.qa) mVarC, yc2.r1.U, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
            zd2.v0 v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class);
            boolean z16 = v0Var != null && v0Var.Y3();
            com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f113263f;
            if (z16) {
                xc2.e eVar = xc2.e.f422337a;
                Object context = viewGroup.getContext();
                xc2.e.l(eVar, context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null, this.f113269o, this.f113271q, null, this.f113267m, 8, null);
                Object context2 = viewGroup.getContext();
                eVar.o(context2 instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context2 : null, "startlive.bottom.audiosetting", true);
            } else {
                com.tencent.mm.plugin.finder.live.plugin.t4 t4Var = (com.tencent.mm.plugin.finder.live.plugin.t4) iVar.W0(com.tencent.mm.plugin.finder.live.plugin.t4.class);
                if (t4Var != null && t4Var.F1()) {
                    xc2.e eVar2 = xc2.e.f422337a;
                    Object context3 = viewGroup.getContext();
                    xc2.e.l(eVar2, context3 instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context3 : null, this.f113268n, this.f113271q, null, this.f113267m, 8, null);
                    Object context4 = viewGroup.getContext();
                    eVar2.o(context4 instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context4 : null, "startlive.bottom.videosetting", true);
                }
            }
            com.tencent.mm.plugin.finder.live.plugin.t4 t4Var2 = (com.tencent.mm.plugin.finder.live.plugin.t4) iVar.W0(com.tencent.mm.plugin.finder.live.plugin.t4.class);
            if (t4Var2 != null) {
                t4Var2.Y = this.f113271q;
            }
            xc2.e eVar3 = xc2.e.f422337a;
            eVar3.j(this.f113268n, false);
            eVar3.j(this.f113269o, false);
        }
        viewGroup.setVisibility(0);
    }

    @Override // e72.j, e72.l
    public oh5.l d() {
        return new oh5.l(Integer.valueOf(R.raw.finder_live_view_setting_icon_regular), Integer.valueOf(R.string.du_));
    }

    @Override // e72.h, e72.o
    public void e() {
        this.f113261d.setVisibility(8);
    }

    @Override // e72.j, e72.m
    public void f(int i16) {
        this.f113265h.performClick();
    }

    @Override // e72.h, e72.o
    public boolean g() {
        boolean z16 = di0.b.T1 != null;
        String str = this.f113264g;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "#checkVisible invisible reason: is secondary device", null);
            return false;
        }
        qb2.nc ncVar = qb2.nc.f334681a;
        zd2.x0 x0Var = (zd2.x0) ncVar.i(zd2.x0.class);
        zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
        boolean z17 = x0Var != null && x0Var.N3();
        boolean z18 = x0Var != null && x0Var.R3();
        boolean z19 = x0Var != null && x0Var.S3();
        boolean z26 = v0Var != null && v0Var.P4;
        com.tencent.mm.sdk.platformtools.m2.j(str, "#checkVisible invisible reason: ".concat(z19 ? "voice room" : z26 ? "game live" : z17 ? "ktv room" : z18 ? "screen cast game" : "all invisible conditions not match"), null);
        return (z19 || z26 || z17 || z18) ? false : true;
    }

    @Override // zk2.r6
    public View i() {
        return this.f113261d.findViewById(R.id.er9);
    }

    @Override // zk2.r6
    public ImageView j() {
        return this.f113266i;
    }

    @Override // e72.h, e72.o
    public int type() {
        return 5;
    }
}
