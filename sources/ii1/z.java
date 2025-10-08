package ii1;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.ui.floatball.FloatBallLiveList;
import com.tencent.mm.plugin.ball.view.ContentFloatBallCollapseView;
import com.tencent.mm.plugin.ball.view.ContentFloatBallRecyclerView;
import com.tencent.mm.plugin.ball.view.ContentFloatBallView;
import com.tencent.mm.plugin.ball.view.FloatBackgroundView;
import com.tencent.mm.plugin.ball.view.FloatBallRoundCornerFrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.i2;
import com.tencent.mm.ui.tools.j2;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import com.tencent.mm.view.shadow.layout.WxShadowLinearLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import ji1.g0;
import ph5.c0;
import rd5.t0;
import rd5.u0;
import zh1.b0;

/* loaded from: classes13.dex */
public final class z implements androidx.lifecycle.y, b0, a0 {
    public static boolean B;
    public static final Interpolator C = j2.a(i2.EASE);
    public static final Interpolator D = j2.a(i2.EASE_IN_OUT);
    public int A;

    /* renamed from: d, reason: collision with root package name */
    public ContentFloatBallRecyclerView f270241d;

    /* renamed from: e, reason: collision with root package name */
    public FloatBackgroundView f270242e;

    /* renamed from: f, reason: collision with root package name */
    public ContentFloatBallView f270243f;

    /* renamed from: g, reason: collision with root package name */
    public int f270244g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f270245h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f270246i;

    /* renamed from: m, reason: collision with root package name */
    public int f270247m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f270248n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f270249o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f270250p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f270251q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f270252r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f270253s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f270254t;

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f270255u;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f270256v;

    /* renamed from: w, reason: collision with root package name */
    public int f270257w;

    /* renamed from: x, reason: collision with root package name */
    public int f270258x;

    /* renamed from: y, reason: collision with root package name */
    public int f270259y;

    /* renamed from: z, reason: collision with root package name */
    public int f270260z;

    public z(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f270246i = new ArrayList();
        this.f270248n = oh5.h.a(o.f270227d);
        this.f270251q = oh5.h.a(n.f270226d);
        this.f270252r = oh5.h.a(new u(this));
        this.f270253s = oh5.h.a(new t(this));
        this.f270254t = oh5.h.a(new c(this));
        this.f270255u = oh5.h.a(new s(context, this));
        this.f270256v = oh5.h.a(new x(this));
        this.f270257w = -1;
        this.f270258x = -1;
        this.f270259y = -1;
        this.f270260z = -1;
    }

