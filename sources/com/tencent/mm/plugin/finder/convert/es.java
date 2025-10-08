package com.tencent.mm.plugin.finder.convert;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.plugin.finder.storage.h70;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import wq4.al0;
import wq4.bb2;
import wq4.bm0;
import wq4.rh4;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes9.dex */
public final class es implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sf2.t4 f97725d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fs f97726e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97727f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WeImageView f97728g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ bb2 f97729h;

    public es(sf2.t4 t4Var, fs fsVar, c75.s0 s0Var, WeImageView weImageView, bb2 bb2Var) {
        this.f97725d = t4Var;
        this.f97726e = fsVar;
        this.f97727f = s0Var;
        this.f97728g = weImageView;
        this.f97729h = bb2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws NoSuchAlgorithmException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderProfileQQMusicConvert$onBindViewHolder$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        sf2.t4 t4Var = this.f97725d;
        t4Var.f355610h = !t4Var.f355610h;
        c75.s0 s0Var = this.f97727f;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        boolean z16 = t4Var.f355610h;
        fs fsVar = this.f97726e;
        fsVar.n(context, this.f97728g, z16, R.color.FG_1);
        Context context2 = s0Var.f20431e;
        if (context2 instanceof Activity) {
            if (t4Var.f355610h) {
                kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type android.app.Activity");
                Activity activity = (Activity) context2;
                fsVar.getClass();
                bb2 bb2Var = this.f97729h;
                if (bb2Var != null) {
                    h70 h70Var = h70.f119756a;
                    String string = bb2Var.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    iv0.r rVarC = h70Var.c(bb2Var, string, 13);
                    rh4 rh4Var = new rh4();
                    rh4Var.set(4, bb2Var.getString(3));
                    rh4Var.set(5, bb2Var.getString(4));
                    rh4Var.set(10, Integer.valueOf(bb2Var.getInteger(9)));
                    rh4Var.set(14, bb2Var.getString(2));
                    rh4Var.set(16, bb2Var.getString(1));
                    rh4Var.set(13, bb2Var.getString(1));
                    rh4Var.set(2, bb2Var.getString(1));
                    String string2 = bb2Var.getString(0);
                    rh4Var.set(11, string2 != null ? string2 : "");
                    DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
                    tl0 tl0Var = new tl0();
                    bm0 bm0Var = new bm0();
                    zk0 zk0Var = new zk0();
                    bm0Var.e(nt0.w1.s());
                    bm0Var.j(nt0.w1.s());
                    bm0Var.g(31);
                    boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    bm0Var.c(System.currentTimeMillis());
                    bm0Var.i(rVarC.P);
                    if (((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ia(rVarC.f272620t)) {
                        bm0Var.b(rVarC.f272620t);
                    }
                    zk0Var.L0(rVarC.f272614n);
                    zk0Var.M0(rVarC.f272615o);
                    zk0Var.N0(rVarC.f272616p);
                    zk0Var.s0(rVarC.f272624x);
                    zk0Var.A0(true);
                    zk0Var.B0(true);
                    zk0Var.R0(rVarC.f272610g);
                    zk0Var.p0(rVarC.f272611h);
                    zk0Var.k0(rh4Var.getInteger(18) > 0 ? 32 : 29);
                    zk0Var.G0(rVarC.f272624x);
                    zk0Var.H0(rVarC.f272617q);
                    al0 al0Var = new al0();
                    al0Var.C = rh4Var;
                    zk0Var.A1 = al0Var;
                    String str = rVarC.f272610g;
                    dl.d4 d4Var = doFavoriteEvent.f51437g;
                    d4Var.f212560d = str;
                    d4Var.f212561e = rVarC.f272611h;
                    d4Var.f212557a = tl0Var;
                    d4Var.f212559c = rh4Var.getInteger(18) <= 0 ? 21 : 32;
                    tl0Var.o(bm0Var);
                    tl0Var.f410838f.add(zk0Var);
                    d4Var.f212565i = activity;
                    d4Var.f212569m = 3;
                    doFavoriteEvent.e();
                }
            } else {
                zz.u uVar = (zz.u) bv4.n0.c(zz.u.class);
                gl.j3 j3Var = t4Var.f355611i;
                ((yz.q) uVar).getClass();
                vz1.o1.m(j3Var, true, null, 14);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderProfileQQMusicConvert$onBindViewHolder$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
