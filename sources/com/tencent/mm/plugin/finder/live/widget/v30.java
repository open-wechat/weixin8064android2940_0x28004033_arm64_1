package com.tencent.mm.plugin.finder.live.widget;

import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.cheer.CheerCountDownView;
import com.tencent.mm.view.MMPAGView;
import wq4.uy1;
import wq4.wy1;

/* loaded from: classes3.dex */
public final class v30 extends com.tencent.mm.plugin.finder.live.plugin.i implements e72.o, e72.l, e72.n {
    public final ImageView A;
    public int B;
    public final TextView C;
    public final Object D;
    public final boolean E;
    public boolean F;
    public int G;
    public final int H;
    public final long I;

    /* renamed from: J */
    public final Runnable f113373J;
    public kotlinx.coroutines.q2 K;
    public kotlinx.coroutines.q2 L;

    /* renamed from: p */
    public final aj0.c f113374p;

    /* renamed from: q */
    public final com.tencent.mm.plugin.finder.live.plugin.i f113375q;

    /* renamed from: r */
    public final String f113376r;

    /* renamed from: s */
    public final int f113377s;

    /* renamed from: t */
    public final FrameLayout f113378t;

    /* renamed from: u */
    public final RelativeLayout f113379u;

    /* renamed from: v */
    public final ImageView f113380v;

    /* renamed from: w */
    public final MMPAGView f113381w;

    /* renamed from: x */
    public final TextView f113382x;

    /* renamed from: y */
    public final String f113383y;

    /* renamed from: z */
    public final CheerCountDownView f113384z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v30(ViewGroup root, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f113374p = statusMonitor;
        this.f113375q = basePlugin;
        this.f113376r = "Finder.FinderLiveVisitorLikeWidget";
        x52.nl nlVar = x52.nl.f420402a;
        Object objP = ((o32.g) ((oh5.n) x52.nl.C4).getValue()).p();
        Integer num = (Integer) (((Number) objP).intValue() > 0 ? objP : null);
        this.f113377s = num != null ? num.intValue() : 9;
        FrameLayout frameLayout = (FrameLayout) root.findViewById(R.id.f6f);
        this.f113378t = frameLayout;
        RelativeLayout relativeLayout = (RelativeLayout) root.findViewById(R.id.f6e);
        relativeLayout.setContentDescription(root.getContext().getString(R.string.dm0));
        this.f113379u = relativeLayout;
        this.f113380v = (ImageView) root.findViewById(R.id.f6g);
        this.f113381w = (MMPAGView) root.findViewById(R.id.f6h);
        ViewParent parent = root.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        this.f113382x = (TextView) ((ViewGroup) parent).findViewById(R.id.f6i);
        this.f113383y = "finder_live_clap_anim.pag";
        this.f113384z = (CheerCountDownView) root.findViewById(R.id.euv);
        this.A = (ImageView) root.findViewById(R.id.eus);
        this.C = (TextView) basePlugin.f106919f.findViewById(R.id.t2f);
        this.D = root.getContext().getSystemService("vibrator");
        this.E = ((Number) ((o32.g) ((oh5.n) x52.nl.f420596y1).getValue()).p()).intValue() == 0;
        this.H = root.getContext().getResources().getColor(R.color.BW_100_Alpha_0_8);
        this.I = 200L;
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(frameLayout, "finder_live_room_like");
        K0(8);
        frameLayout.setOnTouchListener(new d30(this, root));
        ViewGroup.LayoutParams layoutParams = root.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        md2.k4.m3(md2.k4.f304092a, root, "Finder.FinderLiveVisitorLikeWidget", false, false, 12, null);
        this.f113373J = new m30(this);
    }

    @Override // e72.l
    public void F(int i16) {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        K0(8);
        v1(false);
    }

    @Override // e72.o
    public void c() {
        K0(0);
    }

    @Override // e72.l
    public oh5.l d() {
        return new oh5.l(Integer.valueOf(R.raw.icons_filled_call_good), Integer.valueOf(R.string.daw));
    }

    @Override // e72.o
    public void e() {
        K0(8);
    }

