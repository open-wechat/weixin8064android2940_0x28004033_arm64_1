package com.tencent.mm.plugin.finder.member.preview;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.bn;
import com.tencent.mm.plugin.finder.profile.widget.b4;
import com.tencent.mm.plugin.finder.profile.widget.s1;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.g40;
import com.tencent.mm.plugin.finder.storage.j40;
import com.tencent.mm.plugin.finder.storage.n40;
import com.tencent.mm.plugin.finder.view.notice.NoticeStatusView;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import md2.j4;
import oe2.o1;
import oe2.p1;
import ph5.c1;
import rg0.j1;
import s65.a1;
import wq4.al2;
import wq4.jn0;
import wq4.rv1;

/* loaded from: classes2.dex */
public final class b0 extends ff2.j {
    public TextView A;
    public RecyclerView B;
    public View C;
    public View D;
    public ImageView E;
    public TextView F;
    public TextView G;
    public ViewGroup H;
    public TextView I;

    /* renamed from: J */
    public ProgressBar f114250J;
    public View K;
    public s1 L;
    public b4 M;
    public View N;
    public final ArrayList P;
    public final ArrayList Q;
    public final ArrayList R;
    public final ArrayList S;
    public final ArrayList T;
    public String U;
    public int V;
    public ImageView W;
    public final n40 X;
    public final n40 Y;
    public g40 Z;

    /* renamed from: e */
    public ViewGroup f114251e;

    /* renamed from: f */
    public TextView f114252f;

    /* renamed from: g */
    public ViewGroup f114253g;

    /* renamed from: h */
    public TextView f114254h;

    /* renamed from: i */
    public TextView f114255i;

    /* renamed from: l1 */
    public final oh5.g f114256l1;

    /* renamed from: m */
    public TextView f114257m;

    /* renamed from: n */
    public ViewGroup f114258n;

    /* renamed from: o */
    public RecyclerView f114259o;

    /* renamed from: p */
    public View f114260p;

    /* renamed from: p0 */
    public com.tencent.mm.plugin.finder.member.convert.c f114261p0;

    /* renamed from: p1 */
    public final rj.l f114262p1;

    /* renamed from: q */
    public TextView f114263q;

    /* renamed from: q1 */
    public boolean f114264q1;

    /* renamed from: r */
    public RecyclerView f114265r;

    /* renamed from: r1 */
    public String f114266r1;

    /* renamed from: s */
    public View f114267s;

    /* renamed from: s1 */
    public final HashMap f114268s1;

    /* renamed from: t */
    public TextView f114269t;

    /* renamed from: t1 */
    public final HashMap f114270t1;

    /* renamed from: u */
    public RecyclerView f114271u;

    /* renamed from: v */
    public View f114272v;

    /* renamed from: w */
    public View f114273w;

    /* renamed from: x */
    public TextView f114274x;

    /* renamed from: x0 */
    public int f114275x0;

    /* renamed from: y */
    public RecyclerView f114276y;

    /* renamed from: y0 */
    public int f114277y0;

