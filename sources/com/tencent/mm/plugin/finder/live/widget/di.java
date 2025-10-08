package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveWrapContentViewPager;
import com.tencent.mm.plugin.finder.view.FinderLiveVisitorFansRightView;
import com.tencent.mm.plugin.finder.view.FinderLiveVisitorFansTaskView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.jp1;

/* loaded from: classes3.dex */
public final class di extends z7 implements View.OnClickListener {
    public final TextView A;
    public final FinderLiveVisitorFansTaskView B;
    public final FinderLiveVisitorFansRightView C;
    public final od2.p3 D;
    public final View E;
    public final TextView F;
    public final View G;
    public final oh5.g H;
    public final FinderLiveWrapContentViewPager I;

    /* renamed from: J, reason: collision with root package name */
    public final TabLayout f111574J;
    public final oh5.g K;

    /* renamed from: h, reason: collision with root package name */
    public di5.a f111575h;

    /* renamed from: i, reason: collision with root package name */
    public di5.a f111576i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.v1 f111577m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f111578n;

    /* renamed from: o, reason: collision with root package name */
    public final int f111579o;

    /* renamed from: p, reason: collision with root package name */
    public final View f111580p;

    /* renamed from: q, reason: collision with root package name */
    public final View f111581q;

    /* renamed from: r, reason: collision with root package name */
    public final LiveBottomSheetPanel f111582r;

    /* renamed from: s, reason: collision with root package name */
    public final View f111583s;

    /* renamed from: t, reason: collision with root package name */
    public final View f111584t;

    /* renamed from: u, reason: collision with root package name */
    public final TextView f111585u;

    /* renamed from: v, reason: collision with root package name */
    public final ImageView f111586v;

    /* renamed from: w, reason: collision with root package name */
    public final NestedScrollView f111587w;

    /* renamed from: x, reason: collision with root package name */
    public final ProgressBar f111588x;

    /* renamed from: y, reason: collision with root package name */
    public final TextView f111589y;

