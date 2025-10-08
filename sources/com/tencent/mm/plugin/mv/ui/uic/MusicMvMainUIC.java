package com.tencent.mm.plugin.mv.ui.uic;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderCommentReportEvent;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.v40;
import com.tencent.mm.plugin.thumbplayer.view.MultiMediaEffectVideoLayout;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.layoutmanager.Flip3DLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import dl.ik;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Objects;
import nt0.kc;
import wq4.al2;
import wq4.i72;
import wq4.lh4;
import wq4.rh4;
import wq4.tg4;
import wq4.u06;
import wq4.vh4;
import wq4.xj6;
import wq4.yq4;

/* loaded from: classes9.dex */
public final class MusicMvMainUIC extends UIComponent {

    /* renamed from: J, reason: collision with root package name */
    public static final Object f142158J = new Object();
    public int A;
    public final j2 B;
    public final m2 C;
    public final IListener D;
    public final com.tencent.mm.modelbase.u0 E;
    public boolean F;
    public boolean G;
    public final im2.u0 H;
    public final MusicMvMainUIC$finderCommentEventListener$1 I;

    /* renamed from: d, reason: collision with root package name */
    public final String f142159d;

    /* renamed from: e, reason: collision with root package name */
    public final String f142160e;

    /* renamed from: f, reason: collision with root package name */
    public WxRecyclerView f142161f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f142162g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f142163h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f142164i;

    /* renamed from: m, reason: collision with root package name */
    public final com.tencent.mm.plugin.music.player.base.k f142165m;

    /* renamed from: n, reason: collision with root package name */
    public final com.tencent.mm.plugin.mv.ui.view.i f142166n;

    /* renamed from: o, reason: collision with root package name */
    public int f142167o;

    /* renamed from: p, reason: collision with root package name */
    public d74.c f142168p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f142169q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f142170r;

    /* renamed from: s, reason: collision with root package name */
    public final Flip3DLayoutManager f142171s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f142172t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f142173u;

    /* renamed from: v, reason: collision with root package name */
    public volatile xa3.l0 f142174v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f142175w;

    /* renamed from: x, reason: collision with root package name */
    public int f142176x;

    /* renamed from: y, reason: collision with root package name */
    public long f142177y;

