package com.tencent.mm.plugin.mv.ui.uic;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.view.FrameListView2;
import com.tencent.mm.plugin.mv.ui.view.MusicMvSliderSeekBar;
import com.tencent.mm.plugin.thumbplayer.view.MMTPVideoLayout;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes10.dex */
public final class z5 extends UIComponent {
    public Bitmap A;
    public boolean B;
    public final int C;
    public long D;
    public final kotlinx.coroutines.x0 E;
    public final j5 F;
    public final k5 G;
    public w4 H;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f142753d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f142754e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f142755f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f142756g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f142757h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f142758i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f142759m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f142760n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f142761o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f142762p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f142763q;

    /* renamed from: r, reason: collision with root package name */
    public y64.d f142764r;

    /* renamed from: s, reason: collision with root package name */
    public long f142765s;

    /* renamed from: t, reason: collision with root package name */
    public long f142766t;

    /* renamed from: u, reason: collision with root package name */
    public long f142767u;

    /* renamed from: v, reason: collision with root package name */
    public float f142768v;

    /* renamed from: w, reason: collision with root package name */
    public xa3.q f142769w;

    /* renamed from: x, reason: collision with root package name */
    public int f142770x;

    /* renamed from: y, reason: collision with root package name */
    public Bitmap f142771y;

