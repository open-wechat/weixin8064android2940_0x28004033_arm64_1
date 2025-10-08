package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import wq4.iz3;

/* loaded from: classes3.dex */
public final class be0 extends i implements View.OnClickListener {
    public final View A;
    public final TextView B;
    public final TextView C;
    public final com.tencent.mm.plugin.finder.live.widget.p9 D;
    public final com.tencent.mm.plugin.finder.live.widget.r8 E;
    public final com.tencent.mm.plugin.finder.live.widget.fa F;
    public int G;
    public final Map H;
    public di5.a I;

    /* renamed from: p */
    public final aj0.c f106084p;

    /* renamed from: q */
    public final oh5.g f106085q;

    /* renamed from: r */
    public final View f106086r;

    /* renamed from: s */
    public final LinearLayout f106087s;

    /* renamed from: t */
    public final RelativeLayout f106088t;

    /* renamed from: u */
    public final RelativeLayout f106089u;

    /* renamed from: v */
    public final TextView f106090v;

    /* renamed from: w */
    public final WeImageView f106091w;

    /* renamed from: x */
    public final RelativeLayout f106092x;

    /* renamed from: y */
    public final RelativeLayout f106093y;

    /* renamed from: z */
    public final View f106094z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0170  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public be0(android.view.ViewGroup r19, aj0.c r20) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.be0.<init>(android.view.ViewGroup, aj0.c):void");
    }

    public static final void s1(be0 be0Var, View view, yc2.r1 r1Var) {
        be0Var.getClass();
        if (view.getVisibility() == 0) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.w4((pp2.qa) mVarC, r1Var, be0Var.H, null, null, null, null, false, 124, null);
        }
    }

    public static final void t1(be0 be0Var, boolean z16) {
        if (z16) {
            be0Var.getClass();
            aj0.c.e(be0Var.f106084p, aj0.b.Z3, null, 2, null);
            return;
        }
        Context context = be0Var.f3734d.getContext();
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity != null) {
            d05.z zVar = d05.z.f207384a;
            ((com.tencent.mm.plugin.finder.live.viewmodel.w7) zVar.a(mMActivity).a(com.tencent.mm.plugin.finder.live.viewmodel.w7.class)).B = ((com.tencent.mm.plugin.finder.live.viewmodel.w7) zVar.a(mMActivity).a(com.tencent.mm.plugin.finder.live.viewmodel.w7.class)).f111024d;
            ((com.tencent.mm.plugin.finder.live.viewmodel.w7) zVar.a(mMActivity).a(com.tencent.mm.plugin.finder.live.viewmodel.w7.class)).D3();
        }
    }

    @Override // aj0.a
    public void A0(int i16, int i17, Intent intent) {
        CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel;
        String str;
        String str2;
        if (i16 != 20010 || intent == null || (captureDataManager$CaptureVideoNormalModel = (CaptureDataManager$CaptureVideoNormalModel) intent.getParcelableExtra("KSEGMENTMEDIAINFO")) == null) {
            return;
        }
        Boolean bool = captureDataManager$CaptureVideoNormalModel.f146450h;
        kotlin.jvm.internal.o.f(bool, "getPhoto(...)");
        if (bool.booleanValue()) {
            str2 = captureDataManager$CaptureVideoNormalModel.f146448f;
            kotlin.jvm.internal.o.f(str2, "getThumbPath(...)");
            str = "";
        } else {
            str = captureDataManager$CaptureVideoNormalModel.f146447e;
            kotlin.jvm.internal.o.f(str, "getVideoPath(...)");
            str2 = captureDataManager$CaptureVideoNormalModel.f146448f;
            kotlin.jvm.internal.o.f(str2, "getThumbPath(...)");
        }
        iz3 iz3Var = new iz3();
        kotlin.jvm.internal.o.f(bool, "getPhoto(...)");
        int i18 = 0;
        if (bool.booleanValue()) {
            iz3Var.set(0, str2);
        } else {
            iz3Var.set(0, null);
            wq4.kc0 kc0Var = new wq4.kc0();
            kc0Var.set(0, str);
            i18 = 1;
            kc0Var.set(1, str2);
            iz3Var.set(1, kc0Var);
        }
        iz3Var.set(2, Integer.valueOf(i18));
        md2.k4 k4Var = md2.k4.f304092a;
        Context context = this.f3734d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        k4Var.o3(context, S0(), iz3Var);
    }

    @Override // aj0.a
    public boolean B0() {
        int i16 = this.G;
        if (i16 == 0) {
            return false;
        }
        if (i16 == 1) {
            v1(false);
        } else {
            if (i16 != 2 && i16 != 3 && i16 != 4) {
                return false;
            }
            v1(true);
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        super.M0(status, bundle);
        int iOrdinal = status.ordinal();
        if (iOrdinal != 138) {
            if (iOrdinal != 139) {
                return;
            }
            v1(false);
            return;
        }
        boolean z16 = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_CAMERA_FROM_KTV", false) : false;
        View view = this.A;
        TextView textView = this.C;
        TextView textView2 = this.B;
        if (z16) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorCameraOptPanelPlugin", "changeUIIfFromKtv", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorCameraOptPanelPlugin", "changeUIIfFromKtv", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setOnClickListener(new qd0(this));
            View view2 = this.f106094z;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorCameraOptPanelPlugin", "changeUIIfFromKtv", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorCameraOptPanelPlugin", "changeUIIfFromKtv", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView2.setText(textView2.getContext().getString(R.string.mj7));
            textView.setText(textView2.getContext().getString(R.string.mj6));
        } else {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorCameraOptPanelPlugin", "changeUIIfFromKtv", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorCameraOptPanelPlugin", "changeUIIfFromKtv", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setOnClickListener(null);
            View view3 = this.f106094z;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorCameraOptPanelPlugin", "changeUIIfFromKtv", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorCameraOptPanelPlugin", "changeUIIfFromKtv", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView2.setText(textView2.getContext().getString(R.string.ehm));
            textView.setText(textView2.getContext().getString(R.string.ehl));
        }
        ah0.v.V(new ae0(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        this.D.h();
        this.F.e();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        vh0.f fVar;
        vh0.f fVar2;
        vh0.f fVar3;
        vh0.f fVar4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorCameraOptPanelPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        boolean z16 = false;
        if (numValueOf != null && numValueOf.intValue() == R.id.agx) {
            v1(false);
        } else {
            Map map = this.H;
            if (numValueOf != null && numValueOf.intValue() == R.id.eta) {
                bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                pp2.qa.j5((pp2.qa) mVarC, yc2.q1.Z, map, null, null, null, null, false, 124, null);
                vh0.i iVar = ((zd2.x0) P0(zd2.x0.class)).f444319s;
                vh0.f fVar5 = iVar != null ? iVar.f381706d : null;
                if (fVar5 != null) {
                    vh0.i iVar2 = ((zd2.x0) P0(zd2.x0.class)).f444319s;
                    fVar5.f381677b = !((iVar2 == null || (fVar4 = iVar2.f381706d) == null) ? true : fVar4.f381677b);
                }
                aj0.b bVar = aj0.b.f3798q;
                Bundle bundle = new Bundle();
                aj0.c cVar = this.f106084p;
                cVar.statusChange(bVar, bundle);
                u1();
                if (cVar.getLiveRole() == 1) {
                    ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                    yc2.h0.f433913i.T.f434262o++;
                    int i16 = gi0.b.f247236a.b().f270147a != 0 ? 1 : 2;
                    bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    pp2.qa.L6((pp2.qa) mVarC2, yc2.i4.f434003f, String.valueOf(i16), null, 4, null);
                }
            } else {
                ViewGroup viewGroup = this.f3734d;
                if (numValueOf != null && numValueOf.intValue() == R.id.et5) {
                    bv4.m mVarC3 = bv4.n0.c(yc2.h0.class);
                    kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                    pp2.qa.j5((pp2.qa) mVarC3, yc2.q1.Y, map, null, null, null, null, false, 124, null);
                    vh0.i iVar3 = ((zd2.x0) P0(zd2.x0.class)).f444319s;
                    if (((iVar3 == null || (fVar3 = iVar3.f381706d) == null || !fVar3.f381677b) ? false : true) == true) {
                        vh0.i iVar4 = ((zd2.x0) P0(zd2.x0.class)).f444319s;
                        if (iVar4 != null && (fVar2 = iVar4.f381706d) != null && fVar2.f381680e) {
                            z16 = true;
                        }
                        WeImageView weImageView = this.f106091w;
                        if (z16) {
                            weImageView.animate().rotationY(180.0f).setDuration(200L).start();
                        } else {
                            weImageView.animate().rotationY(0.0f).setDuration(200L).start();
                        }
                        vh0.i iVar5 = ((zd2.x0) P0(zd2.x0.class)).f444319s;
                        vh0.f fVar6 = iVar5 != null ? iVar5.f381706d : null;
                        if (fVar6 != null) {
                            vh0.i iVar6 = ((zd2.x0) P0(zd2.x0.class)).f444319s;
                            fVar6.f381680e = !((iVar6 == null || (fVar = iVar6.f381706d) == null) ? true : fVar.f381680e);
                        }
                        ei0.v0 v0Var = qb2.nc.f334685c;
                        sh0.f fVar7 = v0Var != null ? v0Var.f221503t : null;
                        if (fVar7 != null) {
                            ((sh0.t) fVar7).j(qb2.nc.f334681a.G());
                        }
                        bv4.m mVarC4 = bv4.n0.c(yc2.h0.class);
                        kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
                        pp2.qa.L6((pp2.qa) mVarC4, yc2.i4.f434026w, "", null, 4, null);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveAnchorCameraOptPanelPlugin", "clickMirror while using front camera, skip!", null);
                        tw4.u7.makeText(viewGroup.getContext(), viewGroup.getContext().getResources().getString(R.string.dwh), 0).show();
                    }
                } else {
                    LinearLayout linearLayout = this.f106087s;
                    if (numValueOf != null && numValueOf.intValue() == R.id.esw) {
                        if (!((zd2.v0) P0(zd2.v0.class)).D3) {
                            tw4.u7.makeText(viewGroup.getContext(), viewGroup.getContext().getString(R.string.egp), 0).show();
                        } else if (vi0.t0.f382088e) {
                            bv4.m mVarC5 = bv4.n0.c(yc2.h0.class);
                            kotlin.jvm.internal.o.f(mVarC5, "getService(...)");
                            pp2.qa.j5((pp2.qa) mVarC5, yc2.q1.X, map, null, null, null, null, false, 124, null);
                            this.G = 2;
                            linearLayout.animate().translationY(com.tencent.mm.ui.nk.b(viewGroup.getContext()).y).setDuration(100L).setListener(new td0(this)).start();
                        } else {
                            ld2.u.e(this, null, null, new sd0(this, null), 3, null);
                        }
                    } else if (numValueOf != null && numValueOf.intValue() == R.id.esq) {
                        if (((zd2.v0) P0(zd2.v0.class)).C3) {
                            vi0.k kVar = vi0.d0.f381967c;
                            if (kVar != null && kVar.f382044a) {
                                bv4.m mVarC6 = bv4.n0.c(yc2.h0.class);
                                kotlin.jvm.internal.o.f(mVarC6, "getService(...)");
                                pp2.qa.j5((pp2.qa) mVarC6, yc2.q1.V, map, null, null, null, null, false, 124, null);
                                this.G = 3;
                                linearLayout.animate().translationY(com.tencent.mm.ui.nk.b(viewGroup.getContext()).y).setDuration(100L).setListener(new rd0(this)).start();
                            } else {
                                com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(viewGroup.getContext());
                                r1Var.g(viewGroup.getContext().getResources().getString(R.string.mi9));
                                String string = viewGroup.getContext().getResources().getString(R.string.d3z);
                                kotlin.jvm.internal.o.f(string, "getString(...)");
                                r1Var.a(false);
                                r1Var.n(string);
                                r1Var.o();
                            }
                        } else {
                            tw4.u7.makeText(viewGroup.getContext(), viewGroup.getContext().getString(R.string.egp), 0).show();
                        }
                    } else if (numValueOf != null && numValueOf.intValue() == R.id.et2) {
                        if (vi0.i1.f382033e) {
                            bv4.m mVarC7 = bv4.n0.c(yc2.h0.class);
                            kotlin.jvm.internal.o.f(mVarC7, "getService(...)");
                            pp2.qa.j5((pp2.qa) mVarC7, yc2.q1.W, map, null, null, null, null, false, 124, null);
                            this.G = 4;
                            linearLayout.animate().translationY(com.tencent.mm.ui.nk.b(viewGroup.getContext()).y).setDuration(100L).setListener(new vd0(this)).start();
                        } else {
                            ld2.u.e(this, null, null, new ud0(this, null), 3, null);
                        }
                    } else if (numValueOf != null && numValueOf.intValue() == R.id.etb) {
                        v1(false);
                        if (rg0.j1.u().l()) {
                            md2.k4 k4Var = md2.k4.f304092a;
                            Context context = viewGroup.getContext();
                            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                            k4Var.m1((MMActivity) context, 20010);
                        } else {
                            tw4.u7.l(viewGroup.getContext());
                        }
                    } else if (numValueOf != null && numValueOf.intValue() == R.id.etf) {
                        int i17 = this.G;
                        if (i17 == 3) {
                            bv4.m mVarC8 = bv4.n0.c(yc2.h0.class);
                            kotlin.jvm.internal.o.f(mVarC8, "getService(...)");
                            pp2.qa.L6((pp2.qa) mVarC8, yc2.i4.f434022u, "", null, 4, null);
                            if (this.E.f113015c.getSuitMode()) {
                                v1(true);
                            }
                        } else if (i17 == 2) {
                            bv4.m mVarC9 = bv4.n0.c(yc2.h0.class);
                            kotlin.jvm.internal.o.f(mVarC9, "getService(...)");
                            pp2.qa.L6((pp2.qa) mVarC9, yc2.i4.f434024v, "", null, 4, null);
                        } else if (i17 == 4) {
                            bv4.m mVarC10 = bv4.n0.c(yc2.h0.class);
                            kotlin.jvm.internal.o.f(mVarC10, "getService(...)");
                            pp2.qa.L6((pp2.qa) mVarC10, yc2.i4.U, "", null, 4, null);
                        } else {
                            v1(false);
                        }
                    } else if (numValueOf != null && numValueOf.intValue() == R.id.er3) {
                        v1(false);
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorCameraOptPanelPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public final void u1() {
        vh0.f fVar;
        vh0.i iVar = ((zd2.x0) P0(zd2.x0.class)).f444319s;
        boolean z16 = false;
        if (iVar != null && (fVar = iVar.f381706d) != null && fVar.f381677b) {
            z16 = true;
        }
        TextView textView = this.f106090v;
        WeImageView weImageView = this.f106091w;
        ViewGroup viewGroup = this.f3734d;
        if (z16) {
            weImageView.setIconColor(viewGroup.getContext().getResources().getColor(R.color.FG_0));
            textView.setTextColor(viewGroup.getContext().getResources().getColor(R.color.FG_1));
        } else {
            weImageView.setIconColor(viewGroup.getContext().getResources().getColor(R.color.FG_2));
            textView.setTextColor(viewGroup.getContext().getResources().getColor(R.color.FG_2));
        }
    }

    public final void v1(boolean z16) {
        ah0.v.V(new yd0(this, z16));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        com.tencent.mm.plugin.finder.live.widget.p9 p9Var = this.D;
        p9Var.f112797g.setAdapter(p9Var.f112798h);
    }
}