    /* renamed from: z, reason: collision with root package name */
    public float f142178z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.tencent.mm.plugin.mv.ui.uic.MusicMvMainUIC$finderCommentEventListener$1] */
    public MusicMvMainUIC(final AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f142159d = "MicroMsg.Mv.MusicMvMainUIC";
        this.f142160e = "MicroMsg.Mv.GetLyric";
        this.f142162g = new ArrayList();
        this.f142163h = new ArrayList();
        this.f142164i = oh5.h.a(new t1(this, activity));
        this.f142165m = new t2(this);
        this.f142166n = new com.tencent.mm.plugin.mv.ui.view.i();
        this.f142167o = -1;
        this.f142171s = new Flip3DLayoutManager(activity, 0, false);
        this.f142177y = -1L;
        this.f142178z = -1.0f;
        this.A = -1;
        this.B = new j2(this);
        this.C = new m2(this);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.D = new IListener<MusicPlayerEvent>(b0Var) { // from class: com.tencent.mm.plugin.mv.ui.uic.MusicMvMainUIC$musicListener$1
            {
                this.__eventId = -1155728636;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                MusicPlayerEvent event = (MusicPlayerEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                AppCompatActivity activity2 = activity;
                kotlin.jvm.internal.o.g(activity2, "activity");
                n0 n0Var = (n0) d05.z.f207384a.a(activity2).a(n0.class);
                ik ikVar = event.f51857g;
                if (!n0Var.E3(ikVar.f213156b) || ikVar.f213155a != 0) {
                    return false;
                }
                MusicMvMainUIC musicMvMainUIC = this;
                db3.e eVar = (db3.e) ph5.n0.X(musicMvMainUIC.f142162g);
                if (eVar != null) {
                    musicMvMainUIC.O3(eVar.f209781d);
                }
                musicMvMainUIC.P3();
                return false;
            }
        };
        this.E = new r2(activity, this);
        this.H = new a2(this, activity);
        this.I = new IListener<FinderCommentReportEvent>(b0Var) { // from class: com.tencent.mm.plugin.mv.ui.uic.MusicMvMainUIC$finderCommentEventListener$1
            {
                this.__eventId = 1857469149;
            }

            /* JADX WARN: Removed duplicated region for block: B:50:0x0161  */
            /* JADX WARN: Removed duplicated region for block: B:57:0x0172 A[PHI: r1
  0x0172: PHI (r1v49 com.tencent.mm.protocal.protobuf.FinderObject) = (r1v40 com.tencent.mm.protocal.protobuf.FinderObject), (r1v50 com.tencent.mm.protocal.protobuf.FinderObject) binds: [B:56:0x0170, B:49:0x015f] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:64:0x0183  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r17) {
                /*
                    Method dump skipped, instructions count: 420
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.uic.MusicMvMainUIC$finderCommentEventListener$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final xa3.u B3(com.tencent.mm.plugin.mv.ui.uic.MusicMvMainUIC r14, long r15, java.lang.String r17) {
        /*
            r0 = r14
            java.util.ArrayList r1 = r0.f142162g
            java.util.Iterator r1 = r1.iterator()
            r2 = 0
            r3 = r2
        L9:
            boolean r4 = r1.hasNext()
            r5 = 0
            if (r4 == 0) goto L9f
            java.lang.Object r4 = r1.next()
            int r6 = r3 + 1
            if (r3 < 0) goto L9b
            db3.e r4 = (db3.e) r4
            xa3.u r7 = r4.f209781d
            java.lang.String r8 = "musicMv"
            kotlin.jvm.internal.o.g(r7, r8)
            com.tencent.mm.protocal.protobuf.FinderObject r8 = r7.f421980q
            r9 = 1
            r10 = 0
            if (r8 == 0) goto L3a
            long r12 = r8.getId()
            int r12 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r12 == 0) goto L33
            r12 = r9
            goto L34
        L33:
            r12 = r2
        L34:
            if (r12 == 0) goto L37
            goto L38
        L37:
            r8 = r5
        L38:
            if (r8 != 0) goto L4c
        L3a:
            com.tencent.mm.protocal.protobuf.FinderObject r8 = r7.f421983t
            if (r8 == 0) goto L4b
            long r12 = r8.getId()
            int r7 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r7 == 0) goto L47
            goto L48
        L47:
            r9 = r2
        L48:
            if (r9 == 0) goto L4b
            goto L4c
        L4b:
            r8 = r5
        L4c:
            if (r8 == 0) goto L96
            long r9 = r8.getId()
            int r7 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r7 != 0) goto L96
            java.lang.String r7 = r8.getObjectNonceId()
            r8 = r17
            boolean r7 = kotlin.jvm.internal.o.b(r7, r8)
            if (r7 == 0) goto L98
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "getMusicMv exist index:"
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = r0.f142159d
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r5)
            java.lang.Class<z80.e> r1 = z80.e.class
            bv4.m r1 = bv4.n0.c(r1)
            z80.e r1 = (z80.e) r1
            android.app.Activity r0 = r14.getContext()
            y80.e r1 = (y80.e) r1
            r2 = 7
            java.lang.Class<wq4.vh4> r3 = wq4.vh4.class
            com.tencent.mm.protobuf.f r0 = r1.ya(r0, r2, r3)
            wq4.vh4 r0 = (wq4.vh4) r0
            if (r0 != 0) goto L8f
            goto L93
        L8f:
            r1 = 11
            r0.f412524d = r1
        L93:
            xa3.u r5 = r4.f209781d
            goto L9f
        L96:
            r8 = r17
        L98:
            r3 = r6
            goto L9
        L9b:
            ph5.c0.p()
            throw r5
        L9f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.uic.MusicMvMainUIC.B3(com.tencent.mm.plugin.mv.ui.uic.MusicMvMainUIC, long, java.lang.String):xa3.u");
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0180  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void C3(com.tencent.mm.plugin.mv.ui.uic.MusicMvMainUIC r21, wq4.wz0 r22, int r23) {
        /*
            Method dump skipped, instructions count: 504
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.uic.MusicMvMainUIC.C3(com.tencent.mm.plugin.mv.ui.uic.MusicMvMainUIC, wq4.wz0, int):void");
    }

    public static final void D3(MusicMvMainUIC musicMvMainUIC, int i16) {
        boolean z16;
        d74.c cVar;
        Long l16;
        if (i16 < 0) {
            com.tencent.mm.sdk.platformtools.m2.e(musicMvMainUIC.f142159d, "refreshVideo position error:" + i16, null);
            return;
        }
        if (((db3.e) musicMvMainUIC.f142162g.get(i16)).f209781d.f421970g.size() == 0 && ((db3.e) musicMvMainUIC.f142162g.get(i16)).f209781d.f421971h.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(musicMvMainUIC.f142159d, "refreshVideo " + i16 + " trackDataList empty", null);
            return;
        }
        if (!xa3.u.A.e(((db3.e) musicMvMainUIC.f142162g.get(i16)).f209781d) && (((db3.e) musicMvMainUIC.f142162g.get(i16)).f209781d.f421964a == null || ((l16 = ((db3.e) musicMvMainUIC.f142162g.get(i16)).f209781d.f421964a) != null && l16.longValue() == 0))) {
            com.tencent.mm.sdk.platformtools.m2.j(musicMvMainUIC.f142159d, "no mv", null);
            return;
        }
        vh4 vh4Var = (vh4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(musicMvMainUIC.getContext(), 7, vh4.class);
        if (vh4Var != null) {
            vh4Var.f412530m = 2;
        }
        vh4 vh4Var2 = (vh4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(musicMvMainUIC.getActivity(), 7, vh4.class);
        if (vh4Var2 != null) {
            vh4Var2.f412531n = 2;
        }
        com.tencent.mm.sdk.platformtools.m2.j(musicMvMainUIC.f142159d, "refreshVideo, position:" + i16 + ", lastPos:" + musicMvMainUIC.f142167o, null);
        musicMvMainUIC.E3();
        String str = musicMvMainUIC.f142159d;
        StringBuilder sb6 = new StringBuilder("refreshVideo, videoLayout.parent:");
        Object obj = musicMvMainUIC.f142168p;
        View view = obj instanceof View ? (View) obj : null;
        sb6.append(view != null ? view.getParent() : null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        int i17 = musicMvMainUIC.f142167o;
        if (i17 == i16 || i17 < 0) {
            z16 = false;
        } else {
            if (musicMvMainUIC.f142174v != null && (cVar = musicMvMainUIC.f142168p) != null) {
                cVar.getCurrentPositionMs();
            }
            z16 = !ca3.t.g().a().i();
            Object obj2 = musicMvMainUIC.f142168p;
            View view2 = obj2 instanceof View ? (View) obj2 : null;
            Objects.toString(view2 != null ? view2.getParent() : null);
            d74.c cVar2 = musicMvMainUIC.f142168p;
            if (cVar2 != null) {
                ((MultiMediaEffectVideoLayout) cVar2).a();
            }
            Object obj3 = musicMvMainUIC.f142168p;
            View view3 = obj3 instanceof View ? (View) obj3 : null;
            ViewGroup viewGroup = (ViewGroup) (view3 != null ? view3.getParent() : null);
            if (viewGroup != null) {
                Object obj4 = musicMvMainUIC.f142168p;
                kotlin.jvm.internal.o.e(obj4, "null cannot be cast to non-null type android.view.View");
                viewGroup.removeView((View) obj4);
            }
        }
        WxRecyclerView wxRecyclerView = musicMvMainUIC.f142161f;
        androidx.recyclerview.widget.h3 h3VarO0 = wxRecyclerView != null ? wxRecyclerView.o0(i16) : null;
        if (h3VarO0 != null) {
            FrameLayout frameLayout = (FrameLayout) h3VarO0.itemView.findViewById(R.id.oy7);
            Object obj5 = musicMvMainUIC.f142168p;
            View view4 = obj5 instanceof View ? (View) obj5 : null;
            if ((view4 != null ? view4.getParent() : null) == null) {
                Object obj6 = musicMvMainUIC.f142168p;
                View view5 = obj6 instanceof View ? (View) obj6 : null;
                if (view5 != null) {
                    view5.setId(R.id.k0o);
                }
                com.tencent.mm.sdk.platformtools.m2.j(musicMvMainUIC.f142159d, "refreshVideo add videoLayout to current videoContainer", null);
                Object obj7 = musicMvMainUIC.f142168p;
                kotlin.jvm.internal.o.e(obj7, "null cannot be cast to non-null type android.view.View");
                frameLayout.addView((View) obj7);
                Object obj8 = musicMvMainUIC.f142168p;
                View view6 = obj8 instanceof View ? (View) obj8 : null;
                if (view6 != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Float.valueOf(0.0f));
                    Collections.reverse(arrayList);
                    View view7 = view6;
                    ie0.a.d(view7, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvMainUIC", "refreshVideo", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view6.setAlpha(((Float) arrayList.get(0)).floatValue());
                    ie0.a.f(view7, "com/tencent/mm/plugin/mv/ui/uic/MusicMvMainUIC", "refreshVideo", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                }
            }
            if (musicMvMainUIC.f142167o >= 0) {
                xa3.j0 j0Var = xa3.j0.f421921a;
                AppCompatActivity activity = musicMvMainUIC.getActivity();
                xa3.u uVar = ((db3.e) musicMvMainUIC.f142162g.get(musicMvMainUIC.f142167o)).f209781d;
                d74.c cVar3 = musicMvMainUIC.f142168p;
                j0Var.l(activity, uVar, cVar3 != null ? cVar3.getReportInfo() : null);
            }
            com.tencent.mm.sdk.platformtools.m2.j(musicMvMainUIC.f142159d, "refreshVideo current music position:" + ca3.t.g().a().a(), null);
            xa3.u uVar2 = ((db3.e) musicMvMainUIC.f142162g.get(i16)).f209781d;
            d74.c cVar4 = musicMvMainUIC.f142168p;
            if (cVar4 != null) {
                cVar4.setMediaList(uVar2.a());
            }
            d74.c cVar5 = musicMvMainUIC.f142168p;
            if (cVar5 != null) {
                cVar5.setFirstFrameRenderCallback(new v2(musicMvMainUIC));
            }
            d74.c cVar6 = musicMvMainUIC.f142168p;
            if (cVar6 != null) {
                cVar6.setPlayStatusChangeListener(new w2(uVar2));
            }
            d74.c cVar7 = musicMvMainUIC.f142168p;
            if (cVar7 != null) {
                ((MultiMediaEffectVideoLayout) cVar7).f();
            }
            ca3.t.g().a().a();
            d74.c cVar8 = musicMvMainUIC.f142168p;
            if (cVar8 != null) {
                cVar8.setPauseOnVideoPlay(z16);
            }
            Object obj9 = musicMvMainUIC.f142168p;
            View view8 = obj9 instanceof View ? (View) obj9 : null;
            if (view8 == null) {
                return;
            }
            view8.setKeepScreenOn(true);
        }
    }

    public final void E3() {
        if (this.f142168p == null) {
            oa0.t tVar = (oa0.t) bv4.n0.c(oa0.t.class);
            AppCompatActivity context = getActivity();
            ((na0.c0) tVar).getClass();
            kotlin.jvm.internal.o.g(context, "context");
            MultiMediaEffectVideoLayout multiMediaEffectVideoLayout = new MultiMediaEffectVideoLayout(context);
            this.f142168p = multiMediaEffectVideoLayout;
            multiMediaEffectVideoLayout.setMvMusicProxy(new u1());
            Object obj = this.f142168p;
            View view = obj instanceof View ? (View) obj : null;
            if (view != null) {
                view.setId(R.id.k0o);
            }
        }
        d74.c cVar = this.f142168p;
        if (cVar == null) {
            return;
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        cVar.setMediaChangeListener(((e1) d05.z.f207384a.a(activity).a(e1.class)).f142295h);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x029e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int F3(wq4.i72 r14, com.tencent.mm.pluginsdk.model.app.t4 r15) {
        /*
            Method dump skipped, instructions count: 840
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.uic.MusicMvMainUIC.F3(wq4.i72, com.tencent.mm.pluginsdk.model.app.t4):int");
    }

    public final WxRecyclerAdapter G3() {
        return (WxRecyclerAdapter) ((oh5.n) this.f142164i).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void I3(long r11, java.lang.String r13, xa3.u r14) {
        /*
            r10 = this;
            java.lang.String r0 = "mvNonceId"
            kotlin.jvm.internal.o.g(r13, r0)
            java.lang.String r0 = "musicMv"
            kotlin.jvm.internal.o.g(r14, r0)
            java.lang.String r0 = r10.f142159d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "getMvDetailInfo mvObjectId:"
            r1.<init>(r2)
            r1.append(r11)
            java.lang.String r2 = " mvNonceId:"
            r1.append(r2)
            r1.append(r13)
            java.lang.String r2 = " localId:"
            r1.append(r2)
            java.lang.Long r2 = r14.f421964a
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            xa3.y r0 = xa3.y.f422004a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "tryGetCacheFinderFeedDetail, feedId:"
            r1.<init>(r3)
            r1.append(r11)
            java.lang.String r3 = ", nonceId:"
            r1.append(r3)
            r1.append(r13)
            java.lang.String r1 = r1.toString()
            java.lang.String r3 = "MicroMsg.Mv.MusicMvCgiRetCache"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r2)
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r4 = android.os.SystemClock.elapsedRealtime()
            java.util.HashMap r1 = xa3.y.f422005b
            xa3.f r6 = new xa3.f
            r6.<init>(r11, r13)
            java.lang.Object r1 = r1.get(r6)
            xa3.e r1 = (xa3.e) r1
            if (r1 == 0) goto L85
            long r6 = r1.f421887b
            long r6 = r4 - r6
            r8 = 180000(0x2bf20, double:8.8932E-319)
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 > 0) goto L79
            java.lang.String r0 = "tryGetCacheFinderFeedDetail success from cache"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
            wq4.wz0 r0 = r1.f421886a
            goto L83
        L79:
            java.lang.String r1 = "tryGetCacheFinderFeedDetail failed timeout"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r2)
            r0.a(r4)
            r0 = r2
        L83:
            if (r0 != 0) goto L8c
        L85:
            java.lang.String r0 = "tryGetCacheFinderFeedDetail not found"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
            r0 = r2
        L8c:
            if (r0 == 0) goto La2
            java.lang.String r1 = r10.f142159d
            java.lang.String r3 = "getMvDetailInfo hit cache"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r3, r2)
            rd5.u0 r1 = rd5.t0.f344539d
            com.tencent.mm.plugin.mv.ui.uic.b2 r2 = new com.tencent.mm.plugin.mv.ui.uic.b2
            r2.<init>(r10, r0, r14)
            rd5.t0 r1 = (rd5.t0) r1
            de5.c r2 = r1.B(r2)
        La2:
            if (r2 != 0) goto Lbf
            com.tencent.mm.modelbase.s1 r0 = rg0.j1.d()
            za3.m r7 = new za3.m
            int r5 = r14.hashCode()
            androidx.appcompat.app.AppCompatActivity r14 = r10.getActivity()
            int r6 = r14.hashCode()
            r1 = r7
            r2 = r11
            r4 = r13
            r1.<init>(r2, r4, r5, r6)
            r0.g(r7)
        Lbf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.uic.MusicMvMainUIC.I3(long, java.lang.String, xa3.u):void");
    }

    public final void J3() {
        boolean z16 = this.F;
        String str = this.f142159d;
        if (!z16 || !this.G) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "con is not satisfy, don't do getUniInfo", null);
            return;
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(n0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        n0 n0Var = (n0) c1VarA;
        if (!(n0Var.A.length() == 0)) {
            if (!(n0Var.B.length() == 0)) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "getUniInfo", null);
                rg0.j1.d().g(new za3.e(n0Var.A, n0Var.B, getActivity().hashCode()));
                return;
            }
        }
        G3().notifyItemChanged(0, "NotPermittedSong");
        com.tencent.mm.sdk.platformtools.m2.e(str, "NotPermittedSong", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K3(wq4.xg4 r24) {
        /*
            Method dump skipped, instructions count: 604
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.uic.MusicMvMainUIC.K3(wq4.xg4):void");
    }

    public final void L3(int i16) {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(n0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        n0 n0Var = (n0) c1VarA;
        db3.e eVar = (db3.e) ph5.n0.Y(this.f142162g, this.f142167o);
        if (eVar != null) {
            xa3.j0.f421921a.e(getContext(), n0Var.f142495i, eVar.f209781d);
        }
        M3(n0Var);
    }

    public final void M3(n0 n0Var) {
        db3.e eVar;
        String strE;
        String sessionBuffer;
        FinderObjectDesc objectDesc;
        xa3.l0 l0Var = this.f142174v;
        if (l0Var == null || (eVar = (db3.e) ph5.n0.Y(this.f142162g, this.f142167o)) == null) {
            return;
        }
        Activity context = getContext();
        i72 songInfo = n0Var.f142495i;
        xa3.u musicMv = eVar.f209781d;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(songInfo, "songInfo");
        kotlin.jvm.internal.o.g(musicMv, "musicMv");
        u06 u06Var = new u06();
        Long l16 = musicMv.f421966c;
        u06Var.set(0, Long.valueOf(l16 != null ? l16.longValue() : 0L));
        u06Var.set(4, musicMv.f421967d);
        u06Var.set(2, new xj6());
        u06Var.set(3, new yq4());
        FinderObject finderObject = musicMv.f421980q;
        u06Var.set(13, Integer.valueOf((finderObject == null || (objectDesc = finderObject.getObjectDesc()) == null) ? 0 : objectDesc.getMediaType()));
        FinderObject finderObject2 = musicMv.f421980q;
        String str = "";
        if ((finderObject2 == null || (strE = finderObject2.getUsername()) == null) && (strE = np2.c.e(context)) == null) {
            strE = "";
        }
        u06Var.set(5, strE);
        long j16 = l0Var.f421932b;
        u06Var.set(6, Long.valueOf(j16));
        FinderObject finderObject3 = musicMv.f421980q;
        if (finderObject3 != null && (sessionBuffer = finderObject3.getSessionBuffer()) != null) {
            str = sessionBuffer;
        }
        u06Var.set(8, str);
        u06Var.set(16, Long.valueOf(j16));
        long jC = kc.c();
        xj6 xj6Var = (xj6) u06Var.getCustom(2);
        if (xj6Var != null) {
            xj6Var.set(0, Integer.valueOf(songInfo.getInteger(14)));
            long j17 = jC - j16;
            xj6Var.set(1, Integer.valueOf((int) (j17 / 1000)));
            xj6Var.set(2, Long.valueOf(j17));
            xj6Var.set(3, Long.valueOf(musicMv.f421986w));
            xj6Var.set(4, Long.valueOf(musicMv.f421986w));
            xj6Var.set(5, Long.valueOf(xj6Var.getLong(2)));
            xj6Var.set(6, Long.valueOf(j16));
            xj6Var.set(7, Long.valueOf(jC));
            xj6Var.set(9, Long.valueOf(musicMv.f421987x));
        }
        yq4 yq4Var = (yq4) u06Var.getCustom(3);
        if (yq4Var != null) {
            yq4Var.set(1, Integer.valueOf(l0Var.f421934d));
            xj6 xj6Var2 = (xj6) u06Var.getCustom(2);
            yq4Var.set(2, Integer.valueOf(xj6Var2 != null ? xj6Var2.getInteger(1) : 0));
            yq4Var.set(14, Integer.valueOf(l0Var.f421933c));
            yq4Var.set(3, Integer.valueOf(l0Var.f421935e));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MvReportLogic", "print stats: " + u06Var + " index:" + l0Var.f421931a, null);
        vh4 vh4Var = (vh4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(context, 7, vh4.class);
        al2 al2Var = new al2();
        if (vh4Var != null) {
            al2Var.set(1, vh4Var.f412525e);
            al2Var.set(5, 91);
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(u06Var);
        fk2.k4.f230413a.b(linkedList, al2Var, 0);
    }

    public final void N3(int i16) {
        com.tencent.mm.plugin.mv.ui.view.i iVar = this.f142166n;
        if (i16 == iVar.f143051m) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f142159d, "scrollMvToPosition:" + i16 + ", snapPosition:" + iVar.f143051m + ", dataList.size:" + this.f142162g.size(), null);
        this.f142171s.f200258w = true;
        if (i16 > iVar.f143051m) {
            WxRecyclerView wxRecyclerView = this.f142161f;
            if (wxRecyclerView != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i16 - 1));
                Collections.reverse(arrayList);
                ie0.a.d(wxRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvMainUIC", "scrollMvToPosition", "(I)V", "Undefined", "scrollToPosition", "(I)V");
                wxRecyclerView.Z0(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(wxRecyclerView, "com/tencent/mm/plugin/mv/ui/uic/MusicMvMainUIC", "scrollMvToPosition", "(I)V", "Undefined", "scrollToPosition", "(I)V");
            }
        } else {
            WxRecyclerView wxRecyclerView2 = this.f142161f;
            if (wxRecyclerView2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(i16 + 1));
                Collections.reverse(arrayList2);
                ie0.a.d(wxRecyclerView2, arrayList2.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvMainUIC", "scrollMvToPosition", "(I)V", "Undefined", "scrollToPosition", "(I)V");
                wxRecyclerView2.Z0(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(wxRecyclerView2, "com/tencent/mm/plugin/mv/ui/uic/MusicMvMainUIC", "scrollMvToPosition", "(I)V", "Undefined", "scrollToPosition", "(I)V");
            }
        }
        WxRecyclerView wxRecyclerView3 = this.f142161f;
        if (wxRecyclerView3 != null) {
            wxRecyclerView3.post(new y2(this, i16));
        }
    }

    public final void O3(xa3.u musicMv) {
        kotlin.jvm.internal.o.g(musicMv, "musicMv");
        int duration = ca3.t.g().a().getDuration();
        IListener iListener = this.D;
        String str = this.f142159d;
        if (duration == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "wait song start", null);
            iListener.alive();
            return;
        }
        iListener.dead();
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        i72 i72Var = ((n0) d05.z.f207384a.a(activity).a(n0.class)).f142495i;
        i72Var.set(14, Integer.valueOf(duration));
        com.tencent.mm.sdk.platformtools.m2.j(str, "syncBeatTrack songId:" + i72Var.getString(5) + " songName:" + i72Var.getString(0) + " singer:" + i72Var.getString(1) + " musicTotalDuration:" + duration, null);
        rg0.j1.d().g(new za3.j(i72Var, duration, musicMv.hashCode(), getActivity().hashCode()));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x01bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void P3() {
        /*
            Method dump skipped, instructions count: 694
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.uic.MusicMvMainUIC.P3():void");
    }

    public final void Q3(int i16) {
        xa3.u uVar;
        y50.h0 h0Var = (y50.h0) bv4.n0.c(y50.h0.class);
        Intent intent = getActivity().getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        ((x50.c0) h0Var).getClass();
        da3.q0.f(extras);
        db3.e eVar = (db3.e) ph5.n0.Y(this.f142162g, i16);
        if (eVar == null || (uVar = eVar.f209781d) == null) {
            return;
        }
        y50.h0 h0Var2 = (y50.h0) bv4.n0.c(y50.h0.class);
        rh4 rh4Var = new rh4();
        if (!uVar.f421989z) {
            Long l16 = uVar.f421966c;
            rh4Var.set(0, ah0.v.t(l16 != null ? l16.longValue() : 0L));
            rh4Var.set(1, uVar.f421967d);
            rh4Var.set(2, uVar.f421968e);
            rh4Var.set(3, uVar.f421969f);
        }
        ((x50.c0) h0Var2).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GlobalMusicFloatBallManager", "updateMusicMvInfo objectId: %s, nonceId: %s", rh4Var.getString(0), rh4Var.getString(1));
        if (da3.q0.f209500b) {
            da3.b1.f209429a.getClass();
            da3.e1 e1Var = da3.b1.f209430b;
            rh4 rh4Var2 = e1Var.f209444s;
            if (rh4Var2 != null) {
                rh4Var2.set(0, rh4Var.getString(0));
                rh4Var2.set(1, rh4Var.getString(1));
                rh4Var2.set(2, rh4Var.getString(2));
                rh4Var2.set(3, rh4Var.getString(3));
            }
            Bundle bundle = e1Var.f209442q;
            if (bundle != null) {
                String string = rh4Var.getString(0);
                if (string == null) {
                    string = "";
                }
                bundle.putString("key_mv_feed_id", string);
                String string2 = rh4Var.getString(1);
                if (string2 == null) {
                    string2 = "";
                }
                bundle.putString("key_mv_nonce_id", string2);
                String string3 = rh4Var.getString(2);
                if (string3 == null) {
                    string3 = "";
                }
                bundle.putString("key_mv_cover_url", string3);
                String string4 = rh4Var.getString(3);
                bundle.putString("key_mv_poster", string4 != null ? string4 : "");
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        com.tencent.mm.modelbase.u0 u0Var = this.E;
        s1VarD.a(6860, u0Var);
        rg0.j1.d().a(3763, u0Var);
        rg0.j1.d().a(5292, u0Var);
        rg0.j1.d().a(5904, u0Var);
        rg0.j1.d().a(5286, u0Var);
        rg0.j1.d().a(3627, u0Var);
        rg0.j1.d().a(6448, u0Var);
        rg0.j1.d().a(6473, u0Var);
        rg0.j1.d().a(8967, u0Var);
        rg0.j1.d().a(8167, u0Var);
        rg0.j1.d().a(8141, u0Var);
        rg0.j1.d().a(5950, u0Var);
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
        im2.e0.f270956a.a(this.H);
        alive();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02d9  */
    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreateAfter(android.os.Bundle r22) {
        /*
            Method dump skipped, instructions count: 737
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.uic.MusicMvMainUIC.onCreateAfter(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        xa3.u uVar;
        com.tencent.mm.sdk.platformtools.m2.j(this.f142159d, "onDestroy", null);
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
        im2.e0.f270956a.r(this.H);
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        com.tencent.mm.modelbase.u0 u0Var = this.E;
        s1VarD.s(6860, u0Var);
        rg0.j1.d().s(3763, u0Var);
        rg0.j1.d().s(5292, u0Var);
        rg0.j1.d().s(5904, u0Var);
        rg0.j1.d().s(5286, u0Var);
        rg0.j1.d().s(3627, u0Var);
        rg0.j1.d().s(6448, u0Var);
        rg0.j1.d().s(6473, u0Var);
        rg0.j1.d().s(8967, u0Var);
        rg0.j1.d().s(8167, u0Var);
        rg0.j1.d().s(8141, u0Var);
        rg0.j1.d().s(5950, u0Var);
        d74.c cVar = this.f142168p;
        if (cVar != null) {
            ((MultiMediaEffectVideoLayout) cVar).b();
        }
        this.D.dead();
        this.f142169q = false;
        dead();
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(n0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        n0 n0Var = (n0) c1VarA;
        db3.e eVar = (db3.e) ph5.n0.Y(this.f142162g, this.f142167o);
        if (eVar != null && (uVar = eVar.f209781d) != null) {
            xa3.j0 j0Var = xa3.j0.f421921a;
            j0Var.e(getContext(), n0Var.f142495i, uVar);
            AppCompatActivity activity2 = getActivity();
            d74.c cVar2 = this.f142168p;
            j0Var.l(activity2, uVar, cVar2 != null ? cVar2.getReportInfo() : null);
        }
        M3(n0Var);
        if (iv0.m.c()) {
            return;
        }
        iv0.m.j();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onNewIntent(Intent intent) {
        byte[] byteArrayExtra;
        if (intent == null || (byteArrayExtra = intent.getByteArrayExtra("key_track_data")) == null) {
            return;
        }
        lh4 lh4Var = new lh4();
        lh4Var.parseFrom(byteArrayExtra);
        xa3.u uVarA = xa3.u.A.a(lh4Var);
        FinderItem finderItemF = dl2.t.f214868a.f(lh4Var.getLong(4));
        if (finderItemF != null) {
            if (finderItemF.isPostFailed()) {
                uVarA.f421979p = 3;
            } else if (finderItemF.isPostFinish()) {
                uVarA.f421979p = 1;
            } else {
                uVarA.f421979p = 2;
            }
        }
        vh4 vh4Var = (vh4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(getContext(), 7, vh4.class);
        if (vh4Var != null) {
            vh4Var.f412524d = 14;
        }
        ca3.t.g().a().c(0);
        com.tencent.mm.sdk.platformtools.m2.j(this.f142159d, "onNewIntent mvLocalId:" + uVarA.f421964a + " coverPath:" + uVarA.f421965b + " mvPostStatus:" + uVarA.f421979p, null);
        this.f142169q = false;
        this.f142162g.add(0, new db3.e(uVarA));
        G3().notifyDataSetChanged();
        WxRecyclerView wxRecyclerView = this.f142161f;
        if (wxRecyclerView != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(wxRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvMainUIC", "onNewIntent", "(Landroid/content/Intent;)V", "Undefined", "scrollToPosition", "(I)V");
            wxRecyclerView.Z0(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(wxRecyclerView, "com/tencent/mm/plugin/mv/ui/uic/MusicMvMainUIC", "onNewIntent", "(Landroid/content/Intent;)V", "Undefined", "scrollToPosition", "(I)V");
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        d74.c cVar = this.f142168p;
        if (cVar != null) {
            ((MultiMediaEffectVideoLayout) cVar).a();
        }
        this.f142169q = true;
        com.tencent.mm.sdk.platformtools.m2.j(this.f142159d, "onPause", null);
        ca3.t.g().f(this.f142165m);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        Intent intent = ((y0) zVar.a((AppCompatActivity) context).a(y0.class)).getActivity().getIntent();
        boolean booleanExtra = intent != null ? intent.getBooleanExtra("key_enter_from_float_ball", false) : false;
        String str = "onResume, needResumePosition:" + this.f142169q + ", isJumpToApp:" + this.f142170r + ", fromFloatBall: " + booleanExtra;
        String str2 = this.f142159d;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = zVar.a(activity).a(n0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        n0 n0Var = (n0) c1VarA;
        iv0.r rVarJ = ca3.t.g().j();
        if (!n0Var.E3(rVarJ)) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "onResume different music firstTimeEnterMusicId:" + n0Var.f142493g + ' ', null);
            v40 v40Var = v40.f120541a;
            i72 i72Var = n0Var.f142495i;
            String string = n0Var.f142493g;
            if (string == null && (string = i72Var.getString(5)) == null) {
                string = "";
            }
            Integer num = n0Var.f142492f;
            int iIntValue = num != null ? num.intValue() : 0;
            String str3 = n0Var.f142494h.f421968e;
            v40Var.d(i72Var, string, iIntValue, str3 != null ? str3 : "");
            WxRecyclerView wxRecyclerView = this.f142161f;
            if (wxRecyclerView != null) {
                wxRecyclerView.post(new n2(this));
            }
        } else if (this.f142169q || this.f142170r || booleanExtra) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "onResume same music " + rVarJ.f272608e + ' ' + rVarJ.f272607d + ", musicPlayer.isPlaying:" + ca3.t.g().a().i(), null);
            WxRecyclerView wxRecyclerView2 = this.f142161f;
            if (wxRecyclerView2 != null) {
                wxRecyclerView2.post(new o2(this, booleanExtra));
            }
        }
        this.f142169q = false;
        ca3.t tVarG = ca3.t.g();
        com.tencent.mm.plugin.music.player.base.k kVar = this.f142165m;
        ja3.b bVar = (ja3.b) tVarG.a();
        if (kVar == null) {
            bVar.getClass();
        } else {
            LinkedList linkedList = bVar.f278928j;
            if (!linkedList.contains(kVar)) {
                linkedList.add(kVar);
            }
        }
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        androidx.lifecycle.c1 c1VarA2 = zVar.a(activity2).a(MusicMvSongInfoUIC.class);
        kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
        if (((MusicMvSongInfoUIC) c1VarA2).f142187g) {
            String AppId = rVarJ.f272620t;
            kotlin.jvm.internal.o.f(AppId, "AppId");
            String mid = rVarJ.P;
            kotlin.jvm.internal.o.f(mid, "mid");
            if (x8.K0(mid)) {
                return;
            }
            LinkedList linkedList2 = new LinkedList();
            tg4 tg4Var = new tg4();
            tg4Var.f410741d = AppId;
            tg4Var.f410742e = mid;
            linkedList2.add(tg4Var);
            rg0.j1.d().g(new za3.f(linkedList2));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        super.onStart();
        com.tencent.mm.sdk.platformtools.m2.j(this.f142159d, "onStart: ", null);
        d74.c cVar = this.f142168p;
        if (cVar != null) {
            cVar.setMute(true);
        }
        d74.c cVar2 = this.f142168p;
        if (cVar2 != null) {
            ((MultiMediaEffectVideoLayout) cVar2).f();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        com.tencent.mm.sdk.platformtools.m2.j(this.f142159d, "onStop", null);
        d74.c cVar = this.f142168p;
        if (cVar != null) {
            ((MultiMediaEffectVideoLayout) cVar).g();
        }
    }
}
