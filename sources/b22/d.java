package b22;

import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.t0;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import x90.x;

/* loaded from: classes2.dex */
public class d extends q {
    public final int A;

    /* renamed from: g */
    public FrameLayout f11243g;

    /* renamed from: h */
    public View f11244h;

    /* renamed from: i */
    public View f11245i;

    /* renamed from: m */
    public LinearLayout f11246m;

    /* renamed from: n */
    public LinearLayout f11247n;

    /* renamed from: o */
    public WeImageView f11248o;

    /* renamed from: p */
    public WeImageView f11249p;

    /* renamed from: q */
    public FrameLayout f11250q;

    /* renamed from: r */
    public TextView f11251r;

    /* renamed from: s */
    public AppBarLayout f11252s;

    /* renamed from: t */
    public View f11253t;

    /* renamed from: u */
    public z12.g f11254u;

    /* renamed from: v */
    public final int f11255v;

    /* renamed from: w */
    public int f11256w;

    /* renamed from: x */
    public boolean f11257x;

    /* renamed from: y */
    public boolean f11258y;

    /* renamed from: z */
    public float f11259z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f11255v = activity.getResources().getColor(R.color.a9e);
        this.f11256w = activity.getResources().getColor(R.color.mi);
        this.A = is4.a.b(getContext(), 72);
    }

    @Override // b22.q
    public void B3(int i16, String str) {
        View view;
        if (!this.f11257x && !this.f11258y && (view = this.f11245i) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/base/uic/BaseActionBarUIC", "setInvalidView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/activity/base/uic/BaseActionBarUIC", "setInvalidView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        LinearLayout linearLayout = this.f11246m;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        LinearLayout linearLayout2 = this.f11247n;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(4);
        }
        WeImageView weImageView = this.f11248o;
        if (weImageView != null) {
            weImageView.setIconColor(getResources().getColor(R.color.f5));
        }
        View viewFindViewById = getActivity().findViewById(R.id.lb_);
        if (viewFindViewById != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/activity/base/uic/BaseActionBarUIC", "setInvalidView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/activity/base/uic/BaseActionBarUIC", "setInvalidView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) activity).getController().O0(oj.C());
        View view2 = this.f11244h;
        if (view2 == null) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/activity/base/uic/BaseActionBarUIC", "setInvalidView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/activity/base/uic/BaseActionBarUIC", "setInvalidView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // b22.q
    public void E3() throws Resources.NotFoundException {
        super.E3();
        this.f11243g = (FrameLayout) getActivity().findViewById(R.id.fx3);
        this.f11244h = getActivity().findViewById(R.id.cj5);
        this.f11252s = (AppBarLayout) getActivity().findViewById(R.id.a24);
        View viewFindViewById = getActivity().findViewById(R.id.jh);
        this.f11245i = viewFindViewById;
        if (this.f11257x || this.f11258y) {
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/base/uic/BaseActionBarUIC", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/activity/base/uic/BaseActionBarUIC", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            FrameLayout frameLayout = this.f11243g;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
        }
        this.f11250q = (FrameLayout) getActivity().findViewById(R.id.lb_);
        this.f11251r = (TextView) getActivity().findViewById(R.id.h0);
        this.f11248o = (WeImageView) getActivity().findViewById(R.id.e9e);
        LinearLayout linearLayout = (LinearLayout) getActivity().findViewById(R.id.e9d);
        LinearLayout linearLayout2 = null;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new b(this));
        } else {
            linearLayout = null;
        }
        this.f11246m = linearLayout;
        this.f11249p = (WeImageView) getActivity().findViewById(R.id.e9g);
        LinearLayout linearLayout3 = (LinearLayout) getActivity().findViewById(R.id.e9f);
        if (linearLayout3 != null) {
            linearLayout3.setOnClickListener(new c(this));
            linearLayout2 = linearLayout3;
        }
        this.f11247n = linearLayout2;
        this.f11253t = getActivity().findViewById(R.id.ii);
        setNormalStyle();
    }

    @Override // b22.q
    public void G3(com.tencent.mm.protobuf.f fVar) {
        super.G3(fVar);
        TextView textView = this.f11251r;
        if (textView == null) {
            return;
        }
        x xVar = (x) n0.c(x.class);
        AppCompatActivity activity = getActivity();
        String strM3 = M3();
        ((w90.e) xVar).getClass();
        textView.setText(a0.i(activity, strM3));
    }

    @Override // b22.q
    public void I3() {
        View view;
        a3();
        View view2 = this.f11244h;
        if (view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/base/uic/BaseActionBarUIC", "updateViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/activity/base/uic/BaseActionBarUIC", "updateViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (this.f11257x || this.f11258y || (view = this.f11245i) == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/activity/base/uic/BaseActionBarUIC", "updateViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/activity/base/uic/BaseActionBarUIC", "updateViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void J3(float f16, float f17) {
        if (f16 < 0.5d) {
            N3(this.f11251r, 4);
        } else {
            N3(this.f11251r, 0);
        }
        LinearLayout linearLayout = this.f11246m;
        if (linearLayout != null) {
            linearLayout.setAlpha(f17);
        }
        LinearLayout linearLayout2 = this.f11247n;
        if (linearLayout2 == null) {
            return;
        }
        linearLayout2.setAlpha(f17);
    }

    public void K3(AppBarLayout view, float f16) {
        float f17;
        kotlin.jvm.internal.o.g(view, "view");
        float fMin = Math.min(1.0f, (Math.abs(f16) * 1.0f) / this.A);
        if (fMin == this.f11259z) {
            return;
        }
        this.f11259z = fMin;
        if (fMin < 0.5f) {
            f17 = (0.5f - fMin) / 0.5f;
            View view2 = this.f11245i;
            if (view2 != null) {
                view2.setBackgroundColor(this.f11255v);
            }
            FrameLayout frameLayout = this.f11250q;
            if (frameLayout != null) {
                frameLayout.setAlpha(0.0f);
            }
            J3(fMin, f17);
        } else {
            f17 = (fMin - 0.5f) / 0.5f;
            int i16 = (int) (255 * f17);
            View view3 = this.f11245i;
            if (view3 != null) {
                view3.setBackgroundColor(gk.a(this.f11256w, i16));
            }
            FrameLayout frameLayout2 = this.f11250q;
            if (frameLayout2 != null) {
                frameLayout2.setAlpha(f17);
            }
            J3(fMin, f17);
        }
        View view4 = this.f11253t;
        if (view4 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(fMin));
            Collections.reverse(arrayList);
            ie0.a.d(view4, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/base/uic/BaseActionBarUIC", "contentOffsetChange", "(Lcom/google/android/material/appbar/AppBarLayout;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view4.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/activity/base/uic/BaseActionBarUIC", "contentOffsetChange", "(Lcom/google/android/material/appbar/AppBarLayout;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        m2.j("Finder.FinderTopicActionBarUIC", "alpha : " + f17, null);
    }

    public z12.g L3() {
        return new z12.g(getActivity());
    }

    public String M3() {
        return "";
    }

    public final void N3(View view, int i16) {
        if ((view != null && view.getVisibility() == i16) || view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/base/uic/BaseActionBarUIC", "setVisibleStats", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/activity/base/uic/BaseActionBarUIC", "setVisibleStats", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // b22.q, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        AppBarLayout appBarLayout;
        FrameLayout frameLayout;
        this.f11257x = getIntent().getBooleanExtra("key_drawer_mode", false);
        this.f11258y = getIntent().getBooleanExtra("key_is_half_mode", false);
        super.onCreate(bundle);
        View decorView = getActivity().getWindow().getDecorView();
        kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(1280);
        t0.a(getActivity(), false);
        androidx.appcompat.app.b supportActionBar = getActivity().getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.w(new ColorDrawable(0));
            supportActionBar.o();
        }
        float dimension = getActivity().getResources().getDimension(R.dimen.ay);
        int iH = nk.h(getActivity());
        if (!this.f11257x && !this.f11258y) {
            int iB = fi5.d.b(dimension + iH);
            View view = this.f11245i;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = iB;
                view.setLayoutParams(layoutParams);
                view.setPadding(0, iH, 0, 0);
            }
            FrameLayout frameLayout2 = this.f11243g;
            if (frameLayout2 != null) {
                ViewGroup.LayoutParams layoutParams2 = frameLayout2.getLayoutParams();
                layoutParams2.height = iB;
                frameLayout2.setLayoutParams(layoutParams2);
                FrameLayout frameLayout3 = this.f11290e;
                if (frameLayout3 != null) {
                    frameLayout3.setMinimumHeight(iB);
                }
            }
        }
        if (this.f11258y && (frameLayout = this.f11243g) != null) {
            ViewGroup.LayoutParams layoutParams3 = frameLayout.getLayoutParams();
            layoutParams3.height = 0;
            frameLayout.setLayoutParams(layoutParams3);
            FrameLayout frameLayout4 = this.f11290e;
            if (frameLayout4 != null) {
                frameLayout4.setMinimumHeight(0);
            }
        }
        FrameLayout frameLayout5 = this.f11250q;
        if (frameLayout5 != null) {
            frameLayout5.setAlpha(0.0f);
        }
        if (this.f11257x || (appBarLayout = this.f11252s) == null) {
            return;
        }
        a aVar = new a(this);
        aVar.a(appBarLayout, 0);
        appBarLayout.a(aVar);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        z12.g gVar = this.f11254u;
        if (gVar != null) {
            gVar.o();
        }
    }

    @Override // b22.q, b22.p
    public void p1() throws Resources.NotFoundException {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) activity).getController().O0(true);
        int color = getResources().getColor(R.color.ml);
        WeImageView weImageView = this.f11248o;
        if (weImageView != null) {
            weImageView.setIconColor(color);
        }
        WeImageView weImageView2 = this.f11249p;
        if (weImageView2 != null) {
            weImageView2.setIconColor(color);
        }
        TextView textView = this.f11251r;
        if (textView != null) {
            textView.setTextColor(getResources().getColor(R.color.mh));
        }
        this.f11256w = getActivity().getResources().getColor(R.color.mi);
    }

    @Override // b22.q, b22.p
    public void setNormalStyle() throws Resources.NotFoundException {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) activity).getController().O0(oj.C());
        int color = getResources().getColor(R.color.f5);
        WeImageView weImageView = this.f11248o;
        if (weImageView != null) {
            weImageView.setIconColor(color);
        }
        WeImageView weImageView2 = this.f11249p;
        if (weImageView2 != null) {
            weImageView2.setIconColor(color);
        }
        TextView textView = this.f11251r;
        if (textView != null) {
            textView.setTextColor(getResources().getColor(R.color.a0c));
        }
        this.f11256w = getActivity().getResources().getColor(R.color.a);
    }
}
