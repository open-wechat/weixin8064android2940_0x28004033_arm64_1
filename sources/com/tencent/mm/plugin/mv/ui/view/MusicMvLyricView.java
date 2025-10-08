package com.tencent.mm.plugin.mv.ui.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.transition.AutoTransition;
import com.tencent.mapsdk.internal.km;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Future;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001:\b=>?@AB\u0013CB!\u0012\u0006\u00106\u001a\u000205\u0012\b\u00108\u001a\u0004\u0018\u000107\u0012\u0006\u00109\u001a\u00020\u0004\u00a2\u0006\u0004\b:\u0010;B\u0019\b\u0016\u0012\u0006\u00106\u001a\u000205\u0012\u0006\u00108\u001a\u000207\u00a2\u0006\u0004\b:\u0010<J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bR$\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u001a\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001e\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010-\u001a\u00020\"8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b*\u0010$\u001a\u0004\b+\u0010&\"\u0004\b,\u0010(R\"\u00104\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103\u00a8\u0006D"}, d2 = {"Lcom/tencent/mm/plugin/mv/ui/view/MusicMvLyricView;", "Landroid/widget/RelativeLayout;", "Landroidx/transition/AutoTransition;", "getTransition", "", "visibility", "Loh5/f0;", "setVisibility", "Lda3/h1;", "lyricObj", "setLyricObj", "Lcom/tencent/mm/view/recyclerview/WxRecyclerView;", "d", "Lcom/tencent/mm/view/recyclerview/WxRecyclerView;", "getLyricRv", "()Lcom/tencent/mm/view/recyclerview/WxRecyclerView;", "setLyricRv", "(Lcom/tencent/mm/view/recyclerview/WxRecyclerView;)V", "lyricRv", "Lcom/tencent/mm/plugin/mv/ui/view/z2;", "t", "Lcom/tencent/mm/plugin/mv/ui/view/z2;", "getEventListener", "()Lcom/tencent/mm/plugin/mv/ui/view/z2;", "setEventListener", "(Lcom/tencent/mm/plugin/mv/ui/view/z2;)V", "eventListener", "", "B", "Z", "isShowLyricPrelude", "()Z", "setShowLyricPrelude", "(Z)V", "", "F", "[I", "getFirstVisibleItemPos", "()[I", "setFirstVisibleItemPos", "([I)V", "firstVisibleItemPos", "G", "getLastVisibleItemPos", "setLastVisibleItemPos", "lastVisibleItemPos", "H", "I", "getShowPreludeLenNum", "()I", "setShowPreludeLenNum", "(I)V", "showPreludeLenNum", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "com/tencent/mm/plugin/mv/ui/view/r2", "com/tencent/mm/plugin/mv/ui/view/s2", "com/tencent/mm/plugin/mv/ui/view/u2", "com/tencent/mm/plugin/mv/ui/view/v2", "com/tencent/mm/plugin/mv/ui/view/w2", "com/tencent/mm/plugin/mv/ui/view/y2", "com/tencent/mm/plugin/mv/ui/view/a3", "plugin-mv_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class MusicMvLyricView extends RelativeLayout {
    public static final int I = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 20);

    /* renamed from: J */
    public static final int f142868J = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, km.f31538e);
    public static final int K = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 24);
    public static final float L = 0.4f;
    public long A;

    /* renamed from: B, reason: from kotlin metadata */
    public boolean isShowLyricPrelude;
    public boolean C;
    public Future D;
    public androidx.recyclerview.widget.l1 E;

    /* renamed from: F, reason: from kotlin metadata */
    public int[] firstVisibleItemPos;

    /* renamed from: G, reason: from kotlin metadata */
    public int[] lastVisibleItemPos;

    /* renamed from: H, reason: from kotlin metadata */
    public int showPreludeLenNum;

    /* renamed from: d, reason: from kotlin metadata */
    public WxRecyclerView lyricRv;

    /* renamed from: e */
    public WxRecyclerAdapter f142870e;

    /* renamed from: f */
    public LinearLayoutManager f142871f;

    /* renamed from: g */
    public final View f142872g;

    /* renamed from: h */
    public LinearLayout f142873h;

    /* renamed from: i */
    public TextView f142874i;

    /* renamed from: m */
    public TextView f142875m;

    /* renamed from: n */
    public MMRoundCornerImageView f142876n;

    /* renamed from: o */
    public final FrameLayout f142877o;

    /* renamed from: p */
    public final LyricFadeLayout f142878p;

    /* renamed from: q */
    public final AccelerateDecelerateInterpolator f142879q;

    /* renamed from: r */
    public da3.h1 f142880r;

    /* renamed from: s */
    public final List f142881s;

    /* renamed from: t, reason: from kotlin metadata */
    public z2 eventListener;

    /* renamed from: u */
    public int f142883u;

    /* renamed from: v */
    public boolean f142884v;

    /* renamed from: w */
    public final a3 f142885w;

    /* renamed from: x */
    public boolean f142886x;

    /* renamed from: y */
    public boolean f142887y;

    /* renamed from: z */
    public boolean f142888z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicMvLyricView(Context context, AttributeSet attributeSet, int i16) {
        View viewFindViewById;
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        ArrayList arrayList = new ArrayList();
        this.f142879q = new AccelerateDecelerateInterpolator();
        this.f142881s = new ArrayList();
        this.f142883u = -1;
        this.f142885w = new a3(null, null, null, 7, null);
        this.f142886x = true;
        this.C = true;
        this.firstVisibleItemPos = new int[2];
        this.lastVisibleItemPos = new int[2];
        h3 h3Var = new h3(this);
        View viewInflate = View.inflate(context, R.layout.c50, this);
        this.f142872g = viewInflate;
        View viewFindViewById2 = findViewById(R.id.j7l);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f142878p = (LyricFadeLayout) viewFindViewById2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicMvCommentView", "prepareViews", null);
        this.f142870e = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.mv.ui.view.MusicMvLyricView$prepareViews$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicMvCommentView", "getItemConvert, type:" + type, null);
                return new y2(this.this$0);
            }
        }, arrayList, true);
        WxRecyclerView wxRecyclerView = viewInflate != null ? (WxRecyclerView) viewInflate.findViewById(R.id.j7r) : null;
        this.lyricRv = wxRecyclerView;
        if (wxRecyclerView != null) {
            wxRecyclerView.setAdapter(this.f142870e);
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, false);
        this.f142871f = linearLayoutManager;
        WxRecyclerView wxRecyclerView2 = this.lyricRv;
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.setLayoutManager(linearLayoutManager);
        }
        WxRecyclerView wxRecyclerView3 = this.lyricRv;
        if (wxRecyclerView3 != null) {
            Context context2 = getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            WxRecyclerView wxRecyclerView4 = this.lyricRv;
            kotlin.jvm.internal.o.d(wxRecyclerView4);
            wxRecyclerView3.N(new a0(context2, wxRecyclerView4));
        }
        WxRecyclerView wxRecyclerView5 = this.lyricRv;
        if (wxRecyclerView5 != null) {
            wxRecyclerView5.f(h3Var);
        }
        WxRecyclerAdapter wxRecyclerAdapter = this.f142870e;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.f20416o = new f3(this);
        }
        if (viewInflate != null && (viewFindViewById = viewInflate.findViewById(R.id.aae)) != null) {
            viewFindViewById.setOnClickListener(new g3(this));
        }
        setTag(this);
        View viewFindViewById3 = findViewById(R.id.ndi);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f142873h = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.ndp);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f142874i = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.mye);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f142875m = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.cl7);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f142876n = (MMRoundCornerImageView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.mx1);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f142877o = (FrameLayout) viewFindViewById7;
        this.f142873h.setOnClickListener(new q2(this));
        this.f142874i.setTextColor(-1);
        setClickable(true);
    }

    public static final void a(MusicMvLyricView musicMvLyricView) {
        musicMvLyricView.f142886x = !musicMvLyricView.f142886x;
        StringBuilder sb6 = new StringBuilder("translateViewMode: current view mode is: ");
        sb6.append(musicMvLyricView.f142886x ? "small" : "big");
        sb6.append(" mode");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicMvCommentView", sb6.toString(), null);
        WxRecyclerView wxRecyclerView = musicMvLyricView.lyricRv;
        if (wxRecyclerView != null) {
            wxRecyclerView.e1();
        }
        if (musicMvLyricView.f142886x) {
            musicMvLyricView.e();
        } else {
            n5.g1.c(n5.j0.b(musicMvLyricView.f142877o, R.layout.c59, musicMvLyricView.getContext()), musicMvLyricView.getTransition());
            z2 z2Var = musicMvLyricView.eventListener;
            if (z2Var != null) {
                ((com.tencent.mm.plugin.mv.ui.uic.j1) z2Var).a(false);
            }
            z2 z2Var2 = musicMvLyricView.eventListener;
            if (z2Var2 != null) {
                com.tencent.mm.plugin.mv.ui.uic.s1.D3(((com.tencent.mm.plugin.mv.ui.uic.j1) z2Var2).f142399a, 52);
            }
            musicMvLyricView.f();
        }
        musicMvLyricView.C = true;
        musicMvLyricView.b();
    }

    private final AutoTransition getTransition() {
        AutoTransition autoTransition = new AutoTransition();
        autoTransition.W(R.id.ndi);
        autoTransition.Z(200L);
        autoTransition.a0(this.f142879q);
        return autoTransition;
    }

    public final void b() {
        View viewFindViewById = findViewById(R.id.ndi);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f142873h = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.ndp);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f142874i = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.mye);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f142875m = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.cl7);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f142876n = (MMRoundCornerImageView) viewFindViewById4;
        this.f142873h.setOnClickListener(new b3(this));
        TextView textView = this.f142874i;
        a3 a3Var = this.f142885w;
        textView.setText(a3Var.f142965a);
        this.f142875m.setText(a3Var.f142966b);
        String str = a3Var.f142967c;
        if (!(str == null || str.length() == 0)) {
            ij0.f fVar = new ij0.f();
            String _path = da3.i1.f209471a.b(str);
            kotlin.jvm.internal.o.g(_path, "_path");
            fVar.f270469c = _path;
            fVar.f270468b = true;
            fVar.f270467a = true;
            ij0.i iVarA = fVar.a();
            MMRoundCornerImageView mMRoundCornerImageView = this.f142876n;
            if (str != null && mMRoundCornerImageView != null) {
                fj0.e.f229622b.g(str, mMRoundCornerImageView, iVarA, new c3(str, mMRoundCornerImageView));
            }
        }
        if (this.f142886x) {
            return;
        }
        int dimensionPixelOffset = getResources().getDisplayMetrics().widthPixels - (getResources().getDimensionPixelOffset(R.dimen.cz) * 2);
        if (((int) this.f142874i.getPaint().measureText(a3Var.f142965a)) >= dimensionPixelOffset) {
            this.f142874i.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            this.f142874i.setSingleLine(true);
            this.f142874i.setSelected(true);
            this.f142874i.setFocusable(true);
        }
        String str2 = a3Var.f142966b;
        if (!(str2 == null || str2.length() == 0) && ((int) this.f142875m.getPaint().measureText(a3Var.f142966b)) >= dimensionPixelOffset) {
            this.f142875m.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            this.f142875m.setSingleLine(true);
            this.f142875m.setSelected(true);
            this.f142875m.setFocusable(true);
        }
        ViewGroup.LayoutParams layoutParams = this.f142876n.getLayoutParams();
        layoutParams.height = dimensionPixelOffset;
        layoutParams.width = dimensionPixelOffset;
        this.f142876n.setLayoutParams(layoutParams);
    }

    public final void c(int i16, int i17) {
        List data;
        w2 w2Var;
        List data2;
        w2 w2Var2;
        v2 v2Var = null;
        if (i16 >= 0) {
            WxRecyclerAdapter wxRecyclerAdapter = this.f142870e;
            v2 v2Var2 = (wxRecyclerAdapter == null || (data2 = wxRecyclerAdapter.getData()) == null || (w2Var2 = (w2) data2.get(i16)) == null) ? null : w2Var2.f143161d;
            if (v2Var2 != null) {
                v2Var2.f143151f = false;
            }
            WxRecyclerAdapter wxRecyclerAdapter2 = this.f142870e;
            if (wxRecyclerAdapter2 != null) {
                wxRecyclerAdapter2.notifyItemChanged(i16);
            }
        }
        if (!this.isShowLyricPrelude) {
            WxRecyclerAdapter wxRecyclerAdapter3 = this.f142870e;
            if (wxRecyclerAdapter3 != null && (data = wxRecyclerAdapter3.getData()) != null && (w2Var = (w2) data.get(i17)) != null) {
                v2Var = w2Var.f143161d;
            }
            if (v2Var != null) {
                v2Var.f143151f = true;
            }
        }
        WxRecyclerAdapter wxRecyclerAdapter4 = this.f142870e;
        if (wxRecyclerAdapter4 != null) {
            wxRecyclerAdapter4.notifyItemChanged(i17);
        }
    }

    public final void d(View view, float f16) {
        if (view == null) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, f16);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.addListener(new d3(this, view));
        objectAnimatorOfFloat.start();
    }

    public final void e() {
        n5.g1.c(n5.j0.b(this.f142877o, R.layout.c5_, getContext()), getTransition());
        z2 z2Var = this.eventListener;
        if (z2Var != null) {
            ((com.tencent.mm.plugin.mv.ui.uic.j1) z2Var).a(true);
        }
        z2 z2Var2 = this.eventListener;
        if (z2Var2 != null) {
            com.tencent.mm.plugin.mv.ui.uic.s1.D3(((com.tencent.mm.plugin.mv.ui.uic.j1) z2Var2).f142399a, 53);
        }
        g();
    }

    public final void f() {
        if (this.f142887y) {
            this.f142887y = false;
            WxRecyclerView wxRecyclerView = this.lyricRv;
            if (wxRecyclerView != null) {
                wxRecyclerView.setFadingEdgeLength(K);
            }
            this.f142878p.setFade(false);
        }
    }

    public final void g() {
        f();
        Future future = this.D;
        if (future != null) {
            future.cancel(false);
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        e3 e3Var = new e3(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        this.D = t0Var.z(e3Var, 2000L, false);
    }

    public final z2 getEventListener() {
        return this.eventListener;
    }

    public final int[] getFirstVisibleItemPos() {
        return this.firstVisibleItemPos;
    }

    public final int[] getLastVisibleItemPos() {
        return this.lastVisibleItemPos;
    }

    public final WxRecyclerView getLyricRv() {
        return this.lyricRv;
    }

    public final int getShowPreludeLenNum() {
        return this.showPreludeLenNum;
    }

    public final void h(int i16) {
        WxRecyclerView wxRecyclerView = this.lyricRv;
        if (wxRecyclerView != null) {
            wxRecyclerView.e1();
        }
        this.f142884v = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicMvCommentView", "scrollToCenterAndEnterImmersive :" + i16, null);
        int[] iArr = new int[2];
        WxRecyclerView wxRecyclerView2 = this.lyricRv;
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.getLocationInWindow(iArr);
        }
        int height = ((int) (getHeight() * L)) - iArr[1];
        LinearLayoutManager linearLayoutManager = this.f142871f;
        if (linearLayoutManager != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(height));
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/view/MusicMvLyricView", "scrollToCenterAndEnterImmersive", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/mv/ui/view/MusicMvLyricView", "scrollToCenterAndEnterImmersive", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
        g();
    }

    @Override // android.view.View
    public void onVisibilityChanged(View changedView, int i16) {
        kotlin.jvm.internal.o.g(changedView, "changedView");
        super.onVisibilityChanged(changedView, i16);
        if (kotlin.jvm.internal.o.b(changedView, this) && i16 == 8) {
            WxRecyclerView wxRecyclerView = this.lyricRv;
            androidx.recyclerview.widget.m2 m2VarA0 = wxRecyclerView != null ? wxRecyclerView.A0(0) : null;
            kotlin.jvm.internal.o.e(m2VarA0, "null cannot be cast to non-null type com.tencent.mm.plugin.mv.ui.view.LyricItemDecoration");
            a0 a0Var = (a0) m2VarA0;
            if (a0Var.f142957q) {
                com.tencent.mm.sdk.platformtools.m2.j(a0.f142946x, "stopAnim", null);
            }
            a0Var.f142957q = false;
            a0Var.f142948e.invalidate();
        }
    }

    public final void setEventListener(z2 z2Var) {
        this.eventListener = z2Var;
    }

    public final void setFirstVisibleItemPos(int[] iArr) {
        kotlin.jvm.internal.o.g(iArr, "<set-?>");
        this.firstVisibleItemPos = iArr;
    }

    public final void setLastVisibleItemPos(int[] iArr) {
        kotlin.jvm.internal.o.g(iArr, "<set-?>");
        this.lastVisibleItemPos = iArr;
    }

    public final void setLyricObj(da3.h1 h1Var) {
        List data;
        List data2;
        this.f142880r = h1Var;
        StringBuilder sb6 = new StringBuilder("sentenceSize:");
        sb6.append(h1Var != null ? Integer.valueOf(h1Var.e()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicMvCommentView", sb6.toString(), null);
        da3.h1 h1Var2 = this.f142880r;
        if (h1Var2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MusicMvCommentView", "null == lyricObj, maybe you not setLyricObj, check \uff01\uff01\uff01", null);
            return;
        }
        ArrayList arrayList = (ArrayList) this.f142881s;
        arrayList.clear();
        WxRecyclerAdapter wxRecyclerAdapter = this.f142870e;
        if (wxRecyclerAdapter != null && (data2 = wxRecyclerAdapter.getData()) != null) {
            data2.clear();
        }
        int iE = h1Var2.e();
        for (int i16 = 0; i16 < iE; i16++) {
            da3.f1 f1VarD = h1Var2.d(i16);
            kotlin.jvm.internal.o.f(f1VarD, "getSentence(...)");
            if (!f1VarD.a()) {
                long j16 = f1VarD.f209456a;
                String content = f1VarD.f209457b;
                kotlin.jvm.internal.o.f(content, "content");
                v2 v2Var = new v2(j16, content, false);
                w2 w2Var = new w2(v2Var);
                arrayList.add(v2Var);
                WxRecyclerAdapter wxRecyclerAdapter2 = this.f142870e;
                if (wxRecyclerAdapter2 != null && (data = wxRecyclerAdapter2.getData()) != null) {
                    data.add(w2Var);
                }
            }
        }
        WxRecyclerAdapter wxRecyclerAdapter3 = this.f142870e;
        if (wxRecyclerAdapter3 != null) {
            wxRecyclerAdapter3.notifyDataSetChanged();
        }
        this.A = 0L;
        WxRecyclerAdapter wxRecyclerAdapter4 = this.f142870e;
        kotlin.jvm.internal.o.d(wxRecyclerAdapter4);
        if (wxRecyclerAdapter4.getData().size() > 0) {
            WxRecyclerAdapter wxRecyclerAdapter5 = this.f142870e;
            kotlin.jvm.internal.o.d(wxRecyclerAdapter5);
            this.A = ((w2) wxRecyclerAdapter5.getData().get(0)).f143161d.f143149d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicMvCommentView", "preludeLen:" + this.A + " ms", null);
            WxRecyclerView wxRecyclerView = this.lyricRv;
            androidx.recyclerview.widget.m2 m2VarA0 = wxRecyclerView != null ? wxRecyclerView.A0(0) : null;
            kotlin.jvm.internal.o.e(m2VarA0, "null cannot be cast to non-null type com.tencent.mm.plugin.mv.ui.view.LyricItemDecoration");
            ((a0) m2VarA0).k(0L);
        }
    }

    public final void setLyricRv(WxRecyclerView wxRecyclerView) {
        this.lyricRv = wxRecyclerView;
    }

    public final void setShowLyricPrelude(boolean z16) {
        this.isShowLyricPrelude = z16;
    }

    public final void setShowPreludeLenNum(int i16) {
        this.showPreludeLenNum = i16;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        super.setVisibility(i16);
        if (i16 == 8) {
            this.f142884v = false;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MusicMvLyricView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
    }
}
