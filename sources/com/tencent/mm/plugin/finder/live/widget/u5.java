package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class u5 extends d0 implements View.OnClickListener, SeekBar.OnSeekBarChangeListener {
    public final tb2.e H;
    public final p62.j0 I;

    /* renamed from: J, reason: collision with root package name */
    public final p62.k0 f113276J;
    public final String K;
    public final int L;
    public View M;
    public View N;
    public View P;
    public View Q;
    public View R;
    public View S;
    public View T;
    public View U;
    public AppBarLayout V;
    public boolean W;
    public int X;
    public View Y;
    public SeekBar Z;

    /* renamed from: l1, reason: collision with root package name */
    public final o55.r f113277l1;

    /* renamed from: p0, reason: collision with root package name */
    public TextView f113278p0;

    /* renamed from: p1, reason: collision with root package name */
    public final int[] f113279p1;

    /* renamed from: x0, reason: collision with root package name */
    public ProgressBar f113280x0;

    /* renamed from: y0, reason: collision with root package name */
    public WxRecyclerView f113281y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u5(Context context, tb2.e liveData, p62.j0 j0Var, p62.k0 k0Var) {
        super(context, false, null, 0.75f, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        this.H = liveData;
        this.I = j0Var;
        this.f113276J = k0Var;
        this.K = "FinderLiveAnchorMusicViewCallback";
        this.L = 1;
        this.f113277l1 = new o55.r(context);
        this.f113279p1 = new int[2];
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        com.tencent.mm.sdk.platformtools.m2.j(this.K, "initView", null);
        this.M = rootView.findViewById(R.id.elx);
        rootView.setOnClickListener(this);
        View viewFindViewById = rootView.findViewById(R.id.fcp);
        this.N = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(this);
        }
        this.P = rootView.findViewById(R.id.jxw);
        View viewFindViewById2 = rootView.findViewById(R.id.jg_);
        this.Q = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(this);
        }
        View viewFindViewById3 = rootView.findViewById(R.id.f43756p85);
        this.R = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(this);
        }
        View viewFindViewById4 = rootView.findViewById(R.id.f39425l9);
        this.S = viewFindViewById4;
        if (viewFindViewById4 != null) {
            viewFindViewById4.setOnClickListener(this);
        }
        this.T = rootView.findViewById(R.id.jyx);
        com.tencent.mm.ui.oj.o0(((TextView) rootView.findViewById(R.id.qg8)).getPaint(), 0.8f);
        TextView textView = (TextView) rootView.findViewById(R.id.jyv);
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        this.U = rootView.findViewById(R.id.jyd);
        AppBarLayout appBarLayout = (AppBarLayout) rootView.findViewById(R.id.k0r);
        this.V = appBarLayout;
        if (appBarLayout != null) {
            appBarLayout.a(new n5(this, appBarLayout));
            androidx.coordinatorlayout.widget.c cVar = new androidx.coordinatorlayout.widget.c(-1, -2);
            Context context = appBarLayout.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            cVar.b(new FinderLiveMusicScrollViewBehavior(context, null));
            appBarLayout.setLayoutParams(cVar);
        }
        this.Y = rootView.findViewById(R.id.k0s);
        this.Z = (SeekBar) rootView.findViewById(R.id.k0t);
        this.f113278p0 = (TextView) rootView.findViewById(R.id.k0u);
        SeekBar seekBar = this.Z;
        tb2.e eVar = this.H;
        if (seekBar != null) {
            seekBar.setProgress(((zd2.v0) eVar.a(zd2.v0.class)).f444249x4 ? 5 : ((zd2.v0) eVar.a(zd2.v0.class)).f444242w4);
        }
        p62.j0 j0Var = this.I;
        if (j0Var != null) {
            SeekBar seekBar2 = this.Z;
            ((p62.p1) j0Var).n(seekBar2 != null ? seekBar2.getProgress() : ((zd2.v0) eVar.a(zd2.v0.class)).f444242w4, false);
        }
        SeekBar seekBar3 = this.Z;
        if (seekBar3 != null) {
            seekBar3.setOnSeekBarChangeListener(this);
        }
        View viewFindViewById5 = rootView.findViewById(R.id.elr);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        WxRecyclerView wxRecyclerView = new c6((ViewGroup) viewFindViewById5, j0Var, null, new o5(this)).f111411e;
        this.f113281y0 = wxRecyclerView;
        if (wxRecyclerView != null) {
            wxRecyclerView.P(new p5(this));
        }
        this.f113280x0 = (ProgressBar) rootView.findViewById(R.id.jz9);
        View view = this.Y;
        SeekBar seekBar4 = this.Z;
        if (view != null && seekBar4 != null) {
            md2.k4 k4Var = md2.k4.f304092a;
            view.setOnTouchListener(new md2.f3(seekBar4, ((Number) ((oh5.n) md2.k4.f304098g).getValue()).intValue()));
        }
        if (!md2.k4.f304092a.Z1(this.f111497e)) {
            rootView.post(new q5(this, rootView));
        }
        od2.l lVar = j0Var != null ? ((p62.p1) j0Var).f325036i : null;
        WxRecyclerView wxRecyclerView2 = this.f113281y0;
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.setAdapter(lVar);
            wxRecyclerView2.setLayoutManager(new LinearLayoutManager(wxRecyclerView2.getContext()));
        }
        SeekBar seekBar5 = this.Z;
        if (seekBar5 == null) {
            return;
        }
        seekBar5.setContentDescription(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ewj));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public boolean D() {
        return true;
    }

    public final void Q(boolean z16) {
        this.W = false;
        this.X = 2;
        View view = this.R;
        if (view != null) {
            view.setBackground(null);
        }
        AppBarLayout appBarLayout = this.V;
        if (appBarLayout != null) {
            appBarLayout.d(false, z16, true);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.amk;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException, Resources.NotFoundException {
        y5 y5Var;
        k72.m mVar;
        androidx.recyclerview.widget.c2 adapter;
        y5 y5Var2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicContentWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        boolean z16 = false;
        p62.k0 k0Var = this.f113276J;
        if (numValueOf != null && numValueOf.intValue() == R.id.ely) {
            d0.h(this, false, 1, null);
            if (k0Var != null && (y5Var2 = ((p62.q1) k0Var).f325073m) != null) {
                y5Var2.S(false, null);
            }
        } else if (numValueOf != null && numValueOf.intValue() == R.id.fcp) {
            d0.h(this, false, 1, null);
        } else {
            if ((numValueOf != null && numValueOf.intValue() == R.id.jyv) || (numValueOf != null && numValueOf.intValue() == R.id.f39425l9)) {
                z16 = true;
            }
            p62.a4 a4Var = p62.a4.f324613a;
            tb2.e eVar = this.H;
            if (z16) {
                p62.j0 j0Var = this.I;
                if (j0Var != null && (mVar = (k72.m) ((p62.p1) j0Var).f325034g.T0(k72.m.class)) != null) {
                    h7 h7Var = mVar.f286821m;
                    if (h7Var != null) {
                        d0.J(h7Var, null, false, 0, 7, null);
                        WxRecyclerView wxRecyclerView = h7Var.N;
                        if (wxRecyclerView != null && (adapter = wxRecyclerView.getAdapter()) != null) {
                            adapter.notifyDataSetChanged();
                        }
                        if (h7Var.W) {
                            ViewPager viewPager = h7Var.R;
                            if (viewPager == null) {
                                kotlin.jvm.internal.o.o("viewPager");
                                throw null;
                            }
                            h7Var.U(viewPager.getCurrentItem());
                        }
                    }
                }
                boolean zW4 = ((zd2.v0) eVar.a(zd2.v0.class)).W4();
                yc2.q2[] q2VarArr = yc2.q2.f434343d;
                a4Var.a(zW4, 1, "0");
            } else if (numValueOf != null && numValueOf.intValue() == R.id.jg_) {
                if (k0Var != null && (y5Var = ((p62.q1) k0Var).f325073m) != null) {
                    y5Var.S(true, this);
                }
                boolean zW42 = ((zd2.v0) eVar.a(zd2.v0.class)).W4();
                yc2.q2[] q2VarArr2 = yc2.q2.f434343d;
                a4Var.a(zW42, 5, "0");
            } else if (numValueOf != null && numValueOf.intValue() == R.id.f43756p85) {
                com.tencent.mm.sdk.platformtools.m2.j(this.K, "doVolumeAction appBarVisible:" + this.W + ", volumeState:" + this.X, null);
                if (this.W) {
                    Q(true);
                } else {
                    this.W = true;
                    this.X = 1;
                    AppBarLayout appBarLayout = this.V;
                    if (appBarLayout != null) {
                        appBarLayout.d(true, true, true);
                    }
                    View view2 = this.R;
                    if (view2 != null) {
                        view2.setBackground(this.f111497e.getResources().getDrawable(R.drawable.f38560a80));
                    }
                    TextView textView = this.f113278p0;
                    if (textView != null) {
                        SeekBar seekBar = this.Z;
                        textView.setText(seekBar != null ? Integer.valueOf(seekBar.getProgress()).toString() : null);
                    }
                }
                boolean zW43 = ((zd2.v0) eVar.a(zd2.v0.class)).W4();
                yc2.q2[] q2VarArr3 = yc2.q2.f434343d;
                a4Var.a(zW43, 3, "0");
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicContentWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.K, "onProgressChanged progress:" + i16 + ",fromUser:" + z16, null);
        p62.j0 j0Var = this.I;
        if (j0Var != null) {
            ((p62.p1) j0Var).n(i16, true);
        }
        TextView textView = this.f113278p0;
        if (textView == null) {
            return;
        }
        textView.setText(String.valueOf(i16));
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        StringBuilder sb6 = new StringBuilder("onStopTrackingTouch inMiniVolumeState:");
        tb2.e eVar = this.H;
        sb6.append(((zd2.v0) eVar.a(zd2.v0.class)).f444249x4);
        sb6.append(", recoveryVolume:");
        sb6.append(((zd2.v0) eVar.a(zd2.v0.class)).f444242w4);
        sb6.append(", progress:");
        sb6.append(seekBar != null ? Integer.valueOf(seekBar.getProgress()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(this.K, sb6.toString(), null);
        ((zd2.v0) eVar.a(zd2.v0.class)).f444249x4 = false;
        zd2.v0 v0Var = (zd2.v0) eVar.a(zd2.v0.class);
        if (seekBar != null) {
            v0Var.f444242w4 = seekBar.getProgress();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int q() {
        return 8;
    }
}
