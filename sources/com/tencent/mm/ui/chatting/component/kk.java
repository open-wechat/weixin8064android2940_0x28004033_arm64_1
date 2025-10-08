package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.TranslateMsgStruct;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.ui.anim.content.AnimSizeRelativeLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@ym.c(exportInterface = hx4.c2.class)
/* loaded from: classes7.dex */
public final class kk extends a implements hx4.c2 {
    public static final Map E = ph5.c1.j(new oh5.l(0, Integer.valueOf(R.string.b6j)), new oh5.l(1, Integer.valueOf(R.string.b6k)), new oh5.l(2, Integer.valueOf(R.string.b6f)), new oh5.l(3, Integer.valueOf(R.string.b6g)), new oh5.l(4, Integer.valueOf(R.string.b6h)));
    public static final Map F = ph5.c1.j(new oh5.l(0, "zh_CN"), new oh5.l(1, "zh_TW"), new oh5.l(2, "en"), new oh5.l(3, "ja"), new oh5.l(4, "ko"));
    public final oh5.g C;
    public final int D;

    /* renamed from: e, reason: collision with root package name */
    public hx4.b2 f187674e;

    /* renamed from: f, reason: collision with root package name */
    public hx4.a2 f187675f;

    /* renamed from: g, reason: collision with root package name */
    public AnimSizeRelativeLayout f187676g;

    /* renamed from: h, reason: collision with root package name */
    public ViewGroup f187677h;

    /* renamed from: i, reason: collision with root package name */
    public TranslateControllerView f187678i;

    /* renamed from: m, reason: collision with root package name */
    public LoadableTextView f187679m;

    /* renamed from: v, reason: collision with root package name */
    public int f187688v;

    /* renamed from: x, reason: collision with root package name */
    public boolean f187690x;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f187680n = oh5.h.a(new tj(this));

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f187681o = oh5.h.a(new qj(this));

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f187682p = oh5.h.a(new rj(this));

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f187683q = oh5.h.a(new sj(this));

    /* renamed from: r, reason: collision with root package name */
    public nj f187684r = nj.f187856d;

    /* renamed from: s, reason: collision with root package name */
    public final List f187685s = new ArrayList();

    /* renamed from: t, reason: collision with root package name */
    public String f187686t = "";

    /* renamed from: u, reason: collision with root package name */
    public String f187687u = "";

    /* renamed from: w, reason: collision with root package name */
    public final LinkedList f187689w = new LinkedList();

    /* renamed from: y, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f187691y = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());

    /* renamed from: z, reason: collision with root package name */
    public final Runnable f187692z = new jk(this);
    public final oj A = new oj(this);
    public final at4.a B = new ik(this);

