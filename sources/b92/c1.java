package b92;

import android.content.Context;
import android.view.KeyEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.ktv.view.KTVInteractiveWidget;
import com.tencent.mm.plugin.finder.live.ktv.view.render.KtvRenderLayoutView;
import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import dz0.ra;
import java.util.ArrayList;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import ld2.c2;
import md2.k4;
import org.libpag.PAGFile;
import qb2.nc;
import wq4.oz3;
import x52.nl;

/* loaded from: classes14.dex */
public final class c1 extends a {
    public int A;
    public boolean B;
    public final q0 C;

    /* renamed from: c */
    public final p82.e f13231c;

    /* renamed from: d */
    public final wa2.m0 f13232d;

    /* renamed from: e */
    public final String f13233e;

    /* renamed from: f */
    public final c92.a f13234f;

    /* renamed from: g */
    public final ViewGroup f13235g;

    /* renamed from: h */
    public final TextView f13236h;

    /* renamed from: i */
    public final MMPAGView f13237i;

    /* renamed from: j */
    public final TextView f13238j;

    /* renamed from: k */
    public PAGFile f13239k;

    /* renamed from: l */
    public PAGFile f13240l;

    /* renamed from: m */
    public RfxPagFile f13241m;

    /* renamed from: n */
    public RfxPagFile f13242n;

    /* renamed from: o */
    public final KTVInteractiveWidget f13243o;

    /* renamed from: p */
    public int f13244p;

    /* renamed from: q */
    public boolean f13245q;

    /* renamed from: r */
    public long f13246r;

    /* renamed from: s */
    public q2 f13247s;

    /* renamed from: t */
    public ae2.b0 f13248t;

    /* renamed from: u */
    public int f13249u;

    /* renamed from: v */
    public int f13250v;

    /* renamed from: w */
    public int f13251w;

    /* renamed from: x */
    public final t82.a f13252x;

    /* renamed from: y */
    public q2 f13253y;

