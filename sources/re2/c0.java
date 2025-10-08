package re2;

import android.animation.Animator;
import android.content.Context;
import android.content.res.AssetManager;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.wj;
import com.tencent.mm.view.MMPAGView;
import dz0.p7;
import dz0.w6;
import md2.j4;
import oe2.m1;
import oe2.p3;
import oe2.r4;
import pp2.f5;
import qe2.z2;
import s65.i2;
import s65.k2;
import s65.x5;
import v52.d5;
import wq4.a34;
import wq4.tr1;
import wq4.xr1;
import x52.nl;

/* loaded from: classes3.dex */
public final class c0 extends g62.a implements b {

    /* renamed from: g, reason: collision with root package name */
    public final boolean f344565g;

    /* renamed from: h, reason: collision with root package name */
    public final MMActivity f344566h;

    /* renamed from: i, reason: collision with root package name */
    public final a f344567i;

    /* renamed from: m, reason: collision with root package name */
    public final String f344568m;

    /* renamed from: n, reason: collision with root package name */
    public final String f344569n;

    /* renamed from: o, reason: collision with root package name */
    public MMPAGView f344570o;

    /* renamed from: p, reason: collision with root package name */
    public t f344571p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f344572q;

    /* renamed from: r, reason: collision with root package name */
    public Animator f344573r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f344574s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(boolean z16, View root, FrameBubbleContentLayout frameBubbleContentLayout, MMActivity activity, a aVar) {
        super(root, frameBubbleContentLayout);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f344565g = z16;
        this.f344566h = activity;
        this.f344567i = aVar;
        this.f344568m = "FinderLiveLotteryBubbleViewCallback" + hashCode();
        this.f344569n = "small_lottery_amin.pag";
        ((w6) ((f5) n0.c(f5.class))).Ze();
        this.f344572q = true;
        j4.f304079a.P("FinderLiveLotteryBubbleViewCallback");
        q().setTag(Float.valueOf(1.0f));
    }

    public final void A() {
        if (this.f344572q) {
            MMPAGView mMPAGView = this.f344570o;
            String str = this.f344568m;
            if (mMPAGView == null) {
                m2.j(str, "initSmallAnim create smallAnim!", null);
                Context context = q().getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                this.f344570o = new MMPAGView(context);
                k2 k2Var = k2.f352543a;
                i2[] i2VarArr = i2.f352507d;
                MMPAGView mMPAGView2 = this.f344570o;
                if (mMPAGView2 != null) {
                    mMPAGView2.o(nl.f420402a.a(x5.f352674b2));
                }
                t tVar = new t(this, this);
                this.f344571p = tVar;
                MMPAGView mMPAGView3 = this.f344570o;
                if (mMPAGView3 != null) {
                    mMPAGView3.a(tVar);
                }
            }
            FrameLayout frameLayoutZ = z();
            if (frameLayoutZ != null) {
                frameLayoutZ.setVisibility(0);
            }
            ImageView imageViewY = y();
            if (imageViewY != null) {
                imageViewY.setVisibility(4);
            }
            MMPAGView mMPAGView4 = this.f344570o;
            if (mMPAGView4 != null) {
                mMPAGView4.setTransitionName("pag_anim");
            }
            FrameLayout frameLayoutZ2 = z();
            if (frameLayoutZ2 != null && frameLayoutZ2.indexOfChild(this.f344570o) == -1) {
                m2.j(str, "initSmallAnim add smallAnim!", null);
                MMPAGView mMPAGView5 = this.f344570o;
                Object parent = mMPAGView5 != null ? mMPAGView5.getParent() : null;
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(this.f344570o);
                }
                FrameLayout frameLayoutZ3 = z();
                if (frameLayoutZ3 != null) {
                    frameLayoutZ3.removeAllViews();
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                MMPAGView mMPAGView6 = this.f344570o;
                if (mMPAGView6 != null) {
                    mMPAGView6.setLayoutParams(layoutParams);
                }
                MMPAGView mMPAGView7 = this.f344570o;
                if (mMPAGView7 != null) {
                    AssetManager assets = this.f344566h.getAssets();
                    kotlin.jvm.internal.o.f(assets, "getAssets(...)");
                    mMPAGView7.k(assets, this.f344569n);
                }
                FrameLayout frameLayoutZ4 = z();
                if (frameLayoutZ4 != null) {
                    frameLayoutZ4.addView(this.f344570o);
                }
            }
            if (!t()) {
                q().setTranslationY(-is4.a.f(a3.f181960a, R.dimen.f36550dv));
            }
            q().setTranslationX(0.0f);
            TextView textViewX = x();
            if (textViewX == null) {
                return;
            }
            wj.d(textViewX, 0);
        }
    }