    /* renamed from: z, reason: collision with root package name */
    public int f142772z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f142753d = oh5.h.a(new x5(this));
        this.f142754e = oh5.h.a(new c5(this));
        this.f142755f = oh5.h.a(new h5(this));
        this.f142756g = oh5.h.a(new y5(this));
        this.f142757h = oh5.h.a(new v5(this));
        this.f142758i = oh5.h.a(new b5(this));
        this.f142759m = oh5.h.a(new a5(this));
        this.f142760n = oh5.h.a(new d5(activity));
        this.f142761o = oh5.h.a(new z4(this));
        this.f142762p = oh5.h.a(new l5(this));
        this.f142763q = oh5.h.a(new e5(this));
        this.f142770x = Integer.MAX_VALUE;
        this.f142772z = Integer.MAX_VALUE;
        this.C = is4.a.b(activity, 48);
        this.D = -1L;
        this.E = kotlinx.coroutines.y0.b();
        this.F = new j5(this);
        this.G = new k5(this);
    }

    public static final void B3(z5 z5Var) {
        u64.b effector;
        xa3.q qVar = z5Var.f142769w;
        if (qVar != null) {
            int i16 = qVar.f421950e;
            if (qVar.f421957o == null || i16 > z5Var.f142770x) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvMakerItemEditUIC", "tryCatchFirstFrame, timeInMv:" + i16 + ", firstRenderTime:" + z5Var.f142770x, null);
            y64.d dVar = z5Var.f142764r;
            if (dVar == null || (effector = dVar.getEffector()) == null) {
                return;
            }
            u64.h0 h0Var = (u64.h0) effector;
            h0Var.G = new w5(i16, z5Var);
            h0Var.F = true;
            com.tencent.mm.sdk.platformtools.m2.j(h0Var.f370306a, "request snapshot", null);
        }
    }

    public final x4 C3() {
        return (x4) ((oh5.n) this.f142761o).getValue();
    }

    public final RecyclerView D3() {
        return (RecyclerView) ((oh5.n) this.f142759m).getValue();
    }

    public final LinearLayout E3() {
        return (LinearLayout) ((oh5.n) this.f142754e).getValue();
    }

    public final MusicMvSliderSeekBar F3() {
        return (MusicMvSliderSeekBar) ((oh5.n) this.f142762p).getValue();
    }

    public final ImageView G3() {
        return (ImageView) ((oh5.n) this.f142757h).getValue();
    }

    public final ta3.c I3() {
        return (ta3.c) ((oh5.n) this.f142753d).getValue();
    }

    public final void J3() {
        FrameListView2 frameListView2;
        int itemCount = C3().getItemCount();
        for (int i16 = 0; i16 < itemCount; i16++) {
            androidx.recyclerview.widget.h3 h3VarO0 = D3().o0(i16);
            y4 y4Var = h3VarO0 instanceof y4 ? (y4) h3VarO0 : null;
            if (y4Var != null && (frameListView2 = y4Var.f142740d) != null) {
                l65.k kVar = frameListView2.f142795t;
                if (kVar != null) {
                    kVar.destroy();
                }
                frameListView2.f142795t = null;
                frameListView2.f142784f = null;
                com.tencent.mm.sdk.platformtools.m2.j(frameListView2.f142782d, "clearThumb", null);
                frameListView2.f142785g.clear();
                frameListView2.f142786h = null;
                frameListView2.postInvalidate();
            }
        }
        C3().f142712e = null;
        D3().postInvalidate();
    }

    public final void K3(boolean z16) {
        y64.b player;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvMakerItemEditUIC", "setShow:" + z16, null);
        if (z16) {
            G3().setImageDrawable(null);
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((h4) d05.z.f207384a.a(activity).a(h4.class)).I3();
            E3().setVisibility(0);
            E3().animate().alpha(1.0f).setDuration(250L).setListener(new m5(this)).start();
            return;
        }
        G3().setImageDrawable(null);
        y64.d dVar = this.f142764r;
        if (dVar != null && (player = dVar.getPlayer()) != null) {
            y64.b.h(player, false, false, 3, null);
        }
        J3();
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        h4 h4Var = (h4) d05.z.f207384a.a(activity2).a(h4.class);
        h4Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvMakerFixEditUIC", "resumeVideo", null);
        h4Var.E3().notifyItemChanged(h4Var.f142352n.f143051m);
        E3().animate().alpha(0.0f).withEndAction(new n5(this)).start();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        if (E3().getVisibility() != 0) {
            return super.onBackPressed();
        }
        w4 w4Var = this.H;
        if (w4Var == null) {
            return true;
        }
        ((bb3.j0) w4Var).a(this.B);
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        F3().setCursorColor(-1);
        F3().setCursorWidth(is4.a.b(getActivity(), 2));
        I3().f362857b.setOnClickListener(new f5(this));
        I3().f362858c.setOnClickListener(new g5(this));
        E3().setAlpha(0.0f);
        D3().setAdapter(C3());
        D3().setLayoutManager((LinearLayoutManager) ((oh5.n) this.f142760n).getValue());
        D3().f(this.G);
        oa0.q qVar = (oa0.q) bv4.n0.c(oa0.q.class);
        AppCompatActivity context = getActivity();
        ((na0.q) qVar).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        MMTPVideoLayout mMTPVideoLayout = new MMTPVideoLayout((Context) context, false);
        this.f142764r = mMTPVideoLayout;
        mMTPVideoLayout.c();
        Object obj = this.f142764r;
        View view = obj instanceof View ? (View) obj : null;
        if (view != null) {
            view.setKeepScreenOn(true);
        }
        Object obj2 = this.f142764r;
        View view2 = obj2 instanceof View ? (View) obj2 : null;
        if (view2 != null) {
            view2.setId(R.id.k0o);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        FrameLayout frameLayout = (FrameLayout) ((oh5.n) this.f142756g).getValue();
        Object obj3 = this.f142764r;
        kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type android.view.View");
        frameLayout.addView((View) obj3, layoutParams);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        u64.b effector;
        y64.b player;
        y64.d dVar = this.f142764r;
        if (dVar != null && (player = dVar.getPlayer()) != null) {
            player.recycle();
        }
        y64.d dVar2 = this.f142764r;
        if (dVar2 != null && (effector = dVar2.getEffector()) != null) {
            u64.h0 h0Var = (u64.h0) effector;
            com.tencent.mm.sdk.platformtools.q3 q3Var = h0Var.f370310e;
            if (q3Var != null) {
                q3Var.removeCallbacksAndMessages(null);
            }
            h0Var.e(new u64.f0(h0Var));
        }
        l65.c cVar = l65.h.f296176h;
        l65.h.f296177i.evictAll();
    }
}