    /* renamed from: z */
    public View f114278z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.S = new ArrayList();
        this.T = new ArrayList();
        this.U = "";
        this.X = new n40(false, 206);
        this.Y = new n40(true, 206);
        this.f114256l1 = oh5.h.a(new k(activity));
        this.f114262p1 = new rj.l(1);
        this.f114266r1 = "";
        this.f114268s1 = new HashMap();
        this.f114270t1 = new HashMap();
    }

    public static final int J3(b0 b0Var) throws Resources.NotFoundException {
        int i16;
        int iH = nk.h(b0Var.getActivity());
        Context context = b0Var.getContext();
        if (context == null) {
            context = a3.f181960a;
        }
        int iC = nk.c(context);
        Point pointB = nk.b(a3.f181960a);
        int i17 = pointB.x;
        int i18 = pointB.y;
        System.nanoTime();
        boolean z16 = oj.y() || oj.Q() || oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (z16) {
            i16 = i18 - iC;
        } else {
            if (i18 >= i17) {
                i17 = i18;
            }
            i16 = i17 - iC;
        }
        int i19 = i16 - iH;
        Activity context2 = b0Var.getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        View view = ((b) zVar.a((AppCompatActivity) context2).a(b.class)).f228676g;
        int height = (view != null ? view.getHeight() : 0) - iH;
        int i26 = height >= 0 ? height : 0;
        TextView textView = b0Var.f114252f;
        if (textView == null) {
            kotlin.jvm.internal.o.o("previewTitle");
            throw null;
        }
        int height2 = textView.getHeight();
        TextView textView2 = b0Var.f114254h;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("previewIntroTitle");
            throw null;
        }
        int height3 = textView2.getHeight();
        TextView textView3 = b0Var.f114257m;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("previewIntroExpend");
            throw null;
        }
        int height4 = textView3.getHeight();
        float dimension = b0Var.getResources().getDimension(R.dimen.d7);
        float height5 = 0.0f;
        if (true ^ b0Var.P.isEmpty()) {
            if (b0Var.f114259o == null) {
                kotlin.jvm.internal.o.o("statRecycleView");
                throw null;
            }
            height5 = r5.getHeight() + 0.0f + dimension;
        }
        float f16 = (((((((i19 * 3) / 4) - i26) - height2) - height3) - height5) - height4) - dimension;
        m2.j("Finder.FinderMemberPreviewHeaderUIC", "updateIntroHeight: max " + s65.x.b(b0Var.getContext(), f16) + " screenHeight " + s65.x.b(b0Var.getContext(), i19) + " statHeight " + s65.x.b(b0Var.getContext(), height5) + " barHeight " + s65.x.b(b0Var.getContext(), i26) + " titleHeight " + s65.x.b(b0Var.getContext(), height2) + " introTitleHeight " + s65.x.b(b0Var.getContext(), height3), null);
        return (int) f16;
    }

    @Override // ff2.j
    public void B3() {
        String stringExtra = getIntent().getStringExtra("key_author_finder_name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.U = stringExtra;
        this.V = getIntent().getIntExtra("key_member_preview_mode", 0);
    }

    @Override // ff2.j
    public void C3() {
        this.Z = new g40(206, this.U);
        View viewFindViewById = findViewById(R.id.l3x);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f114251e = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.l3p);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f114252f = textView;
        oj.o0(textView.getPaint(), 1.0f);
        View viewFindViewById3 = findViewById(R.id.qw5);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f114259o = (RecyclerView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.l46);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById4;
        this.f114254h = textView2;
        oj.o0(textView2.getPaint(), 0.8f);
        View viewFindViewById5 = findViewById(R.id.l45);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById5;
        this.f114255i = textView3;
        textView3.setLineSpacing(0.0f, 1.4f);
        View viewFindViewById6 = findViewById(R.id.qw3);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f114253g = (ViewGroup) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.qw2);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f114257m = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.rww);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f114258n = (ViewGroup) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.l4x);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f114260p = viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.l4z);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        TextView textView4 = (TextView) viewFindViewById10;
        this.f114263q = textView4;
        oj.o0(textView4.getPaint(), 0.8f);
        View viewFindViewById11 = findViewById(R.id.l4y);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f114265r = (RecyclerView) viewFindViewById11;
        View viewFindViewById12 = findViewById(R.id.qgb);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.f114267s = viewFindViewById12;
        View viewFindViewById13 = findViewById(R.id.qgd);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        TextView textView5 = (TextView) viewFindViewById13;
        this.f114269t = textView5;
        oj.o0(textView5.getPaint(), 0.8f);
        View viewFindViewById14 = findViewById(R.id.qgc);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        this.f114271u = (RecyclerView) viewFindViewById14;
        View viewFindViewById15 = findViewById(R.id.m7u);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        this.f114272v = viewFindViewById15;
        View viewFindViewById16 = findViewById(R.id.l4l);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        this.f114273w = viewFindViewById16;
        View viewFindViewById17 = findViewById(R.id.l4n);
        kotlin.jvm.internal.o.f(viewFindViewById17, "findViewById(...)");
        TextView textView6 = (TextView) viewFindViewById17;
        this.f114274x = textView6;
        oj.o0(textView6.getPaint(), 0.8f);
        View viewFindViewById18 = findViewById(R.id.l4m);
        kotlin.jvm.internal.o.f(viewFindViewById18, "findViewById(...)");
        this.f114276y = (RecyclerView) viewFindViewById18;
        this.f114261p0 = new com.tencent.mm.plugin.finder.member.convert.c(null, getActivity(), this.U, true, 0);
        View viewFindViewById19 = findViewById(R.id.q02);
        kotlin.jvm.internal.o.f(viewFindViewById19, "findViewById(...)");
        this.f114278z = viewFindViewById19;
        View viewFindViewById20 = findViewById(R.id.q04);
        kotlin.jvm.internal.o.f(viewFindViewById20, "findViewById(...)");
        TextView textView7 = (TextView) viewFindViewById20;
        this.A = textView7;
        oj.o0(textView7.getPaint(), 0.8f);
        View viewFindViewById21 = findViewById(R.id.q03);
        kotlin.jvm.internal.o.f(viewFindViewById21, "findViewById(...)");
        this.B = (RecyclerView) viewFindViewById21;
        View viewFindViewById22 = findViewById(R.id.l4d);
        kotlin.jvm.internal.o.f(viewFindViewById22, "findViewById(...)");
        this.C = viewFindViewById22;
        View viewFindViewById23 = findViewById(R.id.l4e);
        kotlin.jvm.internal.o.f(viewFindViewById23, "findViewById(...)");
        oj.o0(((TextView) viewFindViewById23).getPaint(), 0.8f);
        View viewFindViewById24 = findViewById(R.id.l40);
        kotlin.jvm.internal.o.f(viewFindViewById24, "findViewById(...)");
        this.D = viewFindViewById24;
        View view = this.C;
        if (view == null) {
            kotlin.jvm.internal.o.o("liveLayout");
            throw null;
        }
        View viewFindViewById25 = view.findViewById(R.id.i6m);
        kotlin.jvm.internal.o.f(viewFindViewById25, "findViewById(...)");
        this.E = (ImageView) viewFindViewById25;
        View view2 = this.C;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("liveLayout");
            throw null;
        }
        View viewFindViewById26 = view2.findViewById(R.id.cnv);
        kotlin.jvm.internal.o.f(viewFindViewById26, "findViewById(...)");
        this.F = (TextView) viewFindViewById26;
        View view3 = this.C;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("liveLayout");
            throw null;
        }
        View viewFindViewById27 = view3.findViewById(R.id.cnw);
        kotlin.jvm.internal.o.f(viewFindViewById27, "findViewById(...)");
        this.G = (TextView) viewFindViewById27;
        View view4 = this.D;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("curLiveLayout");
            throw null;
        }
        View viewFindViewById28 = view4.findViewById(R.id.cnt);
        kotlin.jvm.internal.o.f(viewFindViewById28, "findViewById(...)");
        this.W = (ImageView) viewFindViewById28;
        View viewFindViewById29 = findViewById(R.id.dg3);
        kotlin.jvm.internal.o.f(viewFindViewById29, "findViewById(...)");
        this.H = (ViewGroup) viewFindViewById29;
        View viewFindViewById30 = findViewById(R.id.m2g);
        kotlin.jvm.internal.o.f(viewFindViewById30, "findViewById(...)");
        this.I = (TextView) viewFindViewById30;
        View viewFindViewById31 = findViewById(R.id.lbi);
        kotlin.jvm.internal.o.f(viewFindViewById31, "findViewById(...)");
        this.f114250J = (ProgressBar) viewFindViewById31;
        View viewFindViewById32 = findViewById(R.id.l42);
        kotlin.jvm.internal.o.f(viewFindViewById32, "findViewById(...)");
        this.N = viewFindViewById32;
        View viewFindViewById33 = findViewById(R.id.l_a);
        kotlin.jvm.internal.o.f(viewFindViewById33, "findViewById(...)");
        this.K = viewFindViewById33;
        String str = this.U;
        AppCompatActivity activity = getActivity();
        oh5.g gVar = this.f114256l1;
        al2 al2Var = (al2) ((oh5.n) gVar).getValue();
        rj.l lVar = this.f114262p1;
        b4 b4Var = new b4(str, activity, false, al2Var, 101, true, true, lVar, "204", null, 512, null);
        this.M = b4Var;
        b4Var.f117651x = new m(this);
        View view5 = this.K;
        if (view5 == null) {
            kotlin.jvm.internal.o.o("noticeLayout");
            throw null;
        }
        s1 s1Var = new s1(view5, getActivity(), (al2) ((oh5.n) gVar).getValue(), true, lVar, "206", null, 64, null);
        this.L = s1Var;
        s1Var.f117855h = new n(this);
        s1Var.D = true;
        s1Var.k(this.U);
        oj.q0(((TextView) findViewById(R.id.feo)).getPaint());
        RecyclerView recyclerView = this.f114259o;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("statRecycleView");
            throw null;
        }
        final Activity context = getContext();
        recyclerView.setLayoutManager(new GridLayoutManager(context) { // from class: com.tencent.mm.plugin.finder.member.preview.FinderMemberPreviewHeaderUIC$initStatList$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            /* renamed from: canScrollVertically */
            public boolean getF116385r() {
                return false;
            }
        });
        RecyclerView recyclerView2 = this.f114259o;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("statRecycleView");
            throw null;
        }
        recyclerView2.setAdapter(new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.member.preview.FinderMemberPreviewHeaderUIC$initStatList$2
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new bn();
            }
        }, this.P, false));
        RecyclerView recyclerView3 = this.f114265r;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.o.o("videoRecycleView");
            throw null;
        }
        recyclerView3.setLayoutManager(this.X.d(getContext()));
        RecyclerView recyclerView4 = this.f114265r;
        if (recyclerView4 == null) {
            kotlin.jvm.internal.o.o("videoRecycleView");
            throw null;
        }
        recyclerView4.N(new j40());
        RecyclerView recyclerView5 = this.f114265r;
        if (recyclerView5 == null) {
            kotlin.jvm.internal.o.o("videoRecycleView");
            throw null;
        }
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.member.preview.FinderMemberPreviewHeaderUIC$initVideoList$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return this.this$0.X.b(null).getItemConvert(type);
            }
        }, this.Q, false);
        wxRecyclerAdapter.f20416o = new p(this);
        recyclerView5.setAdapter(wxRecyclerAdapter);
        RecyclerView recyclerView6 = this.f114271u;
        if (recyclerView6 == null) {
            kotlin.jvm.internal.o.o("collectionRecycleView");
            throw null;
        }
        g40 g40Var = this.Z;
        if (g40Var == null) {
            kotlin.jvm.internal.o.o("collectionConfig");
            throw null;
        }
        recyclerView6.setLayoutManager(g40Var.d(getContext()));
        RecyclerView recyclerView7 = this.f114271u;
        if (recyclerView7 == null) {
            kotlin.jvm.internal.o.o("collectionRecycleView");
            throw null;
        }
        recyclerView7.N(new a(getContext(), -1, 0, false, 8, null));
        RecyclerView recyclerView8 = this.f114271u;
        if (recyclerView8 == null) {
            kotlin.jvm.internal.o.o("collectionRecycleView");
            throw null;
        }
        WxRecyclerAdapter wxRecyclerAdapter2 = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.member.preview.FinderMemberPreviewHeaderUIC$initCollectionList$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                g40 g40Var2 = this.this$0.Z;
                if (g40Var2 != null) {
                    return g40Var2.b(null).getItemConvert(type);
                }
                kotlin.jvm.internal.o.o("collectionConfig");
                throw null;
            }
        }, this.R, false);
        wxRecyclerAdapter2.f20416o = new l(this);
        recyclerView8.setAdapter(wxRecyclerAdapter2);
        RecyclerView recyclerView9 = this.f114276y;
        if (recyclerView9 == null) {
            kotlin.jvm.internal.o.o("replayRecycleView");
            throw null;
        }
        recyclerView9.setLayoutManager(this.Y.d(getContext()));
        RecyclerView recyclerView10 = this.f114276y;
        if (recyclerView10 == null) {
            kotlin.jvm.internal.o.o("replayRecycleView");
            throw null;
        }
        recyclerView10.N(new j40());
        RecyclerView recyclerView11 = this.f114276y;
        if (recyclerView11 == null) {
            kotlin.jvm.internal.o.o("replayRecycleView");
            throw null;
        }
        WxRecyclerAdapter wxRecyclerAdapter3 = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.member.preview.FinderMemberPreviewHeaderUIC$initReplayList$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return this.this$0.Y.b(null).getItemConvert(type);
            }
        }, this.S, false);
        wxRecyclerAdapter3.f20416o = new o(this);
        recyclerView11.setAdapter(wxRecyclerAdapter3);
        RecyclerView recyclerView12 = this.B;
        if (recyclerView12 == null) {
            kotlin.jvm.internal.o.o("dynamicRecycleView");
            throw null;
        }
        com.tencent.mm.plugin.finder.member.convert.c cVar = this.f114261p0;
        if (cVar == null) {
            kotlin.jvm.internal.o.o("dynamicConfig");
            throw null;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) cVar.d(getContext());
        linearLayoutManager.setAutoMeasureEnabled(true);
        recyclerView12.setLayoutManager(linearLayoutManager);
        RecyclerView recyclerView13 = this.B;
        if (recyclerView13 == null) {
            kotlin.jvm.internal.o.o("dynamicRecycleView");
            throw null;
        }
        com.tencent.mm.plugin.finder.member.convert.c cVar2 = this.f114261p0;
        if (cVar2 == null) {
            kotlin.jvm.internal.o.o("dynamicConfig");
            throw null;
        }
        recyclerView13.N(cVar2.c());
        RecyclerView recyclerView14 = this.B;
        if (recyclerView14 == null) {
            kotlin.jvm.internal.o.o("dynamicRecycleView");
            throw null;
        }
        recyclerView14.setAdapter(new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.member.preview.FinderMemberPreviewHeaderUIC$initDynamicList$2
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                com.tencent.mm.plugin.finder.member.convert.c cVar3 = this.this$0.f114261p0;
                if (cVar3 != null) {
                    return cVar3.b(null).getItemConvert(type);
                }
                kotlin.jvm.internal.o.o("dynamicConfig");
                throw null;
            }
        }, this.T, false));
        View viewFindViewById34 = getActivity().findViewById(R.id.fe4);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(viewFindViewById34, "exclusive_live");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(viewFindViewById34, 40, 25496);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[6];
        d05.u uVar = d05.u.f207372a;
        ff2.b bVar = (ff2.b) uVar.b(getContext()).e(ff2.b.class);
        lVarArr[0] = new oh5.l("member_inlet_source", bVar != null ? Integer.valueOf(bVar.f228662d) : null);
        fz fzVar = jz.f126821y1;
        jz jzVarF = fzVar.f(getContext());
        lVarArr[1] = new oh5.l("comment_scene", jzVarF != null ? Integer.valueOf(jzVarF.f126830m) : null);
        lVarArr[2] = new oh5.l("finder_username", this.U);
        jz jzVarF2 = fzVar.f(getContext());
        lVarArr[3] = new oh5.l("finder_tab_context_id", jzVarF2 != null ? jzVarF2.f126836q : null);
        jz jzVarF3 = fzVar.f(getContext());
        lVarArr[4] = new oh5.l("finder_context_id", jzVarF3 != null ? jzVarF3.f126832o : null);
        jz jzVarF4 = fzVar.f(getContext());
        lVarArr[5] = new oh5.l("behaviour_session_id", jzVarF4 != null ? jzVarF4.f126833p : null);
        ((kq1.a) vVar).Xd(viewFindViewById34, c1.j(lVarArr));
        lq1.v vVar2 = (lq1.v) bv4.n0.c(lq1.v.class);
        View view6 = this.D;
        if (view6 == null) {
            kotlin.jvm.internal.o.o("curLiveLayout");
            throw null;
        }
        ((kq1.a) vVar2).pe(view6, "exclusive_live");
        lq1.v vVar3 = (lq1.v) bv4.n0.c(lq1.v.class);
        View view7 = this.D;
        if (view7 == null) {
            kotlin.jvm.internal.o.o("curLiveLayout");
            throw null;
        }
        ((kq1.a) vVar3).ae(view7, 40, 25496);
        lq1.v vVar4 = (lq1.v) bv4.n0.c(lq1.v.class);
        View view8 = this.D;
        if (view8 == null) {
            kotlin.jvm.internal.o.o("curLiveLayout");
            throw null;
        }
        oh5.l[] lVarArr2 = new oh5.l[6];
        ff2.b bVar2 = (ff2.b) uVar.b(getContext()).e(ff2.b.class);
        lVarArr2[0] = new oh5.l("member_inlet_source", bVar2 != null ? Integer.valueOf(bVar2.f228662d) : null);
        jz jzVarF5 = fzVar.f(getContext());
        lVarArr2[1] = new oh5.l("comment_scene", jzVarF5 != null ? Integer.valueOf(jzVarF5.f126830m) : null);
        lVarArr2[2] = new oh5.l("finder_username", this.U);
        jz jzVarF6 = fzVar.f(getContext());
        lVarArr2[3] = new oh5.l("finder_tab_context_id", jzVarF6 != null ? jzVarF6.f126836q : null);
        jz jzVarF7 = fzVar.f(getContext());
        lVarArr2[4] = new oh5.l("finder_context_id", jzVarF7 != null ? jzVarF7.f126832o : null);
        jz jzVarF8 = fzVar.f(getContext());
        lVarArr2[5] = new oh5.l("behaviour_session_id", jzVarF8 != null ? jzVarF8.f126833p : null);
        ((kq1.a) vVar4).Xd(view8, c1.j(lVarArr2));
        lq1.v vVar5 = (lq1.v) bv4.n0.c(lq1.v.class);
        View view9 = this.f114267s;
        if (view9 == null) {
            kotlin.jvm.internal.o.o("collectionListLayout");
            throw null;
        }
        ((kq1.a) vVar5).pe(view9, "member_zone_collection_module");
        lq1.v vVar6 = (lq1.v) bv4.n0.c(lq1.v.class);
        View view10 = this.f114267s;
        if (view10 == null) {
            kotlin.jvm.internal.o.o("collectionListLayout");
            throw null;
        }
        ((kq1.a) vVar6).ae(view10, 32, 25496);
        lq1.v vVar7 = (lq1.v) bv4.n0.c(lq1.v.class);
        View view11 = this.f114267s;
        if (view11 == null) {
            kotlin.jvm.internal.o.o("collectionListLayout");
            throw null;
        }
        oh5.l[] lVarArr3 = new oh5.l[6];
        ff2.b bVar3 = (ff2.b) uVar.b(getContext()).e(ff2.b.class);
        lVarArr3[0] = new oh5.l("member_inlet_source", bVar3 != null ? Integer.valueOf(bVar3.f228662d) : null);
        jz jzVarF9 = fzVar.f(getContext());
        lVarArr3[1] = new oh5.l("comment_scene", jzVarF9 != null ? Integer.valueOf(jzVarF9.f126830m) : null);
        lVarArr3[2] = new oh5.l("author_finder_username", this.U);
        jz jzVarF10 = fzVar.f(getContext());
        lVarArr3[3] = new oh5.l("finder_tab_context_id", jzVarF10 != null ? jzVarF10.f126836q : null);
        jz jzVarF11 = fzVar.f(getContext());
        lVarArr3[4] = new oh5.l("finder_context_id", jzVarF11 != null ? jzVarF11.f126832o : null);
        jz jzVarF12 = fzVar.f(getContext());
        lVarArr3[5] = new oh5.l("behaviour_session_id", jzVarF12 != null ? jzVarF12.f126833p : null);
        ((kq1.a) vVar7).Xd(view11, c1.j(lVarArr3));
        lq1.v vVar8 = (lq1.v) bv4.n0.c(lq1.v.class);
        View view12 = this.f114272v;
        if (view12 == null) {
            kotlin.jvm.internal.o.o("collectionAllText");
            throw null;
        }
        ((kq1.a) vVar8).pe(view12, "member_zone_collection_more");
        lq1.v vVar9 = (lq1.v) bv4.n0.c(lq1.v.class);
        View view13 = this.f114272v;
        if (view13 == null) {
            kotlin.jvm.internal.o.o("collectionAllText");
            throw null;
        }
        ((kq1.a) vVar9).ae(view13, 8, 25496);
        lq1.v vVar10 = (lq1.v) bv4.n0.c(lq1.v.class);
        View view14 = this.f114272v;
        if (view14 == null) {
            kotlin.jvm.internal.o.o("collectionAllText");
            throw null;
        }
        oh5.l[] lVarArr4 = new oh5.l[6];
        ff2.b bVar4 = (ff2.b) uVar.b(getContext()).e(ff2.b.class);
        lVarArr4[0] = new oh5.l("member_inlet_source", bVar4 != null ? Integer.valueOf(bVar4.f228662d) : null);
        jz jzVarF13 = fzVar.f(getContext());
        lVarArr4[1] = new oh5.l("comment_scene", jzVarF13 != null ? Integer.valueOf(jzVarF13.f126830m) : null);
        lVarArr4[2] = new oh5.l("author_finder_username", this.U);
        jz jzVarF14 = fzVar.f(getContext());
        lVarArr4[3] = new oh5.l("finder_tab_context_id", jzVarF14 != null ? jzVarF14.f126836q : null);
        jz jzVarF15 = fzVar.f(getContext());
        lVarArr4[4] = new oh5.l("finder_context_id", jzVarF15 != null ? jzVarF15.f126832o : null);
        jz jzVarF16 = fzVar.f(getContext());
        lVarArr4[5] = new oh5.l("behaviour_session_id", jzVarF16 != null ? jzVarF16.f126833p : null);
        ((kq1.a) vVar10).Xd(view14, c1.j(lVarArr4));
        HashMap map = this.f114268s1;
        map.clear();
        HashMap map2 = this.f114270t1;
        map2.clear();
        RecyclerView recyclerView15 = this.f114276y;
        if (recyclerView15 == null) {
            kotlin.jvm.internal.o.o("replayRecycleView");
            throw null;
        }
        a1.h(recyclerView15, new s());
        a1.g(recyclerView15, new t(this, map2, 1));
        RecyclerView recyclerView16 = this.f114265r;
        if (recyclerView16 == null) {
            kotlin.jvm.internal.o.o("videoRecycleView");
            throw null;
        }
        a1.h(recyclerView16, new s());
        a1.g(recyclerView16, new t(this, map, 0));
    }

    @Override // ff2.j
    public void D3(int i16, String str) {
        ViewGroup viewGroup = this.H;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("emptyView");
            throw null;
        }
        viewGroup.setVisibility(0);
        TextView textView = this.I;
        if (textView == null) {
            kotlin.jvm.internal.o.o("retryView");
            throw null;
        }
        textView.setVisibility(0);
        ProgressBar progressBar = this.f114250J;
        if (progressBar == null) {
            kotlin.jvm.internal.o.o("progressView");
            throw null;
        }
        progressBar.setVisibility(8);
        ViewGroup viewGroup2 = this.H;
        if (viewGroup2 != null) {
            viewGroup2.setOnClickListener(new q(this));
        } else {
            kotlin.jvm.internal.o.o("emptyView");
            throw null;
        }
    }

    @Override // ff2.j
    public void E3(com.tencent.mm.protobuf.f fVar) {
        super.E3((jn0) fVar);
        ViewGroup viewGroup = this.f114251e;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("previewContainer");
            throw null;
        }
        viewGroup.setVisibility(0);
        ViewGroup viewGroup2 = this.H;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        } else {
            kotlin.jvm.internal.o.o("emptyView");
            throw null;
        }
    }

    @Override // ff2.j
    public void F3() {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
        String str = this.U;
        String stringExtra = getIntent().getStringExtra("KEY_FINDER_PROFILE_UI_REQUEST_LIST_POSITION");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f114266r1 = stringExtra;
        e65.d dVarS = ah0.v.S(new if2.b(al2VarJ3, str, this.f114266r1, this.V).j(), new r(this, al2VarJ3));
        Activity context2 = getContext();
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        dVarS.m((MMActivity) context2);
    }

    /* JADX WARN: Removed duplicated region for block: B:541:0x004b  */
    @Override // ff2.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void I3() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2934
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.member.preview.b0.I3():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:192:0x0177  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K3(java.util.ArrayList r25, sf2.j5 r26, int r27, int r28) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 689
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.member.preview.b0.K3(java.util.ArrayList, sf2.j5, int, int):void");
    }

    public final void L3(String userName, rv1 liveNoticeInfo, NoticeStatusView noticeStatusView) {
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(liveNoticeInfo, "liveNoticeInfo");
        ko2.e0 e0Var = new ko2.e0(getActivity(), null, 0, 6, null);
        if (md2.o.b(liveNoticeInfo, userName)) {
            e0Var.w(userName, liveNoticeInfo, new v(e0Var, this, userName, liveNoticeInfo));
        } else {
            e0Var.w(userName, liveNoticeInfo, null);
        }
        e0Var.u();
    }

    public final void M3(FinderObject finderObject, int i16) {
        if (finderObject == null) {
            return;
        }
        View view = this.C;
        if (view == null) {
            kotlin.jvm.internal.o.o("liveLayout");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/member/preview/FinderMemberPreviewHeaderUIC", "updateCurLive", "(Lcom/tencent/mm/protocal/protobuf/FinderObject;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/member/preview/FinderMemberPreviewHeaderUIC", "updateCurLive", "(Lcom/tencent/mm/protocal/protobuf/FinderObject;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.D;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("curLiveLayout");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/member/preview/FinderMemberPreviewHeaderUIC", "updateCurLive", "(Lcom/tencent/mm/protocal/protobuf/FinderObject;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/member/preview/FinderMemberPreviewHeaderUIC", "updateCurLive", "(Lcom/tencent/mm/protocal/protobuf/FinderObject;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        FinderItem finderItemA = FinderItem.Companion.a(finderObject, 1);
        p1 p1Var = p1.f319052a;
        fj0.d dVarA = p1Var.a();
        oe2.w wVar = new oe2.w(finderItemA.getAvatarUrl(), null, 2, null);
        ImageView imageView = this.E;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("curLiveAvatar");
            throw null;
        }
        dVarA.c(wVar, imageView, p1Var.h(o1.f319029h));
        View view3 = this.D;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("curLiveLayout");
            throw null;
        }
        view3.setOnClickListener(new x(this, finderItemA, i16));
        SpannableString descriptionSpan = finderItemA.getDescriptionSpan();
        if (descriptionSpan == null || descriptionSpan.length() == 0) {
            TextView textView = this.F;
            if (textView == null) {
                kotlin.jvm.internal.o.o("curLiveDesc");
                throw null;
            }
            textView.setVisibility(8);
        } else {
            TextView textView2 = this.F;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("curLiveDesc");
                throw null;
            }
            textView2.setText(finderItemA.getDescriptionSpan());
            TextView textView3 = this.G;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("curLiveTime");
                throw null;
            }
            textView3.setTextColor(getContext().getResources().getColor(R.color.FG_1));
        }
        TextView textView4 = this.G;
        if (textView4 == null) {
            kotlin.jvm.internal.o.o("curLiveTime");
            throw null;
        }
        textView4.setText(getContext().getString(R.string.elx, j4.r(j4.f304079a, finderItemA.getCreateTime() * 1000, Boolean.FALSE, false, false, 12, null)));
        s1 s1Var = this.L;
        if (s1Var != null) {
            s1Var.j(this.U);
        } else {
            kotlin.jvm.internal.o.o("headerLiveWidget");
            throw null;
        }
    }

    public final void N3(int i16) {
        TextView textView = this.f114255i;
        if (textView == null) {
            kotlin.jvm.internal.o.o("previewIntro");
            throw null;
        }
        ViewTreeObserver viewTreeObserver = textView.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new y(i16, this, textView));
        }
        ViewGroup viewGroup = this.f114253g;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new z(this));
        } else {
            kotlin.jvm.internal.o.o("previewIntroLayout");
            throw null;
        }
    }

    public final void O3(LinkedList linkedList, int i16) {
        ArrayList arrayList = this.T;
        arrayList.clear();
        if (!(linkedList == null || linkedList.isEmpty())) {
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedList, 10));
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                arrayList2.add(dl2.t.f214868a.p(FinderItem.Companion.a((FinderObject) it.next(), 256)));
            }
            arrayList.addAll(arrayList2);
            if (i16 != 0) {
                arrayList.add(new kf2.g(i16, true, this.U, null, 0L));
            }
        }
        if (arrayList.isEmpty()) {
            View view = this.f114278z;
            if (view == null) {
                kotlin.jvm.internal.o.o("dynamicListLayout");
                throw null;
            }
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/finder/member/preview/FinderMemberPreviewHeaderUIC", "updatePreviewDynamic", "(Ljava/util/LinkedList;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/member/preview/FinderMemberPreviewHeaderUIC", "updatePreviewDynamic", "(Ljava/util/LinkedList;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view2 = this.f114278z;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("dynamicListLayout");
                throw null;
            }
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/member/preview/FinderMemberPreviewHeaderUIC", "updatePreviewDynamic", "(Ljava/util/LinkedList;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/member/preview/FinderMemberPreviewHeaderUIC", "updatePreviewDynamic", "(Ljava/util/LinkedList;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView = this.A;
        if (textView == null) {
            kotlin.jvm.internal.o.o("dynamicListTitle");
            throw null;
        }
        textView.setText(getContext().getString(R.string.leo, Integer.valueOf(i16)));
        RecyclerView recyclerView = this.B;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("dynamicRecycleView");
            throw null;
        }
        c2 adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b2x;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        s1 s1Var = this.L;
        if (s1Var != null) {
            j1.d().s(6276, s1Var.f117847J);
        } else {
            kotlin.jvm.internal.o.o("headerLiveWidget");
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0035  */
    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onResume() {
        /*
            r5 = this;
            int r0 = r5.V
            if (r0 != 0) goto L86
            android.app.Activity r0 = r5.getContext()
            java.lang.String r1 = "context"
            kotlin.jvm.internal.o.g(r0, r1)
            d05.z r1 = d05.z.f207384a
            boolean r2 = r0 instanceof androidx.appcompat.app.AppCompatActivity
            if (r2 == 0) goto L7a
            androidx.appcompat.app.AppCompatActivity r0 = (androidx.appcompat.app.AppCompatActivity) r0
            d05.v r0 = r1.a(r0)
            java.lang.Class<hf2.y0> r1 = hf2.y0.class
            d05.b0 r0 = r0.e(r1)
            hf2.y0 r0 = (hf2.y0) r0
            r1 = 0
            if (r0 == 0) goto L35
            com.tencent.mm.ui.widget.dialog.v1 r0 = r0.f261250m
            r2 = 1
            if (r0 == 0) goto L31
            boolean r0 = r0.f()
            if (r0 != r2) goto L31
            r0 = r2
            goto L32
        L31:
            r0 = r1
        L32:
            if (r0 != 0) goto L35
            goto L36
        L35:
            r2 = r1
        L36:
            if (r2 == 0) goto L86
            ff2.f r0 = ff2.f.f228669a
            java.lang.String r2 = r5.U
            ff2.d r2 = r0.c(r2)
            if (r2 == 0) goto L86
            int r2 = r2.f228665c
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            boolean r0 = r0.d(r2)
            if (r0 == 0) goto L86
            r0 = 0
            java.lang.String r2 = "Finder.FinderMemberPreviewHeaderUIC"
            java.lang.String r3 = "#onResume maybe auto close because become to member"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r0)
            java.lang.Class<com.tencent.mm.plugin.finder.assist.j0> r0 = com.tencent.mm.plugin.finder.assist.j0.class
            bv4.m r0 = bv4.n0.c(r0)
            com.tencent.mm.plugin.finder.assist.j0 r0 = (com.tencent.mm.plugin.finder.assist.j0) r0
            android.app.Activity r2 = r5.getContext()
            android.content.Intent r3 = r5.getIntent()
            java.lang.String r4 = r5.U
            r0.gf(r2, r3, r4)
            android.app.Activity r0 = r5.getContext()
            r0.finish()
            android.app.Activity r0 = r5.getContext()
            r0.overridePendingTransition(r1, r1)
            return
        L7a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Check failed."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L86:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.member.preview.b0.onResume():void");
    }
}
