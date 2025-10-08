package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import wq4.al2;
import wq4.ay1;
import wq4.dy3;
import wq4.u52;

/* loaded from: classes3.dex */
public final class wc extends e {
    public int A;
    public boolean B;
    public int C;
    public MMPAGView D;
    public Drawable E;
    public final oh5.g F;
    public final oh5.g G;

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f108850p;

    /* renamed from: q, reason: collision with root package name */
    public ImageView f108851q;

    /* renamed from: r, reason: collision with root package name */
    public View f108852r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f108853s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f108854t;

    /* renamed from: u, reason: collision with root package name */
    public WeImageView f108855u;

    /* renamed from: v, reason: collision with root package name */
    public TextView f108856v;

    /* renamed from: w, reason: collision with root package name */
    public ViewGroup f108857w;

    /* renamed from: x, reason: collision with root package name */
    public View f108858x;

    /* renamed from: y, reason: collision with root package name */
    public TextView f108859y;

    /* renamed from: z, reason: collision with root package name */
    public dy3 f108860z;

    /* JADX WARN: Illegal instructions before constructor call */
    public wc(ViewGroup root, aj0.c statusMonitor, al2 al2Var, int i16, kotlin.jvm.internal.i iVar) {
        al2Var = (i16 & 4) != 0 ? null : al2Var;
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        super(root, statusMonitor, al2Var);
        this.f108850p = statusMonitor;
        this.F = oh5.h.a(new nc(this));
        this.G = oh5.h.a(new sc(this));
    }

    public static final void B1(wc wcVar, boolean z16) {
        TextView textView = wcVar.f108854t;
        if (textView == null || kotlin.jvm.internal.o.b(textView.getTag(), Boolean.valueOf(z16))) {
            return;
        }
        ViewGroup viewGroup = wcVar.f3734d;
        if (z16) {
            textView.setTextColor(viewGroup.getContext().getResources().getColor(R.color.f35393an));
            com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        } else {
            textView.setTextColor(viewGroup.getContext().getResources().getColor(R.color.BW_100_Alpha_0_8));
            com.tencent.mm.ui.oj.q0(textView.getPaint());
        }
        textView.setTag(Boolean.valueOf(z16));
    }