    public kk() {
        oh5.h.a(new ek(this));
        this.C = oh5.h.a(new gk(this));
        this.D = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_translate_tool_expose_max_count, 5);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        fa4.a aVar = (fa4.a) com.tencent.mm.sdk.event.q.f181913a.a(fa4.a.class);
        at4.a observer = this.B;
        kotlin.jvm.internal.o.g(observer, "observer");
        aVar.f181879d.removeObserver(observer);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        oj ojVar = this.A;
        ojVar.getClass();
        if (com.tencent.mm.sdk.platformtools.r4.H(ojVar.f187909a.n0()).getInt(ojVar.a("useTrans"), 0) >= this.D) {
            r0(-1);
        }
        hx4.a2 a2Var = this.f187675f;
        if (a2Var != null) {
            ChatFooter chatFooter = ((com.tencent.mm.pluginsdk.ui.chat.l1) a2Var).f180085a;
            chatFooter.f179719m.setHint("");
            com.tencent.mm.pluginsdk.ui.chat.j4 j4Var = chatFooter.D2;
            if (j4Var == null || j4Var.a() == null) {
                return;
            }
            ((kk) ((hx4.c2) chatFooter.D2.a().f315255c.a(hx4.c2.class))).f187675f = null;
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void I(nx4.c cVar) {
        super.I(cVar);
        fa4.a aVar = (fa4.a) com.tencent.mm.sdk.event.q.f181913a.a(fa4.a.class);
        rg0.b bVar = rg0.j1.b().f345549g;
        kotlin.jvm.internal.o.f(bVar, "getAccountModelOwner(...)");
        at4.a observer = this.B;
        kotlin.jvm.internal.o.g(observer, "observer");
        aVar.f181879d.observe(bVar, observer);
    }

    @Override // ym.d
    public void O(Configuration configuration) {
        LoadableTextView loadableTextView = this.f187679m;
        if (loadableTextView == null) {
            kotlin.jvm.internal.o.o("resultTv");
            throw null;
        }
        loadableTextView.expectWidth = ((View) ((oh5.n) this.C).getValue()).getWidth();
        loadableTextView.requestLayout();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
        List list = this.f187685s;
        ((ArrayList) list).clear();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TranslateWhileWriteComponent", "initRootView(): Translate While Write init root view", null);
        View viewC = this.f186947d.c(R.id.blf);
        kotlin.jvm.internal.o.e(viewC, "null cannot be cast to non-null type com.tencent.mm.ui.anim.content.AnimSizeRelativeLayout");
        this.f187676g = (AnimSizeRelativeLayout) viewC;
        if (j0() != -1) {
            v0();
        } else {
            s0(false);
        }
        View viewC2 = this.f186947d.c(R.id.blc);
        kotlin.jvm.internal.o.e(viewC2, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.component.TranslateControllerView");
        TranslateControllerView translateControllerView = (TranslateControllerView) viewC2;
        this.f187678i = translateControllerView;
        translateControllerView.setOnClickListener(new xj(this));
        TranslateControllerView translateControllerView2 = this.f187678i;
        if (translateControllerView2 == null) {
            kotlin.jvm.internal.o.o("controllerView");
            throw null;
        }
        translateControllerView2.setLanguageText(k0());
        ((ArrayList) list).add(new yj(this));
        View viewC3 = this.f186947d.c(R.id.ble);
        kotlin.jvm.internal.o.e(viewC3, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.component.LoadableTextView");
        LoadableTextView loadableTextView = (LoadableTextView) viewC3;
        this.f187679m = loadableTextView;
        loadableTextView.setVisibility(8);
        LoadableTextView loadableTextView2 = this.f187679m;
        if (loadableTextView2 == null) {
            kotlin.jvm.internal.o.o("resultTv");
            throw null;
        }
        loadableTextView2.setOnDoubleClickListener(new zj(this));
        ((ArrayList) list).add(new ak(this));
        int i16 = v55.c1.f378898a.i(v55.y.RepairerConfig_Global_TransInWriteMaxLine_Int, 1);
        if (i16 > 1) {
            LoadableTextView loadableTextView3 = this.f187679m;
            if (loadableTextView3 == null) {
                kotlin.jvm.internal.o.o("resultTv");
                throw null;
            }
            loadableTextView3.setSingleLine(false);
            LoadableTextView loadableTextView4 = this.f187679m;
            if (loadableTextView4 == null) {
                kotlin.jvm.internal.o.o("resultTv");
                throw null;
            }
            loadableTextView4.setMaxLines(i16);
        }
        View viewC4 = this.f186947d.c(R.id.blg);
        kotlin.jvm.internal.o.e(viewC4, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewC4;
        this.f187677h = viewGroup;
        TextView textView = (TextView) viewGroup.findViewById(R.id.bli);
        ViewGroup viewGroup2 = this.f187677h;
        if (viewGroup2 == null) {
            kotlin.jvm.internal.o.o("useBtn");
            throw null;
        }
        WeImageView weImageView = (WeImageView) viewGroup2.findViewById(R.id.blh);
        ViewGroup viewGroup3 = this.f187677h;
        if (viewGroup3 == null) {
            kotlin.jvm.internal.o.o("useBtn");
            throw null;
        }
        viewGroup3.setVisibility(8);
        ViewGroup viewGroup4 = this.f187677h;
        if (viewGroup4 == null) {
            kotlin.jvm.internal.o.o("useBtn");
            throw null;
        }
        viewGroup4.setOnClickListener(new bk(this));
        ((ArrayList) list).add(new ck(this, textView, weImageView));
    }

    public final String i0() {
        String str = (String) F.get(Integer.valueOf(j0()));
        return str == null ? "" : str;
    }

    public final int j0() {
        com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H(n0());
        if (r4VarH.f(this.f186947d.v())) {
            return r4VarH.getInt(this.f186947d.v(), -1);
        }
        r4VarH.putInt(this.f186947d.v(), -1);
        return -1;
    }

    public final String k0() {
        try {
            if (j0() == -1) {
                return "";
            }
            Activity activityG = this.f186947d.g();
            Integer num = (Integer) E.get(Integer.valueOf(j0()));
            String string = activityG.getString(num != null ? num.intValue() : 0);
            kotlin.jvm.internal.o.d(string);
            return string;
        } catch (Throwable unused) {
            return "";
        }
    }

    public final String l0() {
        return (this.f187687u.length() >= this.f187686t.length() && wk5.n0.A(this.f187687u, this.f187686t, false, 2, null)) ? this.f187686t : "";
    }

    public iw4.l m0() {
        AnimSizeRelativeLayout animSizeRelativeLayout = this.f187676g;
        if (animSizeRelativeLayout != null) {
            return animSizeRelativeLayout.getSizeAnimController();
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }

    public final String n0() {
        return rg0.j1.b().j() + "TransInWriting";
    }

    public void o0(String text) {
        String string;
        kotlin.jvm.internal.o.g(text, "text");
        if (j0() != -1) {
            String strV = this.f186947d.v();
            int length = text.length();
            int length2 = this.f187686t.length();
            String strI0 = i0();
            TranslateMsgStruct translateMsgStruct = new TranslateMsgStruct();
            if (ha4.v.f260367a.length() == 0) {
                string = UUID.randomUUID().toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                ha4.v.f260367a = string;
            } else {
                string = ha4.v.f260367a;
            }
            translateMsgStruct.r(string);
            translateMsgStruct.f58429f = 2;
            translateMsgStruct.p("7");
            translateMsgStruct.f58433j = length2;
            translateMsgStruct.f58434k = length;
            translateMsgStruct.f58435l = translateMsgStruct.b("TargetLanguage", strI0, true);
            translateMsgStruct.q(strV);
            translateMsgStruct.k();
            this.f187686t = "";
        }
    }

    public final void p0(String textMsg) {
        if (this.f186947d.A()) {
            rg0.j1.b().c();
            androidx.lifecycle.c1 c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ha4.w()).a(ha4.a0.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            int i16 = ha4.a0.f260264d;
            ha4.a0.f260264d = i16 + 1;
            String strI0 = i0();
            String strV = this.f186947d.v();
            String prefixContent = l0();
            kotlin.jvm.internal.o.g(prefixContent, "prefixContent");
            kotlin.jvm.internal.o.g(textMsg, "textMsg");
            ((ha4.a0) c1VarA).A3(i16, strI0, strV, prefixContent, 30, textMsg);
            return;
        }
        rg0.j1.b().c();
        androidx.lifecycle.c1 c1VarA2 = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ha4.w()).a(ha4.a0.class);
        kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
        int i17 = ha4.a0.f260264d;
        ha4.a0.f260264d = i17 + 1;
        String strI02 = i0();
        String strV2 = this.f186947d.v();
        String prefixContent2 = l0();
        kotlin.jvm.internal.o.g(prefixContent2, "prefixContent");
        kotlin.jvm.internal.o.g(textMsg, "textMsg");
        ((ha4.a0) c1VarA2).A3(i17, strI02, strV2, prefixContent2, 29, textMsg);
    }

    public final void q0(nj njVar) {
        nj njVar2 = this.f187684r;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TranslateWhileWriteComponent", "notifyStatusChange() called with: oldStatus = " + njVar2 + ", newValue = " + njVar, null);
        Iterator it = ((ArrayList) this.f187685s).iterator();
        while (it.hasNext()) {
            ((di5.p) it.next()).invoke(njVar2, njVar);
        }
        this.f187684r = njVar;
    }

    public final void r0(int i16) {
        int iJ0 = j0();
        com.tencent.mm.sdk.platformtools.r4.H(n0()).putInt(this.f186947d.v(), i16);
        androidx.recyclerview.widget.c2 adapter = ((WxRecyclerView) ((oh5.n) this.f187680n).getValue()).getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        TranslateControllerView translateControllerView = this.f187678i;
        if (translateControllerView == null) {
            kotlin.jvm.internal.o.o("controllerView");
            throw null;
        }
        translateControllerView.setLanguageText(k0());
        if (iJ0 == i16 || i16 == -1) {
            return;
        }
        if (this.f187687u.length() > 0) {
            LoadableTextView loadableTextView = this.f187679m;
            if (loadableTextView == null) {
                kotlin.jvm.internal.o.o("resultTv");
                throw null;
            }
            loadableTextView.setLoading(true);
            q0(nj.f187857e);
            p0(this.f187687u);
        }
    }

    public final void s0(boolean z16) {
        q0(nj.f187856d);
        if (z16) {
            u0();
            return;
        }
        AnimSizeRelativeLayout animSizeRelativeLayout = this.f187676g;
        if (animSizeRelativeLayout != null) {
            animSizeRelativeLayout.setVisibility(8);
        } else {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
    }

    public void u0() {
        AnimSizeRelativeLayout animSizeRelativeLayout = this.f187676g;
        if (animSizeRelativeLayout == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        iw4.l lVar = animSizeRelativeLayout.sizeAnimController;
        if (lVar.f274849b.getVisibility() == 8) {
            return;
        }
        lVar.c(lVar.f274855h, 0, true, new iw4.k(lVar));
    }

    public final void v0() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TranslateWhileWriteComponent", "tryShowRoot(): Translate While Write try show root", null);
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        ha4.v.f260367a = string;
        if (j0() == -1) {
            if (kotlin.jvm.internal.o.b(com.tencent.mm.sdk.platformtools.d9.f182035a, "zh_CN") || kotlin.jvm.internal.o.b(com.tencent.mm.sdk.platformtools.d9.f182035a, "zh_HK") || kotlin.jvm.internal.o.b(com.tencent.mm.sdk.platformtools.d9.f182035a, "zh_TW")) {
                r0(2);
            } else {
                r0(0);
            }
        }
        if (this.f187687u.length() == 0) {
            q0(nj.f187856d);
        }
        w0();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        AnimSizeRelativeLayout animSizeRelativeLayout = this.f187676g;
        if (animSizeRelativeLayout != null) {
            animSizeRelativeLayout.postDelayed(new dk(this), 500L);
        } else {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
    }

    public void w0() {
        if (j0() == -1) {
            return;
        }
        AnimSizeRelativeLayout animSizeRelativeLayout = this.f187676g;
        if (animSizeRelativeLayout == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        iw4.l lVar = animSizeRelativeLayout.sizeAnimController;
        View view = lVar.f274849b;
        if (view.getVisibility() == 0) {
            return;
        }
        View view2 = lVar.f274849b;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/anim/content/SizeAnimController", "requestVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/anim/content/SizeAnimController", "requestVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.requestLayout();
    }
}