    public void B(boolean z16) {
        if (z16 != this.f344574s) {
            m2.j(this.f344568m, "needResize :" + z16, null);
        }
        this.f344574s = z16;
        FrameLayout frameLayoutZ = z();
        boolean z17 = false;
        if (frameLayoutZ != null && frameLayoutZ.getVisibility() == 0) {
            z17 = true;
        }
        if (z17) {
            H();
        }
    }

    public void C() {
        MMPAGView mMPAGView;
        m2.j(this.f344568m, "reset", null);
        MMPAGView mMPAGView2 = this.f344570o;
        boolean z16 = false;
        if (mMPAGView2 != null && mMPAGView2.f()) {
            z16 = true;
        }
        if (z16 && (mMPAGView = this.f344570o) != null) {
            mMPAGView.n();
        }
        Animator animator = this.f344573r;
        if (animator != null) {
            animator.cancel();
        }
        this.f344573r = null;
    }

    public final Bundle D() {
        Bundle bundle = new Bundle();
        TextView textViewX = x();
        bundle.putString("currentCountDownText", String.valueOf(textViewX != null ? textViewX.getText() : null));
        return bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void E() {
        /*
            r3 = this;
            r0 = 0
            re2.a r1 = r3.f344567i
            if (r1 == 0) goto Lf
            re2.s r1 = (re2.s) r1
            boolean r1 = r1.k()
            r2 = 1
            if (r1 != r2) goto Lf
            goto L10
        Lf:
            r2 = r0
        L10:
            if (r2 == 0) goto L1c
            android.widget.ImageView r1 = r3.y()
            if (r1 == 0) goto L1c
            r3.G()
            goto L33
        L1c:
            r3.A()
            android.widget.FrameLayout r1 = r3.z()
            if (r1 != 0) goto L26
            goto L29
        L26:
            r1.setVisibility(r0)
        L29:
            com.tencent.mm.view.MMPAGView r0 = r3.f344570o
            if (r0 != 0) goto L2e
            goto L33
        L2e:
            r1 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r0.setProgress(r1)
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: re2.c0.E():void");
    }

    public void F(di5.a callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        StringBuilder sb6 = new StringBuilder("showPrepareLottery smallAnim is null:");
        sb6.append(this.f344570o == null);
        sb6.append(",isPagEnable:");
        boolean z16 = this.f344572q;
        sb6.append(z16);
        m2.j(this.f344568m, sb6.toString(), null);
        C();
        H();
        a aVar = this.f344567i;
        if (aVar != null && ((s) aVar).k()) {
            G();
            return;
        }
        if (!z16) {
            callback.invoke();
            return;
        }
        A();
        FrameLayout frameLayoutZ = z();
        if (frameLayoutZ != null) {
            frameLayoutZ.setVisibility(0);
        }
        ImageView imageViewY = y();
        if (imageViewY != null) {
            imageViewY.setVisibility(8);
        }
        TextView textViewX = x();
        if (textViewX != null) {
            textViewX.setVisibility(8);
        }
        t tVar = this.f344571p;
        if (tVar != null) {
            tVar.f344619e = callback;
        }
        MMPAGView mMPAGView = this.f344570o;
        if (mMPAGView != null) {
            mMPAGView.setProgress(0.0d);
        }
        MMPAGView mMPAGView2 = this.f344570o;
        if (mMPAGView2 != null) {
            mMPAGView2.d();
        }
        MMPAGView mMPAGView3 = this.f344570o;
        if (mMPAGView3 != null) {
            mMPAGView3.g();
        }
    }

    public final void G() {
        xr1 xr1Var;
        a34 a34Var;
        String string = null;
        a aVar = this.f344567i;
        if (aVar != null) {
            xd2.x xVar = ((z2) ((s) aVar).f344604e.a(z2.class)).f336339m;
            tr1 tr1Var = xVar != null ? xVar.f422778d : null;
            if (tr1Var != null && (xr1Var = (xr1) tr1Var.getCustom(14)) != null && (a34Var = (a34) xr1Var.getCustom(1)) != null) {
                string = a34Var.getString(1);
            }
        }
        FrameLayout frameLayoutZ = z();
        if (frameLayoutZ != null) {
            frameLayoutZ.setVisibility(8);
        }
        ImageView imageViewY = y();
        if (imageViewY != null) {
            imageViewY.setVisibility(8);
        }
        ImageView imageViewY2 = y();
        if (imageViewY2 != null) {
            imageViewY2.setTransitionName("pag_anim");
        }
        gj0.c cVarA = new m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(((p7) ((d5) n0.c(d5.class))).aa(string, f40.f119622f));
        z zVar = new z(this);
        cVarA.getClass();
        cVarA.f247285d = zVar;
        cVarA.f();
        q().setTranslationY(0.0f);
        q().setTranslationX(is4.a.f(a3.f181960a, R.dimen.f36462bl));
        TextView textViewX = x();
        if (textViewX == null) {
            return;
        }
        wj.d(textViewX, is4.a.f(a3.f181960a, R.dimen.f36459bj));
    }

    public final void H() {
        float f16 = this.f344574s ? 0.8f : 1.0f;
        View viewQ = q();
        boolean zB = kotlin.jvm.internal.o.b(viewQ.getTag(), Float.valueOf(f16));
        String str = this.f344568m;
        if (zB) {
            m2.j(str, "updateRootViewSize fail, scale:" + f16 + ",width:" + viewQ.getLayoutParams().width, null);
            return;
        }
        viewQ.setTag(Float.valueOf(f16));
        m2.j(str, "updateRootViewSize scale:" + f16, null);
        viewQ.post(new b0(viewQ, f16, this));
    }

    @Override // g62.h
    public Bundle a() {
        return D();
    }

    @Override // g62.h
    public boolean e() {
        boolean z16 = false;
        a aVar = this.f344567i;
        if (aVar != null) {
            xd2.x xVar = ((z2) ((s) aVar).f344604e.a(z2.class)).f336339m;
            if ((xVar != null ? xVar.f422775a : 0) == 4) {
                z16 = true;
            }
        }
        return true ^ z16;
    }

    @Override // g62.h
    public void f() {
        F(new w(this));
    }

    @Override // g62.h
    public void g(Bundle bundle) {
        w(bundle);
        TextView textViewX = x();
        if (textViewX != null) {
            textViewX.setBackgroundResource(R.drawable.f38532a53);
        }
        E();
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f344566h;
    }

    @Override // g62.h
    public Bundle j() {
        return D();
    }

    @Override // g62.h
    public void o(Bundle bundle) {
        w(bundle);
    }

    @Override // g62.a
    public String r() {
        return this.f344568m;
    }

    public final void w(Bundle bundle) {
        String string;
        TextView textViewX = x();
        if (textViewX != null) {
            if (bundle == null || (string = bundle.getString("currentCountDownText")) == null) {
                string = "";
            }
            textViewX.setText(string);
        }
        View viewP = p(R.id.f41244f84);
        if (viewP != null) {
            viewP.setOnClickListener(new u(this));
        }
    }

    public final TextView x() {
        View viewP = p(R.id.cjn);
        if (viewP instanceof TextView) {
            return (TextView) viewP;
        }
        return null;
    }

    public final ImageView y() {
        View viewP = p(R.id.f42749l75);
        if (viewP instanceof ImageView) {
            return (ImageView) viewP;
        }
        return null;
    }

    public final FrameLayout z() {
        View viewP = p(R.id.f39782v5);
        if (viewP instanceof FrameLayout) {
            return (FrameLayout) viewP;
        }
        return null;
    }
}