    public static final void s1(wc wcVar) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        View view = wcVar.f108858x;
        if (view != null) {
            MMPAGView mMPAGView = wcVar.D;
            if (mMPAGView != null && (layoutParams3 = mMPAGView.getLayoutParams()) != null) {
                layoutParams3.width = view.getMeasuredWidth() + ud2.c1.f372194a.f();
            }
            MMPAGView mMPAGView2 = wcVar.D;
            if (mMPAGView2 != null) {
                mMPAGView2.requestLayout();
            }
            StringBuilder sb6 = new StringBuilder("showFreeTimeOverWarning costInnerContainer size:");
            sb6.append(view.getMeasuredWidth());
            sb6.append('-');
            sb6.append(view.getMeasuredHeight());
            sb6.append(",freeTimeOverPag:");
            MMPAGView mMPAGView3 = wcVar.D;
            sb6.append((mMPAGView3 == null || (layoutParams2 = mMPAGView3.getLayoutParams()) == null) ? null : Integer.valueOf(layoutParams2.width));
            sb6.append('-');
            MMPAGView mMPAGView4 = wcVar.D;
            sb6.append((mMPAGView4 == null || (layoutParams = mMPAGView4.getLayoutParams()) == null) ? null : Integer.valueOf(layoutParams.height));
            sb6.append('!');
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveChargePayLazyPlugin", sb6.toString(), null);
        }
    }

    public static final void t1(wc wcVar) throws JSONException {
        ay1 ay1VarC3 = ((zd2.g0) wcVar.P0(zd2.g0.class)).C3();
        if (ay1VarC3 != null && ay1VarC3.getInteger(0) == 2) {
            hd.b(wcVar, true);
            return;
        }
        long j16 = ((zd2.x0) wcVar.P0(zd2.x0.class)).f444317q.getLong(0);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveChargePayPluginEx", "#payForLiveV2 liveId=" + j16, null);
        ld2.u.n(wcVar, null, null, new gd(wcVar, j16, null), 3, null);
    }

    public static void y1(wc wcVar, dy3 freeTimeInfo, boolean z16, boolean z17, int i16, Object obj) throws JSONException, Resources.NotFoundException {
        boolean z18 = (i16 & 2) != 0 ? true : z16;
        boolean z19 = (i16 & 4) != 0 ? false : z17;
        wcVar.getClass();
        kotlin.jvm.internal.o.g(freeTimeInfo, "freeTimeInfo");
        boolean zV0 = wcVar.v0();
        wcVar.f108860z = freeTimeInfo;
        ay1 ay1VarC3 = ((zd2.g0) wcVar.P0(zd2.g0.class)).C3();
        wcVar.A = ay1VarC3 != null ? ay1VarC3.getInteger(4) : 0;
        ViewGroup viewGroup = wcVar.f3734d;
        wcVar.f108851q = (ImageView) viewGroup.findViewById(R.id.hkq);
        wcVar.f108852r = viewGroup.findViewById(R.id.f40289bf0);
        wcVar.f108853s = (TextView) viewGroup.findViewById(R.id.bfk);
        TextView textView = (TextView) viewGroup.findViewById(R.id.f41550ge3);
        h12.f fVar = h12.f.f257991a;
        Context context = textView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        h12.f.a(fVar, context, textView, 15.0f, 0.0f, 8, null);
        wcVar.f108854t = textView;
        wcVar.f108855u = (WeImageView) viewGroup.findViewById(R.id.f40294bf5);
        TextView textView2 = (TextView) viewGroup.findViewById(R.id.bf6);
        Context context2 = textView2.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        h12.f.a(fVar, context2, textView2, 15.0f, 0.0f, 8, null);
        wcVar.f108856v = textView2;
        j42.n.b(textView2, false);
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(R.id.f40293bf4);
        wcVar.f108857w = viewGroup2;
        if (viewGroup2 != null) {
            viewGroup2.setOnClickListener(new pc(wcVar));
        }
        TextView textView3 = (TextView) viewGroup.findViewById(R.id.bf8);
        Context context3 = textView3.getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        h12.f.a(fVar, context3, textView3, 15.0f, 0.0f, 8, null);
        wcVar.f108859y = textView3;
        wcVar.f108858x = viewGroup.findViewById(R.id.bf7);
        MMPAGView mMPAGView = (MMPAGView) viewGroup.findViewById(R.id.o7r);
        s65.k2 k2Var = s65.k2.f352543a;
        s65.i2[] i2VarArr = s65.i2.f352507d;
        mMPAGView.o(x52.nl.f420402a.a(s65.x5.G));
        AssetManager assets = mMPAGView.getContext().getAssets();
        kotlin.jvm.internal.o.f(assets, "getAssets(...)");
        mMPAGView.k(assets, "finder_live_charge_free_time_over.pag");
        mMPAGView.setRepeatCount(0);
        if (!zV0) {
            mMPAGView.setScaleMode(1);
        }
        wcVar.D = mMPAGView;
        if (zd2.g0.E3((zd2.g0) wcVar.P0(zd2.g0.class), null, 1, null) && !zV0) {
            ld2.u.n(wcVar, null, null, new qc(wcVar, null), 3, null);
        } else if (!zV0) {
            TextView textView4 = wcVar.f108854t;
            if (textView4 != null) {
                textView4.setTextSize(15.0f);
            }
            TextView textView5 = wcVar.f108854t;
            if (textView5 != null) {
                textView5.setAlpha(1.0f);
            }
            TextView textView6 = wcVar.f108853s;
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
            View view = wcVar.f108852r;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveChargePayLazyPlugin", "initView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveChargePayLazyPlugin", "initView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        wcVar.w1(true);
        wcVar.z1(false, false);
        wcVar.A1();
        if (z19 && zV0) {
            md2.k4.f304092a.f(wcVar, false);
        }
        if (z18) {
            viewGroup.setAlpha(0.0f);
            viewGroup.animate().alpha(1.0f).start();
        }
        wcVar.K0(0);
        ViewGroup viewGroup3 = wcVar.f108857w;
        boolean z26 = ((zd2.v0) wcVar.P0(zd2.v0.class)).V1 == 2;
        long j16 = ((zd2.x0) wcVar.P0(zd2.x0.class)).f444313m;
        if (viewGroup3 != null) {
            s65.a1.h(viewGroup3, new yc2.w0(z26, j16));
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveChargePayLazyPlugin", "show freeTomeToWatch:" + qd2.a.f335566a.r(freeTimeInfo) + ",isLandscape:" + zV0 + ",purchasePrice:" + wcVar.A, null);
    }

    public final void A1() throws Resources.NotFoundException {
        int integer;
        String string;
        int integer2;
        String string2;
        int iV1 = v1();
        ViewGroup viewGroup = this.f3734d;
        if (iV1 <= 0) {
            B1(this, true);
            if (zd2.g0.E3((zd2.g0) P0(zd2.g0.class), null, 1, null) || v0()) {
                TextView textView = this.f108854t;
                if (textView == null) {
                    return;
                }
                textView.setVisibility(8);
                return;
            }
            TextView textView2 = this.f108854t;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            TextView textView3 = this.f108854t;
            if (textView3 == null) {
                return;
            }
            textView3.setText(viewGroup.getContext().getResources().getString(R.string.d8y));
            return;
        }
        if (v1() >= 60) {
            if (v0() && this.C == 3) {
                TextView textView4 = this.f108854t;
                if (textView4 == null) {
                    return;
                }
                textView4.setVisibility(8);
                return;
            }
            B1(this, false);
            TextView textView5 = this.f108854t;
            if (textView5 != null) {
                textView5.setVisibility(0);
            }
            u52 u52Var = ((zd2.g0) P0(zd2.g0.class)).f443784m;
            int integer3 = u52Var != null ? u52Var.getInteger(3) : 0;
            TextView textView6 = this.f108854t;
            if (textView6 == null) {
                return;
            }
            if (integer3 > 0) {
                string = viewGroup.getContext().getResources().getString(R.string.dfv, qp4.m1.d(viewGroup.getContext().getResources().getString(R.string.dfs), integer3));
            } else {
                Resources resources = viewGroup.getContext().getResources();
                Object[] objArr = new Object[1];
                l62.c cVar = l62.c.f296145a;
                Context context = viewGroup.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                dy3 dy3Var = this.f108860z;
                if (dy3Var != null) {
                    integer = dy3Var.getInteger(2);
                } else {
                    u52 u52Var2 = ((zd2.g0) P0(zd2.g0.class)).f443784m;
                    integer = u52Var2 != null ? u52Var2.getInteger(1) : 0;
                }
                objArr[0] = cVar.b(context, integer);
                string = resources.getString(R.string.dft, objArr);
            }
            textView6.setText(string);
            return;
        }
        if (v0() && this.C == 3) {
            TextView textView7 = this.f108854t;
            if (textView7 == null) {
                return;
            }
            textView7.setVisibility(8);
            return;
        }
        B1(this, false);
        TextView textView8 = this.f108854t;
        if (textView8 != null) {
            textView8.setVisibility(0);
        }
        u52 u52Var3 = ((zd2.g0) P0(zd2.g0.class)).f443784m;
        int integer4 = u52Var3 != null ? u52Var3.getInteger(3) : 0;
        TextView textView9 = this.f108854t;
        if (textView9 == null) {
            return;
        }
        if (integer4 > 0) {
            string2 = v0() ? viewGroup.getContext().getResources().getString(R.string.dfv, qp4.m1.d(viewGroup.getContext().getResources().getString(R.string.dfs), integer4)) : viewGroup.getContext().getResources().getString(R.string.dfw, qp4.m1.d(viewGroup.getContext().getResources().getString(R.string.dfs), integer4), Integer.valueOf(v1()));
        } else if (v0()) {
            string2 = viewGroup.getContext().getResources().getString(R.string.dfy, Integer.valueOf(v1()));
        } else {
            Resources resources2 = viewGroup.getContext().getResources();
            Object[] objArr2 = new Object[2];
            l62.c cVar2 = l62.c.f296145a;
            Context context2 = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            dy3 dy3Var2 = this.f108860z;
            if (dy3Var2 != null) {
                integer2 = dy3Var2.getInteger(2);
            } else {
                u52 u52Var4 = ((zd2.g0) P0(zd2.g0.class)).f443784m;
                integer2 = u52Var4 != null ? u52Var4.getInteger(1) : 0;
            }
            objArr2[0] = cVar2.b(context2, integer2);
            objArr2[1] = Integer.valueOf(v1());
            string2 = resources2.getString(R.string.dfu, objArr2);
        }
        textView9.setText(string2);
    }

    public final void C1(int i16) {
        TextView textView;
        this.C = i16;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveChargePayLazyPlugin", "update payStatus:" + i16, null);
        int i17 = this.C;
        ViewGroup viewGroup = this.f3734d;
        if (i17 != 1) {
            if (i17 != 2) {
                if (i17 == 3 && (textView = this.f108859y) != null) {
                    textView.setText(viewGroup.getContext().getResources().getString(R.string.d9t));
                    return;
                }
                return;
            }
            TextView textView2 = this.f108859y;
            if (textView2 == null) {
                return;
            }
            textView2.setText(viewGroup.getContext().getResources().getString(R.string.d9r));
            return;
        }
        if (zd2.g0.E3((zd2.g0) P0(zd2.g0.class), null, 1, null)) {
            TextView textView3 = this.f108859y;
            if (textView3 == null) {
                return;
            }
            textView3.setText(viewGroup.getContext().getResources().getString(R.string.d9s));
            return;
        }
        TextView textView4 = this.f108859y;
        if (textView4 == null) {
            return;
        }
        textView4.setText(viewGroup.getContext().getResources().getString(R.string.d9r));
    }

    public final void D1(dy3 info) {
        kotlin.jvm.internal.o.g(info, "info");
        this.f108860z = info;
        ((zd2.g0) P0(zd2.g0.class)).f443785n = info.getInteger(1);
        if (this.B) {
            if (info.getInteger(1) <= 0 && !Z0()) {
                w1(false);
                aj0.c.e(this.f108850p, aj0.b.I4, null, 2, null);
            }
            z1(false, false);
            A1();
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveChargePayLazyPlugin", "updateTimer " + qd2.a.f335566a.r(info) + " finish:" + Z0(), null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        View view;
        ViewTreeObserver viewTreeObserver;
        View view2 = this.f108858x;
        if (view2 != null) {
            view2.removeCallbacks((Runnable) ((oh5.n) this.G).getValue());
        }
        MMPAGView mMPAGView = this.D;
        if (mMPAGView != null) {
            mMPAGView.n();
        }
        if (this.D != null && (view = this.f108858x) != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnGlobalLayoutListener((mc) ((oh5.n) this.F).getValue());
        }
        MMPAGView mMPAGView2 = this.D;
        if (mMPAGView2 == null) {
            return;
        }
        mMPAGView2.setVisibility(8);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 == 1 || ((zd2.v0) P0(zd2.v0.class)).V1 == 2;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final void u1() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveChargePayLazyPlugin", "finishCountDown freeTimeInfo:" + this.f108860z, null);
        dy3 dy3Var = this.f108860z;
        if (dy3Var != null) {
            D1(dy3Var);
        }
    }

    public final int v1() {
        dy3 dy3Var = this.f108860z;
        if (dy3Var != null) {
            return dy3Var.getInteger(1);
        }
        return 0;
    }

    public final void w1(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveChargePayLazyPlugin", "enableCountDown:" + z16, null);
        this.B = z16;
    }

    public final void x1(boolean z16) {
        if (z16) {
            WeImageView weImageView = this.f108855u;
            if (weImageView != null) {
                weImageView.setVisibility(0);
            }
            TextView textView = this.f108856v;
            if (textView == null) {
                return;
            }
            textView.setVisibility(0);
            return;
        }
        WeImageView weImageView2 = this.f108855u;
        if (weImageView2 != null) {
            weImageView2.setVisibility(8);
        }
        TextView textView2 = this.f108856v;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(8);
    }

    public final void z1(boolean z16, boolean z17) throws JSONException, Resources.NotFoundException {
        ViewTreeObserver viewTreeObserver;
        View view;
        TextView textView = this.f108856v;
        if (textView != null) {
            textView.setText(String.valueOf(this.A));
        }
        if (z16) {
            View view2 = this.f108858x;
            if (view2 != null) {
                if (!(this.C != 3)) {
                    view2 = null;
                }
                if (view2 != null) {
                    C1(3);
                    x1(false);
                    if (v0()) {
                        A1();
                    } else {
                        View view3 = this.f108858x;
                        Object tag = view3 != null ? view3.getTag() : null;
                        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveChargePayLazyPlugin", "foldCostLayout layoutFolded:" + bool + '!', null);
                        Boolean bool2 = Boolean.TRUE;
                        if (!kotlin.jvm.internal.o.b(bool, bool2) && (view = this.f108858x) != null) {
                            int width = view.getWidth();
                            WeImageView weImageView = this.f108855u;
                            int width2 = width - (weImageView != null ? weImageView.getWidth() : 0);
                            TextView textView2 = this.f108856v;
                            int width3 = width2 - (textView2 != null ? textView2.getWidth() : 0);
                            md2.j4 j4Var = md2.j4.f304079a;
                            md2.j4.k(j4Var, view, width, width3, 150L, null, 16, null);
                            view.setTag(bool2);
                            MMPAGView mMPAGView = this.D;
                            if (mMPAGView != null) {
                                ud2.c1 c1Var = ud2.c1.f372194a;
                                md2.j4.k(j4Var, mMPAGView, width + c1Var.f(), width3 + c1Var.f(), 150L, null, 16, null);
                            }
                        }
                    }
                    view2.postDelayed((Runnable) ((oh5.n) this.G).getValue(), 10000L);
                    yc2.x0.f434680a.c(true, ((zd2.v0) P0(zd2.v0.class)).V1 == 2, ((zd2.x0) P0(zd2.x0.class)).f444313m);
                    return;
                }
                return;
            }
            return;
        }
        int iV1 = v1();
        ViewGroup viewGroup = this.f3734d;
        if (iV1 <= 0 && !zd2.g0.E3((zd2.g0) P0(zd2.g0.class), null, 1, null)) {
            if (z17) {
                C1(2);
                x1(true);
                if (v0()) {
                    A1();
                    return;
                } else {
                    viewGroup.post(new uc(this));
                    return;
                }
            }
            if (this.C != 3) {
                C1(2);
            }
            View view4 = this.f108858x;
            if (view4 != null) {
                view4.postDelayed(new vc(this, view4), 100L);
                return;
            }
            return;
        }
        MMPAGView mMPAGView2 = this.D;
        if (mMPAGView2 != null && mMPAGView2.f()) {
            z = true;
        }
        if (z) {
            MMPAGView mMPAGView3 = this.D;
            if (mMPAGView3 != null) {
                mMPAGView3.n();
            }
            MMPAGView mMPAGView4 = this.D;
            if (mMPAGView4 != null) {
                mMPAGView4.setVisibility(8);
            }
            View view5 = this.f108858x;
            if (view5 != null && (viewTreeObserver = view5.getViewTreeObserver()) != null) {
                viewTreeObserver.removeOnGlobalLayoutListener((mc) ((oh5.n) this.F).getValue());
            }
            if (v0()) {
                ViewGroup viewGroup2 = this.f108857w;
                if (viewGroup2 != null) {
                    Drawable drawable = this.E;
                    if (drawable == null) {
                        drawable = viewGroup.getContext().getResources().getDrawable(R.drawable.a1g);
                    }
                    viewGroup2.setBackground(drawable);
                }
            } else {
                View view6 = this.f108858x;
                if (view6 != null) {
                    Drawable drawable2 = this.E;
                    if (drawable2 == null) {
                        drawable2 = viewGroup.getContext().getResources().getDrawable(R.drawable.a1g);
                    }
                    view6.setBackground(drawable2);
                }
            }
        }
        if (!z17) {
            if (this.C != 3) {
                C1(1);
            }
        } else {
            C1(1);
            x1(true);
            if (v0()) {
                A1();
            } else {
                viewGroup.post(new uc(this));
            }
        }
    }
}