    /* renamed from: z */
    public oz3 f13254z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(Context context, ViewGroup root, p82.e service, wa2.m0 pluginAbility) {
        c92.c gVar;
        super(context, root);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(service, "service");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        this.f13231c = service;
        this.f13232d = pluginAbility;
        this.f13233e = "KTVSingingWidget";
        KeyEvent.Callback callbackFindViewById = this.f13216b.findViewById(R.id.tb3);
        kotlin.jvm.internal.o.f(callbackFindViewById, "findViewById(...)");
        c92.a aVar = (c92.a) callbackFindViewById;
        this.f13234f = aVar;
        View viewFindViewById = this.f13216b.findViewById(R.id.s_5);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f13235g = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = this.f13216b.findViewById(R.id.s3n);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f13236h = (TextView) viewFindViewById2;
        View viewFindViewById3 = this.f13216b.findViewById(R.id.s62);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f13237i = (MMPAGView) viewFindViewById3;
        View viewFindViewById4 = this.f13216b.findViewById(R.id.fxw);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById4;
        this.f13238j = textView;
        View viewFindViewById5 = this.f13216b.findViewById(R.id.tb2);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f13243o = (KTVInteractiveWidget) viewFindViewById5;
        this.f13249u = -1;
        this.f13252x = new t82.a();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        k4.f304092a.a3(textView);
        KtvRenderLayoutView ktvRenderLayoutView = aVar instanceof KtvRenderLayoutView ? (KtvRenderLayoutView) aVar : null;
        if (ktvRenderLayoutView != null) {
            d92.j jVar = ktvRenderLayoutView.f105795h;
            jVar.getClass();
            jVar.f209230h = ktvRenderLayoutView;
            ktvRenderLayoutView.f105794g.getClass();
            ktvRenderLayoutView.C = service;
            if (((Number) ((o32.g) ((oh5.n) nl.f420474j).getValue()).p()).intValue() == 1) {
                SurfaceView surfaceView = new SurfaceView(ktvRenderLayoutView.getContext());
                ktvRenderLayoutView.addView(surfaceView, new FrameLayout.LayoutParams(-1, -1));
                gVar = new c92.f(surfaceView);
            } else {
                TextureView textureView = new TextureView(ktvRenderLayoutView.getContext());
                textureView.setOpaque(false);
                ktvRenderLayoutView.addView(textureView, new FrameLayout.LayoutParams(-1, -1));
                gVar = new c92.g(textureView, ktvRenderLayoutView.C);
            }
            ktvRenderLayoutView.f105792e = gVar;
            e92.e bVar = ((Number) ((o32.g) ((oh5.n) nl.f420490l).getValue()).p()).intValue() == 1 ? new e92.b() : new e92.c();
            bVar.b(ktvRenderLayoutView);
            bVar.c(service);
            ktvRenderLayoutView.f105793f = bVar;
            c92.c cVar = ktvRenderLayoutView.f105792e;
            if (cVar == null) {
                kotlin.jvm.internal.o.o("ktvRender");
                throw null;
            }
            cVar.a(ktvRenderLayoutView);
            ktvRenderLayoutView.setClipChildren(false);
            MMPAGView mMPAGView = ktvRenderLayoutView.f105801q;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) ktvRenderLayoutView.a(72.0f), (int) ktvRenderLayoutView.a(40.0f));
            layoutParams.gravity = 1;
            layoutParams.topMargin = (int) ktvRenderLayoutView.a(6.0f);
            mMPAGView.setTranslationX(-ktvRenderLayoutView.a(34.0f));
            mMPAGView.setLayoutParams(layoutParams);
            ImageView imageView = ktvRenderLayoutView.f105802r;
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) ktvRenderLayoutView.a(16.0f), (int) ktvRenderLayoutView.a(16.0f));
            layoutParams2.gravity = 1;
            layoutParams2.topMargin = (int) ktvRenderLayoutView.a(36.0f);
            layoutParams2.bottomMargin = (int) ktvRenderLayoutView.a(-4.0f);
            imageView.setLayoutParams(layoutParams2);
            MMPAGView mMPAGView2 = ktvRenderLayoutView.f105803s;
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) ktvRenderLayoutView.a(74.0f), (int) ktvRenderLayoutView.a(28.0f));
            layoutParams3.gravity = 1;
            layoutParams3.topMargin = (int) ktvRenderLayoutView.a(10.0f);
            mMPAGView2.setLayoutParams(layoutParams3);
            ktvRenderLayoutView.addView(mMPAGView);
            ktvRenderLayoutView.addView(imageView);
            ktvRenderLayoutView.addView(mMPAGView2);
            imageView.setVisibility(8);
            mMPAGView.setVisibility(8);
        }
        this.C = new q0(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object f(b92.c1 r7, b92.o0 r8, kotlin.coroutines.Continuation r9) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b92.c1.f(b92.c1, b92.o0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void g(c1 c1Var, o0 o0Var, int i16) {
        c1Var.getClass();
        StringBuilder sb6 = new StringBuilder("startPlayComboPag type: ");
        sb6.append(o0Var);
        sb6.append(" index: ");
        sb6.append(i16);
        sb6.append(" isPlaying: ");
        MMPAGView mMPAGView = c1Var.f13237i;
        sb6.append(mMPAGView.f());
        String string = sb6.toString();
        String str = c1Var.f13233e;
        m2.j(str, string, null);
        if (mMPAGView.f()) {
            m2.j(str, "startPlayComboPag isPlaying progress: " + mMPAGView.getProgress(), null);
        } else {
            kotlinx.coroutines.x0 x0VarB = kotlinx.coroutines.y0.b();
            kotlinx.coroutines.o0 o0Var2 = p1.f293214a;
            kotlinx.coroutines.l.d(x0VarB, kotlinx.coroutines.internal.b0.f293133a, null, new z0(c1Var, o0Var, null), 2, null);
        }
    }

    @Override // b92.a
    public int a() {
        return R.layout.dro;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // b92.a
    public void c(ae2.a0 singState) {
        kotlin.jvm.internal.o.g(singState, "singState");
        this.f13248t = singState instanceof ae2.b0 ? (ae2.b0) singState : null;
        p82.e eVar = this.f13231c;
        eVar.g();
        this.f13246r = 0L;
        this.f13249u = -1;
        Context context = this.f13215a;
        this.f13236h.setText(context.getResources().getString(R.string.mju));
        wa2.m0 pluginAbility = this.f13232d;
        boolean z16 = pluginAbility instanceof com.tencent.mm.plugin.finder.live.plugin.i;
        KTVInteractiveWidget kTVInteractiveWidget = this.f13243o;
        if (z16 && ((ae2.g) ((com.tencent.mm.plugin.finder.live.plugin.i) pluginAbility).P0(ae2.g.class)).F3()) {
            kTVInteractiveWidget.d(pluginAbility);
        } else if (eVar instanceof q92.f) {
            ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
            if (nc.f334689e) {
                kTVInteractiveWidget.getClass();
                kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
                m2.j("KTVInteractiveWidget", "bindSendGiftForAnchor", null);
                if (pluginAbility instanceof ka2.w) {
                    kTVInteractiveWidget.f105784s = new f(pluginAbility);
                    androidx.lifecycle.k0 k0Var = kTVInteractiveWidget.f105784s;
                    kotlin.jvm.internal.o.d(k0Var);
                    ((h62.t) ((ka2.w) pluginAbility).P0(h62.t.class)).f259306n.observe((androidx.lifecycle.y) pluginAbility, k0Var);
                }
            } else {
                kTVInteractiveWidget.c(context, pluginAbility, singState);
            }
        }
        eVar.b(new s0(this));
        ae2.b0 b0Var = this.f13248t;
        boolean z17 = false;
        boolean z18 = b0Var != null ? c2.f297580a.c(b0Var.f2585a.f2665f).f269343a : false;
        StringBuilder sb6 = new StringBuilder("soLoadJob: ");
        q2 q2Var = this.f13247s;
        sb6.append(q2Var != null ? Boolean.valueOf(q2Var.a()) : null);
        sb6.append(" isSoLoadSuccess: ");
        sb6.append(z18);
        m2.j(this.f13233e, sb6.toString(), null);
        q2 q2Var2 = this.f13247s;
        if (q2Var2 != null && q2Var2.a()) {
            z17 = true;
        }
        if (z17 || z18) {
            i(this.f13248t);
        } else {
            kotlinx.coroutines.x0 x0VarA = eVar.a();
            this.f13247s = x0VarA != null ? kotlinx.coroutines.l.d(x0VarA, p1.f293216c, null, new u0(singState, this, null), 2, null) : null;
        }
        h();
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x01c2  */
    @Override // b92.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(wq4.ly3 r28) {
        /*
            Method dump skipped, instructions count: 675
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b92.c1.d(wq4.ly3):void");
    }

    @Override // b92.a
    public void e(ae2.a0 singState) {
        kotlin.jvm.internal.o.g(singState, "singState");
        m2.j(this.f13233e, "onSwitchState: " + singState + " comboPag: " + this.f13237i.f() + " resetStartTimeCount: " + this.f13251w, null);
        if (!this.f13231c.j()) {
            ah0.z.a(np2.b.f313277b, "ktvTimerResetCount", false, null, null, false, false, new w0(this), 60, null);
        }
        this.f13248t = null;
        this.f13254z = null;
        this.f13251w = 0;
        t82.a aVar = this.f13252x;
        aVar.f362356a.clear();
        aVar.f362357b = 500L;
        ah0.v.V(new v0(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h() {
        /*
            r5 = this;
            wa2.m0 r0 = r5.f13232d
            boolean r1 = r0 instanceof com.tencent.mm.plugin.finder.live.plugin.i
            c92.a r2 = r5.f13234f
            r3 = 0
            if (r1 == 0) goto L5c
            com.tencent.mm.plugin.finder.live.plugin.i r0 = (com.tencent.mm.plugin.finder.live.plugin.i) r0
            java.lang.Class<ae2.g> r1 = ae2.g.class
            androidx.lifecycle.c1 r0 = r0.P0(r1)
            ae2.g r0 = (ae2.g) r0
            kotlinx.coroutines.flow.i2 r0 = r0.C
            kotlinx.coroutines.flow.g3 r0 = (kotlinx.coroutines.flow.g3) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L47
            int r0 = r0.intValue()
            com.tencent.trtc.TXChorusMusicPlayer$TXChorusRole r1 = com.tencent.trtc.TXChorusMusicPlayer.TXChorusRole.TXChorusRoleLeadSinger
            int r4 = r1.ordinal()
            if (r0 != r4) goto L2c
            goto L48
        L2c:
            com.tencent.trtc.TXChorusMusicPlayer$TXChorusRole r1 = com.tencent.trtc.TXChorusMusicPlayer.TXChorusRole.TXChorusRoleBackSinger
            int r4 = r1.ordinal()
            if (r0 != r4) goto L35
            goto L48
        L35:
            com.tencent.trtc.TXChorusMusicPlayer$TXChorusRole r1 = com.tencent.trtc.TXChorusMusicPlayer.TXChorusRole.TXChorusRoleAnchor
            int r4 = r1.ordinal()
            if (r0 != r4) goto L3e
            goto L48
        L3e:
            com.tencent.trtc.TXChorusMusicPlayer$TXChorusRole r1 = com.tencent.trtc.TXChorusMusicPlayer.TXChorusRole.TXChorusRoleAudience
            int r4 = r1.ordinal()
            if (r0 != r4) goto L47
            goto L48
        L47:
            r1 = r3
        L48:
            com.tencent.trtc.TXChorusMusicPlayer$TXChorusRole r0 = com.tencent.trtc.TXChorusMusicPlayer.TXChorusRole.TXChorusRoleBackSinger
            if (r1 != r0) goto L5c
            boolean r0 = r2 instanceof com.tencent.mm.plugin.finder.live.ktv.view.render.KtvRenderLayoutView
            if (r0 == 0) goto L53
            r3 = r2
            com.tencent.mm.plugin.finder.live.ktv.view.render.KtvRenderLayoutView r3 = (com.tencent.mm.plugin.finder.live.ktv.view.render.KtvRenderLayoutView) r3
        L53:
            if (r3 == 0) goto L6a
            d92.j r0 = r3.f105795h
            r1 = 200(0xc8, float:2.8E-43)
            r0.f209240r = r1
            goto L6a
        L5c:
            boolean r0 = r2 instanceof com.tencent.mm.plugin.finder.live.ktv.view.render.KtvRenderLayoutView
            if (r0 == 0) goto L63
            r3 = r2
            com.tencent.mm.plugin.finder.live.ktv.view.render.KtvRenderLayoutView r3 = (com.tencent.mm.plugin.finder.live.ktv.view.render.KtvRenderLayoutView) r3
        L63:
            if (r3 == 0) goto L6a
            r0 = 0
            d92.j r1 = r3.f105795h
            r1.f209240r = r0
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b92.c1.h():void");
    }

    public final void i(ae2.b0 b0Var) {
        ae2.n nVar;
        if (b0Var != null) {
            c2 c2Var = c2.f297580a;
            ae2.m mVar = b0Var.f2585a;
            if (!c2Var.c(mVar.f2665f).f269343a || (nVar = b0Var.f2586b) == null) {
                return;
            }
            tg5.a lyric = nVar.f2667b.f2690c;
            ae2.u uVar = nVar.f2669d;
            m2.j(this.f13233e, "on bind with lyrics " + lyric + ", note " + (uVar != null ? uVar.f2686c : null), null);
            KtvRenderLayoutView ktvRenderLayoutView = (KtvRenderLayoutView) this.f13234f;
            ktvRenderLayoutView.getClass();
            kotlin.jvm.internal.o.g(lyric, "lyric");
            d92.g gVar = ktvRenderLayoutView.f105794g;
            gVar.getClass();
            StringBuilder sb6 = new StringBuilder("bind lyrics size: ");
            ArrayList arrayList = lyric.f364354a;
            sb6.append(arrayList != null ? arrayList.size() : 0);
            m2.j("KtvLyricsDrawer", sb6.toString(), null);
            gVar.f209197d = lyric;
            gVar.b();
            int i16 = mVar.f2665f;
            y82.c rVar = i16 == 2 ? new z82.r() : new z82.l();
            rVar.a(new ae2.s(mVar.f2662c, nVar));
            rVar.d(new y0(this, i16, rVar));
        }
    }

    public final void j(oz3 oz3Var) {
        if (oz3Var == null) {
            return;
        }
        int i16 = oz3Var.f406915d;
        KtvRenderLayoutView ktvRenderLayoutView = (KtvRenderLayoutView) this.f13234f;
        ktvRenderLayoutView.f105799o = i16;
        if (!ktvRenderLayoutView.f105796i) {
            e92.e eVar = ktvRenderLayoutView.f105793f;
            if (eVar == null) {
                kotlin.jvm.internal.o.o("drawerLooper");
                throw null;
            }
            eVar.a();
        }
        ktvRenderLayoutView.f105796i = true;
    }
}