    /* renamed from: z, reason: collision with root package name */
    public final TextView f111590z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public di(Context context) throws Resources.NotFoundException {
        float height;
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        boolean z16 = context.getResources().getConfiguration().orientation == 2;
        this.f111578n = z16;
        if (z16) {
            float height2 = getHEIGHT();
            float width = getWIDTH();
            height = (height2 > width ? width : height2) - com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.f36518cz);
        } else {
            height = getHEIGHT() * (x52.nl.f420402a.n() / 100.0f);
        }
        this.f111579o = (int) height;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.aqp, (ViewGroup) this, true);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f111580p = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.dr5);
        this.f111581q = viewFindViewById;
        LiveBottomSheetPanel liveBottomSheetPanel = (LiveBottomSheetPanel) viewInflate.findViewById(R.id.dr6);
        this.f111582r = liveBottomSheetPanel;
        View viewFindViewById2 = liveBottomSheetPanel.findViewById(R.id.dr9);
        this.f111583s = viewFindViewById2;
        View viewFindViewById3 = liveBottomSheetPanel.findViewById(R.id.f40886dr2);
        this.f111584t = viewFindViewById3;
        this.f111585u = (TextView) liveBottomSheetPanel.findViewById(R.id.f40888dr4);
        this.f111586v = (ImageView) liveBottomSheetPanel.findViewById(R.id.f40887dr3);
        ImageView imageView = (ImageView) liveBottomSheetPanel.findViewById(R.id.dr7);
        this.f111587w = (NestedScrollView) liveBottomSheetPanel.findViewById(R.id.dra);
        this.f111588x = (ProgressBar) liveBottomSheetPanel.findViewById(R.id.dr_);
        this.f111589y = (TextView) liveBottomSheetPanel.findViewById(R.id.dsk);
        this.f111590z = (TextView) liveBottomSheetPanel.findViewById(R.id.drp);
        this.A = (TextView) liveBottomSheetPanel.findViewById(R.id.dsp);
        this.B = new FinderLiveVisitorFansTaskView(context);
        this.C = new FinderLiveVisitorFansRightView(context);
        od2.p3 p3Var = new od2.p3();
        this.D = p3Var;
        View viewFindViewById4 = viewInflate.findViewById(R.id.qle);
        this.E = viewFindViewById4;
        this.F = (TextView) viewInflate.findViewById(R.id.qpz);
        View viewFindViewById5 = viewInflate.findViewById(R.id.qqc);
        this.G = viewFindViewById5;
        this.H = oh5.h.a(yh.f113696d);
        FinderLiveWrapContentViewPager finderLiveWrapContentViewPager = (FinderLiveWrapContentViewPager) liveBottomSheetPanel.findViewById(R.id.ecx);
        finderLiveWrapContentViewPager.setAdapter(p3Var);
        finderLiveWrapContentViewPager.addOnPageChangeListener(new ci(finderLiveWrapContentViewPager));
        this.I = finderLiveWrapContentViewPager;
        this.f111574J = (TabLayout) liveBottomSheetPanel.findViewById(R.id.f41033ed0);
        this.K = oh5.h.a(xh.f113633d);
        viewFindViewById.setOnClickListener(this);
        viewFindViewById2.setOnClickListener(this);
        viewFindViewById3.setOnClickListener(this);
        imageView.setOnClickListener(this);
        viewFindViewById5.setOnClickListener(this);
        viewFindViewById4.setOnClickListener(this);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFansTaskWidget", "init isLand:" + z16, null);
    }

    private final com.tencent.mm.sdk.platformtools.r4 getMmkv() {
        return (com.tencent.mm.sdk.platformtools.r4) ((oh5.n) this.K).getValue();
    }

    private final com.tencent.mm.sdk.platformtools.r4 getNotifyMmkv() {
        return (com.tencent.mm.sdk.platformtools.r4) ((oh5.n) this.H).getValue();
    }

    private final void setTitle(tb2.e eVar) {
        String str;
        b32.g gVar = b32.h.f11556a;
        if (eVar == null || (str = ((zd2.v0) eVar.a(zd2.v0.class)).f444185n) == null) {
            str = "";
        }
        b32.s1 s1VarB = gVar.b(str);
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarA = p1Var.a();
        oe2.w wVar = new oe2.w(s1VarB != null ? s1VarB.getAvatarUrl() : "", null, 2, null);
        ImageView titleIcon = this.f111586v;
        kotlin.jvm.internal.o.f(titleIcon, "titleIcon");
        dVarA.c(wVar, titleIcon, p1Var.h(oe2.o1.f319029h));
        this.f111585u.setText("");
        ViewParent parent = this.f111585u.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) parent;
        int measuredWidth = viewGroup.getMeasuredWidth();
        int childCount = viewGroup.getChildCount();
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = viewGroup.getChildAt(i17);
            if (!kotlin.jvm.internal.o.b(childAt, this.f111585u)) {
                int measuredWidth2 = i16 + childAt.getMeasuredWidth();
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                i16 = measuredWidth2 + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
            }
        }
        int i18 = measuredWidth - i16;
        if (i18 > 0) {
            this.f111585u.setMaxWidth(i18);
        } else {
            this.f111585u.setMaxWidth((int) (com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).x - com.tencent.mm.sdk.platformtools.a3.f181964e.getDimensionPixelOffset(R.dimen.f36487c6)));
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFansTaskWidget", "setTitle parentWidth:" + measuredWidth + ",sibleWidth:" + i16 + ",titleTvMaxWidth:" + i18 + ",set maxWidth:" + this.f111585u.getMaxWidth(), null);
        TextView textView = this.f111585u;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = this.f111580p.getContext();
        Context context2 = this.f111580p.getContext();
        Object[] objArr = new Object[1];
        objArr[0] = s1VarB != null ? s1VarB.G0() : "";
        String string = context2.getString(R.string.ddp, objArr);
        float textSize = this.f111585u.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, string, textSize));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.z7
    public void a(com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        super.a(basePlugin);
        LiveBottomSheetPanel liveBottomSheetPanel = this.f111582r;
        liveBottomSheetPanel.getLayoutParams().height = this.f111579o;
        liveBottomSheetPanel.setOnVisibilityListener(new wh(this));
    }

    public final void b() {
        com.tencent.mm.ui.widget.dialog.v1 v1Var = this.f111577m;
        if (v1Var != null) {
            v1Var.o();
        }
        this.f111577m = null;
        this.f111582r.setTranslationY(0.0f);
    }

    public final void c(boolean z16) {
        String str;
        tb2.e eVarS0;
        jp1 jp1Var;
        com.tencent.mm.plugin.finder.live.plugin.i basePlugin = getBasePlugin();
        setTitle(basePlugin != null ? basePlugin.S0() : null);
        this.f111587w.setVisibility(8);
        this.f111588x.setVisibility(0);
        com.tencent.mm.plugin.finder.live.plugin.i basePlugin2 = getBasePlugin();
        long j16 = (basePlugin2 == null || (jp1Var = ((zd2.x0) basePlugin2.P0(zd2.x0.class)).f444317q) == null) ? 0L : jp1Var.getLong(0);
        com.tencent.mm.plugin.finder.live.plugin.i basePlugin3 = getBasePlugin();
        long j17 = basePlugin3 != null ? ((zd2.x0) basePlugin3.P0(zd2.x0.class)).f444313m : 0L;
        com.tencent.mm.plugin.finder.live.plugin.i basePlugin4 = getBasePlugin();
        com.tencent.mm.protobuf.g gVarB = com.tencent.mm.protobuf.g.b(basePlugin4 != null ? ((zd2.x0) basePlugin4.P0(zd2.x0.class)).f444314n : null);
        com.tencent.mm.plugin.finder.live.plugin.i basePlugin5 = getBasePlugin();
        if (basePlugin5 == null || (eVarS0 = basePlugin5.S0()) == null || (str = ((zd2.v0) eVarS0.a(zd2.v0.class)).f444185n) == null) {
            str = "";
        }
        String str2 = str;
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ma5.g gVarS = new i62.m(str2, gVarB, j16, j17, np2.c.e(context), null).j().s(new vh(this, z16));
        if (getContext() != null && (getContext() instanceof MMActivity)) {
            Context context2 = getContext();
            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            gVarS.m((MMActivity) context2);
        }
        View view = this.f111580p;
        com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(view.getContext());
        this.f111582r.setShowing(true);
        md2.k4.f304092a.Q2(view);
        if (this.f111578n) {
            this.f111581q.getLayoutParams().height = 0;
        }
        v1Var.B.addView(view, 0, new FrameLayout.LayoutParams(-1, -1));
        v1Var.a();
        v1Var.q();
        this.f111577m = v1Var;
    }

    public final com.tencent.mm.ui.widget.dialog.v1 getBottomSheet() {
        return this.f111577m;
    }

    public final di5.a getFansGroupClickListener() {
        return this.f111576i;
    }

    public final di5.a getHelpIconClickListener() {
        return this.f111575h;
    }

    public final boolean getWasNotifySettingGuideShown() {
        return getMmkv().getBoolean("wasNotifySettingGuideShown", false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        com.tencent.mm.plugin.finder.live.plugin.i basePlugin;
        tb2.e eVarS0;
        n82.b bVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveFansTaskWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        boolean z16 = false;
        if ((numValueOf != null && numValueOf.intValue() == R.id.dr5) || (numValueOf != null && numValueOf.intValue() == R.id.dr9)) {
            b();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.f40886dr2) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - q52.i.f333220a < 500) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
                z16 = true;
            }
            q52.i.f333220a = jCurrentTimeMillis;
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFansTaskWidget", "fast click fans_group!", null);
                ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansTaskWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0.Jc((yc2.p0) mVarC, yc2.y3.f434715r, null, null, 6, null);
            di5.a aVar = this.f111576i;
            if (aVar != null) {
                aVar.invoke();
            }
        } else if (numValueOf != null && numValueOf.intValue() == R.id.dr7) {
            di5.a aVar2 = this.f111575h;
            if (aVar2 != null) {
                aVar2.invoke();
            }
        } else if (numValueOf != null && numValueOf.intValue() == R.id.qle && (basePlugin = getBasePlugin()) != null && (eVarS0 = basePlugin.S0()) != null && (bVar = eVarS0.f363005i) != null) {
            kotlinx.coroutines.l.d(bVar, null, null, new zh(this, null), 3, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansTaskWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public final void setBottomSheet(com.tencent.mm.ui.widget.dialog.v1 v1Var) {
        this.f111577m = v1Var;
    }

    public final void setFansGroupClickListener(di5.a aVar) {
        this.f111576i = aVar;
    }

    public final void setHelpIconClickListener(di5.a aVar) {
        this.f111575h = aVar;
    }

    public final void setWasNotifySettingGuideShown(boolean z16) {
        getMmkv().putBoolean("wasNotifySettingGuideShown", z16);
    }
}
