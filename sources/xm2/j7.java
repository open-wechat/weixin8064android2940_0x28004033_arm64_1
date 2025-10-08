package xm2;

import android.app.Activity;
import android.content.Context;
import android.os.HandlerThread;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.y;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import com.tencent.mm.app.x;
import com.tencent.mm.autogen.events.FinderVideoCtrlEvent;
import com.tencent.mm.autogen.events.MMFinderUIScreenShotEvent;
import com.tencent.mm.autogen.events.MemberStatusEvent;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.FinderHomeUI;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoCore$finderSeekEventListener$1;
import com.tencent.mm.plugin.finder.video.autoplay.FinderMultiFlowVideoAutoPlayManager;
import com.tencent.mm.plugin.finder.video.autoplay.FinderVideoAutoPlayManager;
import com.tencent.mm.plugin.finder.view.s4;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderProfileDrawerUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.plugin.finder.viewmodel.component.a50;
import com.tencent.mm.plugin.finder.viewmodel.component.ia0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.component.pg;
import com.tencent.mm.plugin.finder.viewmodel.component.w40;
import com.tencent.mm.plugin.finder.viewmodel.component.y7;
import com.tencent.mm.plugin.findersdk.receiver.HeadsetReceiver;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import d05.z;
import dl.pd;
import dl.x00;
import kotlin.jvm.internal.o;
import kq1.a;
import lq1.v;
import oh5.l;
import ph5.c1;
import rg0.j1;
import wq4.al2;
import xm2.ha;
import xm2.j7;
import xm2.o9;
import ym2.b0;

/* loaded from: classes2.dex */
public final class j7 extends t52.b implements com.tencent.mm.app.l2, k9 {
    public final FinderVideoCore$finderSeekEventListener$1 A;
    public long B;

    /* renamed from: g */
    public final int f424993g;

    /* renamed from: h */
    public final ia0 f424994h;

    /* renamed from: i */
    public dj2.h f424995i;

    /* renamed from: m */
    public g42.i f424996m;

    /* renamed from: n */
    public ym2.b0 f424997n;

    /* renamed from: o */
    public tf2.v f424998o;

    /* renamed from: p */
    public IListener f424999p;

    /* renamed from: q */
    public ho4.j0 f425000q;

    /* renamed from: r */
    public AppCompatActivity f425001r;

    /* renamed from: s */
    public Fragment f425002s;

    /* renamed from: t */
    public boolean f425003t;

    /* renamed from: u */
    public boolean f425004u;

    /* renamed from: v */
    public boolean f425005v;

    /* renamed from: w */
    public boolean f425006w;

    /* renamed from: x */
    public boolean f425007x;

    /* renamed from: y */
    public IListener f425008y;

    /* renamed from: z */
    public int f425009z;