    @Override // e72.o
    public boolean g() {
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f113375q;
        return !((zd2.v0) iVar.P0(zd2.v0.class)).Q && ((zd2.v0) iVar.P0(zd2.v0.class)).C;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.g0) P0(zd2.g0.class)).I3();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final void s1() {
        uy1 uy1Var;
        uy1 uy1Var2;
        ((zd2.v0) P0(zd2.v0.class)).B1++;
        y62.nk nkVar = (y62.nk) T0(y62.nk.class);
        if (nkVar != null) {
            long j16 = ((zd2.v0) P0(zd2.v0.class)).B1;
            StringBuilder sb6 = new StringBuilder("[checkShowBubble] enable = ");
            wy1 wy1Var = nkVar.E;
            boolean z16 = false;
            sb6.append(wy1Var != null ? Boolean.valueOf(wy1Var.getBoolean(0)) : null);
            sb6.append(", limit = ");
            wy1 wy1Var2 = nkVar.E;
            sb6.append(wy1Var2 != null ? Integer.valueOf(wy1Var2.getInteger(2)) : null);
            sb6.append(", bubble = ");
            wy1 wy1Var3 = nkVar.E;
            sb6.append((wy1Var3 == null || (uy1Var2 = (uy1) wy1Var3.getCustom(1)) == null) ? null : ah0.b0.g(uy1Var2));
            sb6.append(", cnt = ");
            sb6.append(j16);
            String string = sb6.toString();
            String str = nkVar.f431342p;
            com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
            wy1 wy1Var4 = nkVar.E;
            if (wy1Var4 != null) {
                if (wy1Var4.getBoolean(0) && ((uy1) wy1Var4.getCustom(1)) != null && j16 >= wy1Var4.getInteger(2)) {
                    z16 = true;
                }
                if (!z16) {
                    wy1Var4 = null;
                }
                if (wy1Var4 == null || (uy1Var = (uy1) wy1Var4.getCustom(1)) == null) {
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j(str, "[checkShowBubble] show bubble by like, cnt = " + j16, null);
                nkVar.f431349w.setValue(uy1Var);
            }
        }
    }

    public final void t1(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f113376r, "[ken_startPostLike] likeCount+1 = " + (this.B + 1) + ", MAX_LIKE_ONE_TIME = " + this.f113377s, null);
        this.K = ld2.u.n(this, null, kotlinx.coroutines.z0.UNDISPATCHED, new n30(this, z16, null), 1, null);
    }

    @Override // e72.o
    public int type() {
        return 14;
    }

    public final void u1(boolean z16) {
        kotlinx.coroutines.q2 q2Var = this.L;
        boolean z17 = false;
        if (q2Var != null && q2Var.a()) {
            z17 = true;
        }
        if (z17) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f113376r, "[startUpLoadLike] upload like job is running", null);
        } else {
            this.L = ld2.u.n(this, null, null, new o30(z16, this, null), 3, null);
        }
    }

    public final void v1(boolean z16) {
        CheerCountDownView cheerCountDownView = this.f113384z;
        if (cheerCountDownView.getVisibility() == 0) {
            ImageView imageView = this.A;
            if (z16) {
                cheerCountDownView.animate().alpha(0.0f).setDuration(1000L).setListener(new p30(this)).start();
                imageView.animate().alpha(0.0f).setDuration(1000L).setListener(new q30(this)).start();
                return;
            }
            kotlinx.coroutines.q2 q2Var = cheerCountDownView.f105684h;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            cheerCountDownView.f105686m = 360.0f;
            imageView.setVisibility(8);
            cheerCountDownView.setVisibility(8);
        }
    }

    public final void w1(String str, di5.l lVar) {
        String str2 = this.f113376r;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "updateCheerIcon:" + str, null);
        if (this.F) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "applaud mode ,return", null);
            return;
        }
        if (str == null || str.length() == 0) {
            ah0.v.V(new u30(this, lVar));
            return;
        }
        gj0.c cVarA = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).a(new oe2.z3(str, com.tencent.mm.plugin.finder.storage.f40.f119622f));
        t30 t30Var = new t30(this, lVar);
        cVarA.getClass();
        cVarA.f247285d = t30Var;
        cVarA.f();
    }

    public final void x1() {
        Object obj = this.D;
        if (obj instanceof Vibrator) {
            if (Build.VERSION.SDK_INT >= 26) {
                ((Vibrator) obj).vibrate(VibrationEffect.createOneShot(10L, 255));
            } else {
                ((Vibrator) obj).vibrate(10L);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
    }
}