    public static final void c(z zVar) {
        RecyclerView.LayoutManager layoutManager;
        ContentFloatBallRecyclerView contentFloatBallRecyclerView = zVar.f270241d;
        RecyclerView.LayoutManager layoutManager2 = contentFloatBallRecyclerView != null ? contentFloatBallRecyclerView.getLayoutManager() : null;
        LinearLayoutManager linearLayoutManager = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
        if (linearLayoutManager == null) {
            return;
        }
        int itemCount = linearLayoutManager.getItemCount();
        for (int i16 = 0; i16 < itemCount; i16++) {
            ContentFloatBallRecyclerView contentFloatBallRecyclerView2 = zVar.f270241d;
            View viewFindViewByPosition = (contentFloatBallRecyclerView2 == null || (layoutManager = contentFloatBallRecyclerView2.getLayoutManager()) == null) ? null : layoutManager.findViewByPosition(i16);
            if (viewFindViewByPosition == null) {
                m2.e("MicroMsg.FloatBall.FloatBallRecyclerViewHelperV2", "checkResetAllItem itemView is null", null);
            } else {
                ContentFloatBallRecyclerView contentFloatBallRecyclerView3 = zVar.f270241d;
                h3 h3VarL0 = contentFloatBallRecyclerView3 != null ? contentFloatBallRecyclerView3.l0(viewFindViewByPosition) : null;
                if (h3VarL0 instanceof ei1.b) {
                    ei1.b bVar = (ei1.b) h3VarL0;
                    bVar.v();
                    WxShadowLinearLayout wxShadowLinearLayout = bVar.f221529n;
                    wxShadowLinearLayout.setPivotX(0.0f);
                    wxShadowLinearLayout.setPivotY(0.0f);
                    wxShadowLinearLayout.setScaleX(1.0f);
                    wxShadowLinearLayout.setScaleY(1.0f);
                    wxShadowLinearLayout.setAlpha(1.0f);
                    wxShadowLinearLayout.setTranslationX(0.0f);
                    wxShadowLinearLayout.setTranslationY(0.0f);
                    View view = bVar.f221535t;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Float.valueOf(0.0f));
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ball/convert/FloatBallViewHolder", "reset", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view.setAlpha(((Float) arrayList.get(0)).floatValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/ball/convert/FloatBallViewHolder", "reset", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                }
            }
        }
    }

    @Override // zh1.b0
    public void D(List ballInfoList, BallInfo ballInfo) {
        kotlin.jvm.internal.o.g(ballInfoList, "ballInfoList");
        m2.j("MicroMsg.FloatBall.FloatBallRecyclerViewHelperV2", "onFloatBallInfoChanged ballInfoList size: " + ballInfoList.size() + ", lastShowSize: " + this.f270247m, null);
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        for (Object obj : ballInfoList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            BallInfo ballInfo2 = (BallInfo) obj;
            m2.j("MicroMsg.FloatBall.FloatBallRecyclerViewHelperV2", "getData info type: " + ballInfo2.f87634d + ", key: " + ballInfo2.f87637g + ", name: " + ballInfo2.f87651x, null);
            if (!ballInfo2.f87633J) {
                arrayList.add(new a(ballInfo2, i16));
            }
            i16 = i17;
        }
        ArrayList arrayList2 = this.f270246i;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (!this.f270249o) {
            l();
        }
        u();
        if (B) {
            return;
        }
        u0 u0Var = t0.f344539d;
        v vVar = new v(this);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(vVar, 200L, false);
    }

    public final int d(int i16, boolean z16, int i17) {
        return z16 ? ((i17 - 1) - i16) * ji1.c0.f280157i : (-i16) * ji1.c0.f280157i;
    }

    public int e() {
        return this.f270246i.size();
    }

    public final WxLinearLayoutManager f() {
        return (WxLinearLayoutManager) ((oh5.n) this.f270255u).getValue();
    }

    public final View g(View view) {
        if (view != null) {
            return view.findViewById(R.id.f40059sf2);
        }
        return null;
    }

    @Override // androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        return (androidx.lifecycle.b0) ((oh5.n) this.f270253s).getValue();
    }

    public final void h() {
        ContentFloatBallView contentFloatBallView = this.f270243f;
        if (contentFloatBallView != null) {
            this.f270244g = this.f270249o ? contentFloatBallView.m(contentFloatBallView.w()) : contentFloatBallView.n(contentFloatBallView.w());
        }
    }

    public boolean i() {
        ContentFloatBallRecyclerView contentFloatBallRecyclerView = this.f270241d;
        RecyclerView.LayoutManager layoutManager = contentFloatBallRecyclerView != null ? contentFloatBallRecyclerView.getLayoutManager() : null;
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return false;
        }
        int iW = linearLayoutManager.w();
        this.f270257w = iW;
        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iW);
        if (viewFindViewByPosition == null) {
            return false;
        }
        viewFindViewByPosition.getLeft();
        ContentFloatBallView contentFloatBallView = this.f270243f;
        this.f270260z = contentFloatBallView != null ? contentFloatBallView.m(false) : 0;
        h();
        return true;
    }

    public boolean j() {
        ContentFloatBallRecyclerView contentFloatBallRecyclerView = this.f270241d;
        RecyclerView.LayoutManager layoutManager = contentFloatBallRecyclerView != null ? contentFloatBallRecyclerView.getLayoutManager() : null;
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return false;
        }
        int iY = linearLayoutManager.y();
        this.f270258x = iY;
        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iY);
        if (viewFindViewByPosition == null) {
            return false;
        }
        viewFindViewByPosition.getRight();
        ContentFloatBallView contentFloatBallView = this.f270243f;
        this.f270259y = contentFloatBallView != null ? contentFloatBallView.n(false) : 0;
        h();
        return true;
    }

    public void k() {
        this.f270257w = -1;
        this.f270258x = -1;
        this.f270259y = -1;
        this.f270260z = -1;
        this.A = 0;
    }

    public final void l() {
        ArrayList arrayList = this.f270246i;
        kotlin.jvm.internal.o.g(arrayList, "<this>");
        Collections.reverse(arrayList);
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            a aVar = (a) next;
            m2.j("MicroMsg.FloatBall.FloatBallRecyclerViewHelperV2", "reverseShowList index: " + i16 + ", item: " + aVar.f270188d.f87651x, null);
            aVar.f270189e = i16;
            i16 = i17;
        }
    }

    public void m(boolean z16) {
        m2.j("MicroMsg.FloatBall.FloatBallRecyclerViewHelperV2", "setExpandFlag isExpand: " + z16, null);
        B = z16;
    }

    public final void n(boolean z16, boolean z17, float f16, float f17, boolean z18) {
        ContentFloatBallView contentFloatBallView = this.f270243f;
        if (contentFloatBallView != null) {
            if (!z17) {
                f16 = 0.0f;
            }
            contentFloatBallView.L(z17, z16, f17, z18, Float.valueOf(f16));
        }
    }

    public final void o(boolean z16, View view, int i16, int i17, float f16, float f17, boolean z17) {
        if (view == null) {
            return;
        }
        ContentFloatBallRecyclerView contentFloatBallRecyclerView = this.f270241d;
        ViewGroup.LayoutParams layoutParams = null;
        h3 h3VarL0 = contentFloatBallRecyclerView != null ? contentFloatBallRecyclerView.l0(view) : null;
        if (h3VarL0 instanceof ei1.b) {
            ei1.b bVar = (ei1.b) h3VarL0;
            if (z17) {
                bVar.v();
                return;
            }
            WxShadowLinearLayout wxShadowLinearLayout = bVar.f221529n;
            if (!(z16 && i16 == i17 - 1) && (z16 || i16 != 0)) {
                wxShadowLinearLayout.setAlpha(1.0f);
                bVar.v();
                return;
            }
            float f18 = b.f270191e;
            int i18 = (int) ((ContentFloatBallCollapseView.f87968q * f17) + ((1 - f17) * f18));
            int i19 = (int) (ContentFloatBallCollapseView.f87969r * f17);
            RoundCornerRelativeLayout roundCornerRelativeLayout = bVar.f221531p;
            g0.e(roundCornerRelativeLayout, i18, i19);
            FloatBallRoundCornerFrameLayout floatBallRoundCornerFrameLayout = bVar.f221532q;
            g0.e(floatBallRoundCornerFrameLayout, i18, i19);
            ViewGroup.LayoutParams layoutParams2 = roundCornerRelativeLayout.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = null;
            } else if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                int i26 = (int) f18;
                if (z16) {
                    ((RelativeLayout.LayoutParams) layoutParams2).setMargins(i26, i26, (int) (f18 * f17), i26);
                } else {
                    ((RelativeLayout.LayoutParams) layoutParams2).setMargins((int) (f18 * f17), i26, i26, i26);
                }
            }
            roundCornerRelativeLayout.setLayoutParams(layoutParams2);
            ViewGroup.LayoutParams layoutParams3 = floatBallRoundCornerFrameLayout.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = null;
            } else if (layoutParams3 instanceof RelativeLayout.LayoutParams) {
                int i27 = (int) f18;
                if (z16) {
                    ((RelativeLayout.LayoutParams) layoutParams3).setMargins(i27, i27, (int) (f18 * f17), i27);
                } else {
                    ((RelativeLayout.LayoutParams) layoutParams3).setMargins((int) (f18 * f17), i27, i27, i27);
                }
            }
            floatBallRoundCornerFrameLayout.setLayoutParams(layoutParams3);
            RelativeLayout relativeLayout = bVar.f221534s;
            relativeLayout.setAlpha(f16);
            if (f16 >= 0.5f) {
                wxShadowLinearLayout.setAlpha(Math.max(0.0f, Math.min(1.0f - ((f16 - 0.8f) / 0.2f), 1.0f)));
            }
            if (relativeLayout.getVisibility() != 0) {
                relativeLayout.setVisibility(0);
            }
            if (!kotlin.jvm.internal.o.b(bVar.f221536u, Boolean.valueOf(z16))) {
                bVar.f221536u = Boolean.valueOf(z16);
                bVar.x(relativeLayout, z16);
                bVar.x(roundCornerRelativeLayout, z16);
                bVar.x(floatBallRoundCornerFrameLayout, z16);
                WeImageView weImageView = bVar.f221533r;
                ViewGroup.LayoutParams layoutParams4 = weImageView.getLayoutParams();
                if (layoutParams4 != null) {
                    if (layoutParams4 instanceof RelativeLayout.LayoutParams) {
                        if (z16) {
                            RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) layoutParams4;
                            layoutParams5.removeRule(18);
                            layoutParams5.addRule(19, R.id.sez);
                        } else {
                            RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams4;
                            layoutParams6.removeRule(19);
                            layoutParams6.addRule(18, R.id.sez);
                        }
                    }
                    layoutParams = layoutParams4;
                }
                weImageView.setLayoutParams(layoutParams);
            }
            bVar.w();
        }
    }

    public void p(boolean z16) {
        m2.j("MicroMsg.FloatBall.FloatBallRecyclerViewHelperV2", "updateDockLeftForDrawingOrder isDockLeft: " + z16, null);
        this.f270249o = z16;
        ((FloatBallLiveList) ((oh5.n) this.f270252r).getValue()).getClass();
    }

    public final void q(boolean z16, float f16) {
        FloatBackgroundView floatBackgroundView;
        if (!z16) {
            FloatBackgroundView floatBackgroundView2 = this.f270242e;
            if (!((floatBackgroundView2 == null || floatBackgroundView2.getF88023e()) ? false : true) || (floatBackgroundView = this.f270242e) == null) {
                return;
            }
            floatBackgroundView.a(false);
            return;
        }
        FloatBackgroundView floatBackgroundView3 = this.f270242e;
        if (floatBackgroundView3 != null) {
            floatBackgroundView3.a(true);
        }
        FloatBackgroundView floatBackgroundView4 = this.f270242e;
        if (floatBackgroundView4 == null || floatBackgroundView4.f88023e) {
            return;
        }
        floatBackgroundView4.setAlpha(f16);
    }

    public final void r(boolean z16, View view, int i16, int i17, float f16, boolean z17) {
        View viewFindViewById = view != null ? view.findViewById(R.id.f40058sf1) : null;
        if (z16) {
            float fMax = Math.max(0.0f, Math.min(1.0f, ((i17 - i16) - 1) * 0.25f));
            float f17 = fMax + (f16 * (0.0f - fMax));
            if (viewFindViewById == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(f17));
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/ball/ui/floatball/FloatBallRecyclerViewHelperV2", "updateItemMaskAlpha", "(ZLandroid/view/View;IIFZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewFindViewById.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/ball/ui/floatball/FloatBallRecyclerViewHelperV2", "updateItemMaskAlpha", "(ZLandroid/view/View;IIFZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            return;
        }
        float fMax2 = Math.max(0.0f, Math.min(1.0f, i16 * 0.25f));
        float f18 = fMax2 + (f16 * (0.0f - fMax2));
        if (viewFindViewById == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Float.valueOf(f18));
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/ball/ui/floatball/FloatBallRecyclerViewHelperV2", "updateItemMaskAlpha", "(ZLandroid/view/View;IIFZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewFindViewById.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/ball/ui/floatball/FloatBallRecyclerViewHelperV2", "updateItemMaskAlpha", "(ZLandroid/view/View;IIFZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    public final void s(View view, float f16) {
        if (view != null) {
            view.setPivotX(0.0f);
            view.setPivotY(view.getHeight() / 2.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ball/ui/floatball/FloatBallRecyclerViewHelperV2", "updateItemTransX", "(Landroid/view/View;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/ball/ui/floatball/FloatBallRecyclerViewHelperV2", "updateItemTransX", "(Landroid/view/View;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setTranslationX(f16);
            view.setTranslationY(0.0f);
        }
    }

    public final void t(float f16, boolean z16) {
        if (z16) {
            ContentFloatBallView contentFloatBallView = this.f270243f;
            if (contentFloatBallView != null) {
                contentFloatBallView.V(f16);
                return;
            }
            return;
        }
        ContentFloatBallView contentFloatBallView2 = this.f270243f;
        if (contentFloatBallView2 != null) {
            contentFloatBallView2.V(1.0f);
        }
    }

    public final void u() {
        StringBuilder sb6 = new StringBuilder("updateShowData isExpanded ");
        sb6.append(B);
        sb6.append(", showSize: ");
        ArrayList arrayList = this.f270246i;
        sb6.append(arrayList.size());
        sb6.append(", lastShowSize: ");
        sb6.append(this.f270247m);
        m2.j("MicroMsg.FloatBall.FloatBallRecyclerViewHelperV2", sb6.toString(), null);
        this.f270247m = arrayList.size();
        ((FloatBallLiveList) ((oh5.n) this.f270252r).getValue()).x(new y(this));
    }
}