    /* JADX WARN: Type inference failed for: r0v2, types: [com.tencent.mm.plugin.finder.video.FinderVideoCore$finderSeekEventListener$1] */
    public j7(int i16) {
        this.f424993g = i16;
        this.f424994h = (ia0) d05.u.f207372a.e(pp2.f5.class).c(ia0.class);
        this.f425003t = true;
        this.f425006w = true;
        this.f425007x = true;
        this.f425009z = -1;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.A = new IListener<FinderVideoCtrlEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.video.FinderVideoCore$finderSeekEventListener$1
            {
                this.__eventId = 726298794;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                pd pdVar;
                int i17;
                FinderVideoCtrlEvent event = (FinderVideoCtrlEvent) iEvent;
                o.g(event, "event");
                j7 j7Var = this.f122912d;
                AppCompatActivity appCompatActivity = j7Var.f425001r;
                if (appCompatActivity != null && ((i17 = (pdVar = event.f51682g).f213830b) == 0 || i17 == appCompatActivity.hashCode())) {
                    boolean z16 = pdVar.f213829a;
                    ia0 ia0Var = j7Var.f424994h;
                    if (z16) {
                        if (pdVar.f213830b != 0) {
                            b0 b0Var2 = j7Var.f424997n;
                            if (b0Var2 != null) {
                                b0Var2.J(false);
                                b0Var2.f0("FinderVideoCtrlEvent");
                            }
                        } else {
                            ((FinderVideoRecycler) ia0Var).S3(appCompatActivity);
                        }
                        j7Var.o0().G3();
                        m2.j("FinderVideoCore", j7Var.m0() + " resume video from event", null);
                    } else {
                        b0 b0Var3 = j7Var.f424997n;
                        if (b0Var3 != null) {
                            b0Var3.J(true);
                        }
                        if (!pdVar.f213831c) {
                            ((FinderVideoRecycler) ia0Var).P3(appCompatActivity);
                        }
                        j7Var.o0().F3();
                        m2.j("FinderVideoCore", j7Var.m0() + " pause video from event", null);
                    }
                }
                return true;
            }
        };
    }

    public static /* synthetic */ void t0(j7 j7Var, AppCompatActivity appCompatActivity, Fragment fragment, f7 f7Var, boolean z16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            fragment = null;
        }
        if ((i16 & 4) != 0) {
            f7Var = null;
        }
        if ((i16 & 8) != 0) {
            z16 = false;
        }
        j7Var.s0(appCompatActivity, fragment, f7Var, z16);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00a7  */
    @Override // xm2.k9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void L() {
        /*
            Method dump skipped, instructions count: 309
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xm2.j7.L():void");
    }

    @Override // xm2.k9
    public void V() {
        ((FinderVideoRecycler) this.f424994h).N3(h7.f424933d);
    }

    @Override // xm2.k9
    public void c(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        ((FinderVideoRecycler) this.f424994h).P3(context);
        o0().F3();
        Activity activity = (Activity) context;
        d05.z zVar = d05.z.f207384a;
        if (!(activity instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!((pg) zVar.a((AppCompatActivity) activity).a(pg.class)).f127401p) {
            pg.f127391z = false;
            com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "resumeFromClickFloatBallAndBack:false", null);
        }
        IListener iListener = this.f425008y;
        if (iListener != null) {
            iListener.dead();
        } else {
            kotlin.jvm.internal.o.o("screenShotEvent");
            throw null;
        }
    }

    @Override // xm2.k9
    public void e(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        l0();
        L();
        ((FinderVideoRecycler) this.f424994h).S3(context);
        o0().G3();
        IListener iListener = this.f425008y;
        if (iListener == null) {
            kotlin.jvm.internal.o.o("screenShotEvent");
            throw null;
        }
        iListener.dead();
        IListener iListener2 = this.f425008y;
        if (iListener2 != null) {
            iListener2.alive();
        } else {
            kotlin.jvm.internal.o.o("screenShotEvent");
            throw null;
        }
    }

    @Override // xm2.k9
    public void f() {
        ho4.j0 j0Var = this.f425000q;
        if (j0Var != null) {
            ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(j0Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l0() {
        /*
            r6 = this;
            java.lang.Class<ho4.k0> r0 = ho4.k0.class
            bv4.m r0 = bv4.n0.c(r0)
            ho4.k0 r0 = (ho4.k0) r0
            ho4.e r0 = r0.uc()
            ho4.j0 r1 = r0.f263792b
            r2 = 0
            if (r1 == 0) goto L16
            io4.e r1 = (io4.e) r1
            ho4.i0 r1 = r1.f271783b
            goto L17
        L16:
            r1 = r2
        L17:
            ho4.k r3 = ho4.k.f263803c
            boolean r1 = kotlin.jvm.internal.o.b(r1, r3)
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L36
            ho4.j0 r1 = r0.f263792b
            if (r1 == 0) goto L2a
            io4.e r1 = (io4.e) r1
            ho4.i0 r1 = r1.f271783b
            goto L2b
        L2a:
            r1 = r2
        L2b:
            ho4.l r5 = ho4.l.f263804c
            boolean r1 = kotlin.jvm.internal.o.b(r1, r5)
            if (r1 == 0) goto L34
            goto L36
        L34:
            r1 = r4
            goto L37
        L36:
            r1 = r3
        L37:
            boolean r5 = r0.f263791a
            if (r5 == 0) goto L78
            boolean r5 = gp.b.l(r2, r4)
            if (r5 == 0) goto L43
            if (r1 != 0) goto L79
        L43:
            l52.o0 r1 = l52.p1.L
            l52.p1 r1 = r1.a()
            boolean r1 = r1.B1()
            if (r1 == 0) goto L5f
            ho4.j0 r1 = r0.f263792b
            if (r1 == 0) goto L57
            io4.e r1 = (io4.e) r1
            ho4.i0 r2 = r1.f271783b
        L57:
            ho4.o r1 = ho4.o.f263806c
            boolean r1 = kotlin.jvm.internal.o.b(r2, r1)
            if (r1 != 0) goto L79
        L5f:
            ho4.j0 r0 = r0.f263792b
            if (r0 == 0) goto L74
            io4.e r0 = (io4.e) r0
            ho4.i0 r0 = r0.f271783b
            if (r0 == 0) goto L74
            java.lang.String r0 = r0.f263800a
            if (r0 == 0) goto L74
            java.lang.String r1 = "ting_"
            boolean r0 = wk5.i0.w(r0, r1, r4)
            goto L75
        L74:
            r0 = r4
        L75:
            if (r0 == 0) goto L78
            goto L79
        L78:
            r3 = r4
        L79:
            r6.f425004u = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: xm2.j7.l0():void");
    }

    public final String m0() {
        return "tabType:" + this.f424993g + '.' + hashCode();
    }

    @Override // xm2.k9
    public ym2.b0 n() {
        return this.f424997n;
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n0() {
        /*
            r10 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r10.m0()
            r0.append(r1)
            java.lang.String r1 = " gainAudioFocus: tabType="
            r0.append(r1)
            int r1 = r10.f424993g
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "FinderVideoCore"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            r0 = 1
            r10.f425003t = r0
            androidx.appcompat.app.AppCompatActivity r1 = r10.f425001r
            boolean r3 = r1 instanceof com.tencent.mm.plugin.finder.ui.FinderHomeUI
            if (r3 == 0) goto L2c
            com.tencent.mm.plugin.finder.ui.FinderHomeUI r1 = (com.tencent.mm.plugin.finder.ui.FinderHomeUI) r1
            goto L2d
        L2c:
            r1 = r2
        L2d:
            r3 = 0
            if (r1 == 0) goto Lc8
            d05.z r4 = d05.z.f207384a
            d05.v r5 = r4.a(r1)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC> r6 = com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC.class
            androidx.lifecycle.c1 r5 = r5.a(r6)
            com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC r5 = (com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC) r5
            com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment r5 = r5.getActiveFragment()
            d05.v r1 = r4.a(r1)
            androidx.lifecycle.c1 r1 = r1.a(r6)
            com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC r1 = (com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC) r1
            java.util.ArrayList r1 = r1.getFragments()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r1 = r1.iterator()
        L59:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L9a
            java.lang.Object r6 = r1.next()
            r7 = r6
            com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment r7 = (com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment) r7
            androidx.lifecycle.o r8 = r7.getLifecycle()
            androidx.lifecycle.n r8 = r8.b()
            androidx.lifecycle.n r9 = androidx.lifecycle.n.CREATED
            boolean r8 = r8.a(r9)
            if (r8 == 0) goto L93
            int r7 = r7.f121580p
            int r8 = r5.f121580p
            if (r7 == r8) goto L93
            androidx.fragment.app.Fragment r8 = r10.f425002s
            boolean r9 = r8 instanceof com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment
            if (r9 == 0) goto L85
            com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment r8 = (com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment) r8
            goto L86
        L85:
            r8 = r2
        L86:
            if (r8 == 0) goto L8e
            int r8 = r8.f121580p
            if (r7 != r8) goto L8e
            r7 = r0
            goto L8f
        L8e:
            r7 = r3
        L8f:
            if (r7 != 0) goto L93
            r7 = r0
            goto L94
        L93:
            r7 = r3
        L94:
            if (r7 == 0) goto L59
            r4.add(r6)
            goto L59
        L9a:
            java.util.Iterator r1 = r4.iterator()
        L9e:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lc8
            java.lang.Object r2 = r1.next()
            com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment r2 = (com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment) r2
            java.lang.String r4 = "fragment"
            kotlin.jvm.internal.o.g(r2, r4)
            d05.z r4 = d05.z.f207384a
            d05.v r2 = r4.b(r2)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.u70> r4 = com.tencent.mm.plugin.finder.viewmodel.component.u70.class
            d05.b0 r2 = r2.e(r4)
            com.tencent.mm.plugin.finder.viewmodel.component.u70 r2 = (com.tencent.mm.plugin.finder.viewmodel.component.u70) r2
            if (r2 == 0) goto L9e
            xm2.j7 r2 = r2.I3()
            if (r2 == 0) goto L9e
            r2.f425003t = r0
            goto L9e
        Lc8:
            androidx.appcompat.app.AppCompatActivity r0 = r10.f425001r
            com.tencent.mm.plugin.finder.viewmodel.component.ia0 r1 = r10.f424994h
            com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler r1 = (com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler) r1
            r1.getClass()
            com.tencent.mm.plugin.finder.viewmodel.component.o90 r2 = new com.tencent.mm.plugin.finder.viewmodel.component.o90
            r2.<init>(r1, r0, r3)
            ah0.v.V(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: xm2.j7.n0():void");
    }

    public final tf2.v o0() {
        tf2.v vVar = this.f424998o;
        if (vVar != null) {
            return vVar;
        }
        kotlin.jvm.internal.o.o("musicManager");
        throw null;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        ((FinderVideoRecycler) this.f424994h).P3(null);
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
    }

    @Override // xm2.k9
    public boolean r() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderVideoCore", m0() + " isDefaultMute: hasAudioFocus=" + this.f425003t + ", hasCareFloatBall=" + this.f425004u + " isVoiping:" + this.f425005v, null);
        return (!this.f425003t && this.f425004u) || this.f425005v;
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r0(ho4.i0 r11) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xm2.j7.r0(ho4.i0):void");
    }

    @Override // xm2.k9
    public dj2.h s() {
        return this.f424995i;
    }

    public final void s0(final AppCompatActivity context, Fragment fragment, f7 f7Var, boolean z16) {
        ym2.b0 finderMultiFlowVideoAutoPlayManager;
        dj2.h hVar;
        h42.c cVarL3;
        kotlin.jvm.internal.o.g(context, "context");
        this.f425001r = context;
        this.f425002s = fragment;
        this.f425008y = new IListener<MMFinderUIScreenShotEvent>(this) { // from class: com.tencent.mm.plugin.finder.video.FinderVideoCore$onInitialize$1

            /* renamed from: e, reason: collision with root package name */
            public final /* synthetic */ j7 f122914e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this.f122913d);
                this.f122914e = this;
                this.__eventId = 1609849418;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                s4 s4VarC3;
                MMFinderUIScreenShotEvent event = (MMFinderUIScreenShotEvent) iEvent;
                o.g(event, "event");
                j7 j7Var = this.f122914e;
                j7Var.getClass();
                AppCompatActivity activity = this.f122913d;
                o.g(activity, "activity");
                z zVar = z.f207384a;
                FinderProfileDrawerUIC finderProfileDrawerUIC = (FinderProfileDrawerUIC) zVar.a(activity).e(FinderProfileDrawerUIC.class);
                boolean z17 = finderProfileDrawerUIC != null && finderProfileDrawerUIC.C3();
                FinderHomeUIC finderHomeUIC = (FinderHomeUIC) zVar.a(activity).e(FinderHomeUIC.class);
                Integer numValueOf = finderHomeUIC != null ? Integer.valueOf(finderHomeUIC.C3()) : null;
                if ((!(activity instanceof FinderHomeUI) || (numValueOf != null && numValueOf.intValue() == j7Var.f424993g)) && !z17) {
                    o9 o9VarF3 = ((FinderVideoRecycler) j7Var.f424994h).F3(activity);
                    ha f118002p = o9VarF3 != null ? o9VarF3.getF118002p() : null;
                    if (o9VarF3 != null && f118002p != null) {
                        y7 y7Var = (y7) zVar.a(activity).e(y7.class);
                        int i16 = (y7Var == null || (s4VarC3 = y7Var.C3()) == null || !s4VarC3.b()) ? 0 : 1;
                        jz jzVar = activity instanceof MMFragmentActivity ? (jz) zVar.a(activity).a(jz.class) : null;
                        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
                        v vVar = (v) n0.c(v.class);
                        l[] lVarArr = new l[7];
                        lVarArr[0] = new l("view_id", "screen_shot");
                        lVarArr[1] = new l("finder_tab_context_id", al2VarJ3 != null ? al2VarJ3.getString(2) : null);
                        lVarArr[2] = new l("finder_context_id", al2VarJ3 != null ? al2VarJ3.getString(1) : null);
                        lVarArr[3] = new l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
                        lVarArr[4] = new l("feed_id", ah0.v.t(f118002p.f424940f.getFeedId()));
                        lVarArr[5] = new l("video_progress", Long.valueOf(o9VarF3.getCurrentPlayMs()));
                        lVarArr[6] = new l("is_pull_comment", Integer.valueOf(i16));
                        ((a) vVar).Qb("screenshot", null, c1.j(lVarArr), 1, false);
                    }
                }
                return true;
            }
        };
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(context).a(tf2.v.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        this.f424998o = (tf2.v) c1VarA;
        a50 a50Var = (a50) d05.z.f207384a.a(context).a(a50.class);
        a50Var.getClass();
        StringBuilder sb6 = new StringBuilder("[init] tabType=");
        int i16 = this.f424993g;
        sb6.append(i16);
        sb6.append(" limitPlayDuration=");
        sb6.append(a50Var.f125699h);
        sb6.append(" limitPlayCount=");
        sb6.append(a50Var.f125700i);
        ym2.b0 b0Var = null;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SilentPlayControlUIC", sb6.toString(), null);
        Activity context2 = a50Var.getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        jz jzVar = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
        if (jzVar != null && (cVarL3 = jzVar.L3(i16)) != null) {
            cVarL3.a(new w40(a50Var));
        }
        ia0 ia0Var = this.f424994h;
        final FinderVideoRecycler finderVideoRecycler = (FinderVideoRecycler) ia0Var;
        finderVideoRecycler.getClass();
        final String strValueOf = String.valueOf(context.hashCode());
        if (finderVideoRecycler.f125672q == 0) {
            finderVideoRecycler.f125680y.alive();
            oh5.l lVarH1 = a20.f118939a.h1();
            finderVideoRecycler.f125664f = ((Number) lVarH1.f319907d).intValue();
            finderVideoRecycler.f125663e = ((Boolean) lVarH1.f319908e).booleanValue();
            int i17 = finderVideoRecycler.f125664f - 1;
            if (i17 > 4) {
                i17 = 4;
            }
            finderVideoRecycler.f125665g = i17;
            HeadsetReceiver headsetReceiver = new HeadsetReceiver();
            finderVideoRecycler.f125673r = headsetReceiver;
            Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            headsetReceiver.b(context3, finderVideoRecycler.f125675t);
            boolean z17 = ((Number) ((o32.g) ((oh5.n) a20.K8).getValue()).p()).intValue() == 1;
            if (finderVideoRecycler.f125677v == null && z17) {
                int i18 = wd5.i.f391268b;
                HandlerThread handlerThreadA = wd5.f.a("FinderTPWorkThread", 0);
                finderVideoRecycler.f125677v = handlerThreadA;
                handlerThreadA.start();
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoRecycler", "[onInit] maxVideoCount=" + finderVideoRecycler.f125664f + " preInflateCount=" + finderVideoRecycler.f125665g + " waitForRelease=" + finderVideoRecycler.f125663e + " enableFinderTpWorkThreadReuse:" + z17, null);
        }
        if (finderVideoRecycler.f125671p.add(strValueOf)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoRecycler", "[register] activity=" + context.getClass().getSimpleName() + " key:" + strValueOf + " activityCount:" + finderVideoRecycler.f125672q + " isPreInflate=" + z16, null);
            finderVideoRecycler.f125672q = finderVideoRecycler.f125672q + 1;
            context.getLifecycle().a(new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler$make$1
                @androidx.lifecycle.l0(androidx.lifecycle.m.ON_DESTROY)
                public final void onDestroy() {
                    StringBuilder sb7 = new StringBuilder("onDestroy activityCount:");
                    FinderVideoRecycler finderVideoRecycler2 = finderVideoRecycler;
                    sb7.append(finderVideoRecycler2.f125672q);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoRecycler", sb7.toString(), null);
                    int i19 = finderVideoRecycler2.f125672q - 1;
                    finderVideoRecycler2.f125672q = i19;
                    AppCompatActivity appCompatActivity = context;
                    if (i19 == 0) {
                        finderVideoRecycler2.L3();
                    } else {
                        ph5.h0.z(finderVideoRecycler2.f125667i, new j90(appCompatActivity));
                        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
                        finderVideoRecycler2.B3(new k90(appCompatActivity, f0Var, finderVideoRecycler2));
                        xm2.o9 o9Var = finderVideoRecycler2.f125676u;
                        FinderThumbPlayerProxy finderThumbPlayerProxy = o9Var instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) o9Var : null;
                        if (finderThumbPlayerProxy != null && finderThumbPlayerProxy.getF118012z() == appCompatActivity.hashCode()) {
                            finderVideoRecycler2.f125676u = null;
                            com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoRecycler", "[removeByContext] simpleName=" + appCompatActivity.getClass().getSimpleName() + " remove recentFocusView.", null);
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoRecycler", "[removeByContext] simpleName=" + appCompatActivity.getClass().getSimpleName() + " context:" + appCompatActivity.hashCode() + " removeCount=" + f0Var.f292775d + " videoCount=" + finderVideoRecycler2.J3(null), null);
                    }
                    finderVideoRecycler2.f125671p.remove(strValueOf);
                    appCompatActivity.getLifecycle().c(this);
                }
            });
        }
        new IListener<VoipEvent>(this) { // from class: com.tencent.mm.plugin.finder.video.FinderVideoCore$onInitialize$voipCallEvent$1

            /* renamed from: e, reason: collision with root package name */
            public final /* synthetic */ j7 f122920e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this.f122919d);
                this.f122920e = this;
                this.__eventId = -797557590;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                VoipEvent event = (VoipEvent) iEvent;
                o.g(event, "event");
                if (!j1.a()) {
                    return false;
                }
                x00 x00Var = event.f52286g;
                int i19 = x00Var.f214525b;
                j7 j7Var = this.f122920e;
                if (i19 == 11) {
                    j7Var.f425005v = false;
                    m2.j("FinderVideoCore", j7Var.m0() + " onVoipStop opcode:" + x00Var.f214525b, null);
                    j7Var.L();
                    o9 o9VarF3 = ((FinderVideoRecycler) j7Var.f424994h).F3(this.f122919d);
                    if (o9VarF3 != null) {
                        ViewParent parentView = o9VarF3.getParentView();
                        FinderVideoLayout finderVideoLayout = parentView instanceof FinderVideoLayout ? (FinderVideoLayout) parentView : null;
                        o9VarF3.setMute(j7Var.r() || (finderVideoLayout != null && finderVideoLayout.isMute));
                    }
                } else if (i19 == 3 || i19 == 7) {
                    m2.j("FinderVideoCore", j7Var.m0() + " onVoipStart opcode:" + x00Var.f214525b, null);
                    j7Var.f425005v = true;
                }
                return true;
            }
        }.alive();
        this.f425005v = gp.b.E() || gp.b.F(null, false) || gp.b.H();
        alive();
        com.tencent.mm.sdk.platformtools.m2.j("FinderVideoCore", "finderSeekEventListener?.alive() " + hashCode(), null);
        final com.tencent.mm.app.b0 b0Var2 = com.tencent.mm.app.b0.f50648d;
        IListener<MemberStatusEvent> iListener = new IListener<MemberStatusEvent>(b0Var2) { // from class: com.tencent.mm.plugin.finder.video.FinderVideoCore$onInitialize$2
            {
                this.__eventId = -616994146;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                MemberStatusEvent event = (MemberStatusEvent) iEvent;
                o.g(event, "event");
                b0 b0Var3 = this.f122915d.f424997n;
                if (b0Var3 == null) {
                    return false;
                }
                b0Var3.f0("finderMember");
                return false;
            }
        };
        this.f424999p = iListener;
        iListener.alive();
        if (f7Var != null) {
            RecyclerView recyclerViewD = f7Var.d();
            DataBuffer dataList = f7Var.getData();
            androidx.lifecycle.c1 c1VarA2 = d05.z.f207384a.a(context).a(jz.class);
            kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
            jz jzVar2 = (jz) c1VarA2;
            h42.c cVarL32 = jzVar2.L3(i16);
            if (cVarL32 != null) {
                this.f424996m = new g42.i(cVarL32);
            }
            int integer = jzVar2.K3(i16).getInteger(5);
            if (f7Var.c()) {
                if (fragment != null) {
                    hVar = (dj2.h) d05.z.f207384a.b(fragment).a(dj2.h.class);
                    hVar.G3(dataList, integer, i16, jzVar2.L3(i16));
                } else {
                    hVar = (dj2.h) d05.z.f207384a.a(context).a(dj2.h.class);
                    hVar.G3(dataList, integer, i16, jzVar2.L3(i16));
                }
                this.f424995i = hVar;
            }
            x52.c2 c2Var = x52.c2.f420104a;
            if (((Number) ((o32.g) ((oh5.n) x52.c2.N).getValue()).p()).intValue() == 1) {
                yi2.b bVar = new yi2.b();
                h42.c cVarL33 = jzVar2.L3(i16);
                kotlin.jvm.internal.o.g(dataList, "dataList");
                if (cVarL33 != null) {
                    cVarL33.a(new yi2.a(bVar, dataList));
                }
            }
            if (f7Var.a()) {
                if (recyclerViewD != null) {
                    if (integer == 155) {
                        finderMultiFlowVideoAutoPlayManager = new FinderMultiFlowVideoAutoPlayManager((MMFragmentActivity) context, recyclerViewD, ia0Var, i16);
                    } else {
                        FinderVideoAutoPlayManager finderVideoAutoPlayManager = new FinderVideoAutoPlayManager((MMFragmentActivity) context, recyclerViewD, this.f424994h, f7Var.b(), o0(), this.f424993g);
                        finderVideoAutoPlayManager.f123010t = new g7(this, context);
                        finderMultiFlowVideoAutoPlayManager = finderVideoAutoPlayManager;
                    }
                    b0Var = finderMultiFlowVideoAutoPlayManager;
                }
                this.f424997n = b0Var;
                if (b0Var != null) {
                    b0Var.k();
                }
            }
        }
        k0((MMFragmentActivity) context, new t52.c() { // from class: com.tencent.mm.plugin.finder.video.FinderVideoCore$onInitialize$4

            /* renamed from: d, reason: collision with root package name */
            public boolean f122916d;

            @Override // t52.c
            public void onCreate(y var1) {
                o.g(var1, "var1");
            }

            @Override // t52.c
            public void onDestroy(y var1) {
                o.g(var1, "var1");
                x xVar = x.INSTANCE;
                j7 j7Var = this.f122917e;
                xVar.p(j7Var);
                j7Var.o0().B3();
                FinderVideoCore$finderSeekEventListener$1 finderVideoCore$finderSeekEventListener$1 = j7Var.A;
                if (finderVideoCore$finderSeekEventListener$1 != null) {
                    finderVideoCore$finderSeekEventListener$1.dead();
                }
                IListener iListener2 = j7Var.f424999p;
                if (iListener2 != null) {
                    iListener2.dead();
                }
                j7Var.f();
                m2.j("FinderVideoCore", "finderSeekEventListener?.dead() " + j7Var.hashCode(), null);
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
            @Override // t52.c
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void onPause(androidx.lifecycle.y r7) {
                /*
                    r6 = this;
                    java.lang.String r0 = "var1"
                    kotlin.jvm.internal.o.g(r7, r0)
                    androidx.appcompat.app.AppCompatActivity r7 = r2
                    r0 = r7
                    com.tencent.mm.ui.MMFragmentActivity r0 = (com.tencent.mm.ui.MMFragmentActivity) r0
                    xm2.j7 r1 = r6.f122917e
                    r1.getClass()
                    com.tencent.mm.plugin.finder.view.ek r2 = com.tencent.mm.plugin.finder.view.fk.E
                    boolean r2 = r2.a(r0)
                    r3 = 0
                    r4 = 0
                    r5 = 1
                    if (r2 != 0) goto L5a
                    com.tencent.mm.plugin.finder.view.x2 r2 = com.tencent.mm.plugin.finder.view.y2.f125356a
                    boolean r0 = r2.a(r0)
                    if (r0 != 0) goto L5a
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r2 = "isHalfScreenLandingPageShowing:"
                    r0.<init>(r2)
                    boolean r2 = rs3.i.f349220b
                    r0.append(r2)
                    java.lang.String r0 = r0.toString()
                    java.lang.String r2 = "AdHalfScreenLandingPageState"
                    com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r3)
                    boolean r0 = rs3.i.f349220b
                    if (r0 != 0) goto L5a
                    boolean r0 = cp.a.f204708b
                    if (r0 != 0) goto L5a
                    boolean r0 = cp.a.f204707a
                    if (r0 != 0) goto L5a
                    boolean r0 = cp.a.f204709c
                    if (r0 != 0) goto L5a
                    java.lang.Class<pp2.f5> r0 = pp2.f5.class
                    bv4.m r0 = bv4.n0.c(r0)
                    pp2.f5 r0 = (pp2.f5) r0
                    dz0.w6 r0 = (dz0.w6) r0
                    boolean r0 = r0.Re()
                    if (r0 == 0) goto L58
                    goto L5a
                L58:
                    r0 = r4
                    goto L5b
                L5a:
                    r0 = r5
                L5b:
                    if (r0 == 0) goto L7a
                    java.lang.StringBuilder r7 = new java.lang.StringBuilder
                    r7.<init>()
                    java.lang.String r0 = r1.m0()
                    r7.append(r0)
                    java.lang.String r0 = " onPause return for isBlockOnPauseAction true"
                    r7.append(r0)
                    java.lang.String r7 = r7.toString()
                    java.lang.String r0 = "FinderVideoCore"
                    com.tencent.mm.sdk.platformtools.m2.j(r0, r7, r3)
                    r6.f122916d = r5
                    return
                L7a:
                    r6.f122916d = r4
                    com.tencent.mm.plugin.finder.viewmodel.component.ia0 r0 = r1.f424994h
                    com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler r0 = (com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler) r0
                    r0.P3(r7)
                    tf2.v r0 = r1.o0()
                    java.util.HashMap r2 = r0.f364236d
                    java.util.Set r2 = r2.entrySet()
                    java.util.Iterator r2 = r2.iterator()
                L91:
                    boolean r5 = r2.hasNext()
                    if (r5 == 0) goto Laf
                    java.lang.Object r5 = r2.next()
                    java.util.Map$Entry r5 = (java.util.Map.Entry) r5
                    java.lang.Object r5 = r5.getKey()
                    android.view.View r5 = (android.view.View) r5
                    com.tencent.mm.plugin.finder.view.image.FinderImageBanner r5 = r0.D3(r5)
                    if (r5 == 0) goto L91
                    java.util.LinkedList r5 = r5.viewInfos
                    r5.clear()
                    goto L91
                Laf:
                    tf2.v r0 = r1.o0()
                    r0.F3()
                    java.lang.String r0 = "null cannot be cast to non-null type android.app.Activity"
                    kotlin.jvm.internal.o.e(r7, r0)
                    d05.z r0 = d05.z.f207384a
                    d05.v r7 = r0.a(r7)
                    java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.pg> r0 = com.tencent.mm.plugin.finder.viewmodel.component.pg.class
                    androidx.lifecycle.c1 r7 = r7.a(r0)
                    com.tencent.mm.plugin.finder.viewmodel.component.pg r7 = (com.tencent.mm.plugin.finder.viewmodel.component.pg) r7
                    boolean r7 = r7.f127401p
                    if (r7 == 0) goto Lce
                    goto Ld7
                Lce:
                    com.tencent.mm.plugin.finder.viewmodel.component.pg.f127391z = r4
                    java.lang.String r7 = "resumeFromClickFloatBallAndBack:false"
                    java.lang.String r0 = "SimpleUIComponent"
                    com.tencent.mm.sdk.platformtools.m2.j(r0, r7, r3)
                Ld7:
                    com.tencent.mm.sdk.event.IListener r7 = r1.f425008y
                    if (r7 == 0) goto Ldf
                    r7.dead()
                    return
                Ldf:
                    java.lang.String r7 = "screenShotEvent"
                    kotlin.jvm.internal.o.o(r7)
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.video.FinderVideoCore$onInitialize$4.onPause(androidx.lifecycle.y):void");
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
            @Override // t52.c
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void onResume(androidx.lifecycle.y r6) {
                /*
                    r5 = this;
                    java.lang.String r0 = "var1"
                    kotlin.jvm.internal.o.g(r6, r0)
                    androidx.appcompat.app.AppCompatActivity r6 = r2
                    r0 = r6
                    com.tencent.mm.ui.MMFragmentActivity r0 = (com.tencent.mm.ui.MMFragmentActivity) r0
                    xm2.j7 r1 = r5.f122917e
                    r1.getClass()
                    boolean r2 = r0 instanceof com.tencent.mm.plugin.finder.ui.slideprofile.FinderHomeSlideProfileUI
                    r3 = 0
                    if (r2 == 0) goto L17
                    com.tencent.mm.plugin.finder.ui.slideprofile.FinderHomeSlideProfileUI r0 = (com.tencent.mm.plugin.finder.ui.slideprofile.FinderHomeSlideProfileUI) r0
                    goto L18
                L17:
                    r0 = r3
                L18:
                    r2 = 0
                    if (r0 == 0) goto L26
                    int r0 = r0.f122082s
                    r4 = 1
                    if (r0 != r4) goto L22
                    r0 = r4
                    goto L23
                L22:
                    r0 = r2
                L23:
                    if (r0 != r4) goto L26
                    goto L27
                L26:
                    r4 = r2
                L27:
                    if (r4 == 0) goto L2a
                    return
                L2a:
                    boolean r0 = r1.f425006w
                    if (r0 == 0) goto L44
                    r1.l0()
                    r1.L()
                    r5.f122916d = r2
                    com.tencent.mm.plugin.finder.viewmodel.component.ia0 r0 = r1.f424994h
                    com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler r0 = (com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler) r0
                    r0.S3(r6)
                    tf2.v r6 = r1.o0()
                    r6.G3()
                L44:
                    com.tencent.mm.sdk.event.IListener r6 = r1.f425008y
                    java.lang.String r0 = "screenShotEvent"
                    if (r6 == 0) goto L59
                    r6.dead()
                    com.tencent.mm.sdk.event.IListener r6 = r1.f425008y
                    if (r6 == 0) goto L55
                    r6.alive()
                    return
                L55:
                    kotlin.jvm.internal.o.o(r0)
                    throw r3
                L59:
                    kotlin.jvm.internal.o.o(r0)
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.video.FinderVideoCore$onInitialize$4.onResume(androidx.lifecycle.y):void");
            }

            @Override // t52.c
            public void onStart(y var1) {
                o.g(var1, "var1");
            }

            @Override // t52.c
            public void onStop(y var1) {
                o.g(var1, "var1");
                boolean z18 = this.f122916d;
                j7 j7Var = this.f122917e;
                if (z18) {
                    m2.j("FinderVideoCore", j7Var.m0() + " onStop hasBlockPauseAction true, pause focus video again", null);
                    ((FinderVideoRecycler) j7Var.f424994h).P3(context);
                    j7Var.o0().F3();
                }
                j7Var.f();
            }
        });
    }

    @Override // xm2.k9
    public void t(long j16) {
        this.B = j16;
    }

    @Override // xm2.k9
    public ia0 v() {
        return this.f424994h;
    }

    @Override // xm2.k9
    public g42.i x() {
        return this.f424996m;
    }

    public /* synthetic */ j7(int i16, int i17, kotlin.jvm.internal.i iVar) {
        this((i17 & 1) != 0 ? -1 : i16);
    }
}
