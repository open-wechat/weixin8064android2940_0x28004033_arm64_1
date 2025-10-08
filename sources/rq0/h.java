package rq0;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.mjpublisher.movie_composing.RepairerConfigMovieComposingNarrationPanelEnable;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;

/* loaded from: classes6.dex */
public final class h extends ao0.p {
    public ViewGroup A;
    public ViewGroup B;
    public final oh5.g C;

    /* renamed from: w, reason: collision with root package name */
    public int f347983w;

    /* renamed from: x, reason: collision with root package name */
    public ViewGroup f347984x;

    /* renamed from: y, reason: collision with root package name */
    public ViewGroup f347985y;

    /* renamed from: z, reason: collision with root package name */
    public ViewGroup f347986z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.C = oh5.h.a(new e(this));
    }

    public static final void O3(h hVar, View view, boolean z16) {
        hVar.getClass();
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/uic/ComposingBottomToolBarUIC", "updateSideShadow", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/ComposingBottomToolBarUIC", "updateSideShadow", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ViewGroup viewGroup = this.f347986z;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("stickerBtn");
            throw null;
        }
        viewGroup.setOnClickListener(new a(this));
        ViewGroup viewGroup2 = this.f347985y;
        if (viewGroup2 == null) {
            kotlin.jvm.internal.o.o("textBtn");
            throw null;
        }
        viewGroup2.setOnClickListener(new b(this));
        ViewGroup viewGroup3 = this.A;
        if (viewGroup3 == null) {
            kotlin.jvm.internal.o.o("trimBtn");
            throw null;
        }
        viewGroup3.setOnClickListener(new c(this));
        ViewGroup viewGroup4 = this.B;
        if (viewGroup4 != null) {
            viewGroup4.setOnClickListener(new d(this));
        } else {
            kotlin.jvm.internal.o.o("narrationBtn");
            throw null;
        }
    }

    @Override // ao0.p, com.tencent.mm.ui.component.UIComponent
    public void onViewCreated(View contentView) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(contentView, "contentView");
        super.onViewCreated(contentView);
        View viewFindViewById = findViewById(R.id.q8m);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        this.f347984x = viewGroup;
        View viewFindViewById2 = viewGroup.findViewById(R.id.q3d);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f347986z = (ViewGroup) viewFindViewById2;
        ViewGroup viewGroup2 = this.f347984x;
        if (viewGroup2 == null) {
            kotlin.jvm.internal.o.o("toolbarContainer");
            throw null;
        }
        View viewFindViewById3 = viewGroup2.findViewById(R.id.q3e);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f347985y = (ViewGroup) viewFindViewById3;
        ViewGroup viewGroup3 = this.f347984x;
        if (viewGroup3 == null) {
            kotlin.jvm.internal.o.o("toolbarContainer");
            throw null;
        }
        View viewFindViewById4 = viewGroup3.findViewById(R.id.qh_);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.B = (ViewGroup) viewFindViewById4;
        js0.m0 m0Var = (js0.m0) ((zj0.h0) bv4.n0.c(zj0.h0.class));
        m0Var.getClass();
        if (zj0.h0.na(m0Var, false, 1, null) && ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigMovieComposingNarrationPanelEnable()) == 1) {
            ViewGroup viewGroup4 = this.B;
            if (viewGroup4 == null) {
                kotlin.jvm.internal.o.o("narrationBtn");
                throw null;
            }
            viewGroup4.setVisibility(0);
        } else {
            ViewGroup viewGroup5 = this.B;
            if (viewGroup5 == null) {
                kotlin.jvm.internal.o.o("narrationBtn");
                throw null;
            }
            viewGroup5.setVisibility(8);
        }
        ViewGroup viewGroup6 = this.f347984x;
        if (viewGroup6 == null) {
            kotlin.jvm.internal.o.o("toolbarContainer");
            throw null;
        }
        View viewFindViewById5 = viewGroup6.findViewById(R.id.q3f);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.A = (ViewGroup) viewFindViewById5;
        ViewGroup viewGroup7 = this.f347984x;
        if (viewGroup7 == null) {
            kotlin.jvm.internal.o.o("toolbarContainer");
            throw null;
        }
        HorizontalScrollView horizontalScrollView = (HorizontalScrollView) viewGroup7.findViewById(R.id.quz);
        ViewGroup viewGroup8 = this.f347984x;
        if (viewGroup8 == null) {
            kotlin.jvm.internal.o.o("toolbarContainer");
            throw null;
        }
        View viewFindViewById6 = viewGroup8.findViewById(R.id.qw_);
        horizontalScrollView.setOnScrollChangeListener(new g(this, viewFindViewById6));
        WeakHashMap weakHashMap = g4.o1.f235921a;
        if (!g4.a1.c(horizontalScrollView) || horizontalScrollView.isLayoutRequested()) {
            horizontalScrollView.addOnLayoutChangeListener(new f(this, viewFindViewById6, horizontalScrollView));
        } else {
            kotlin.jvm.internal.o.d(viewFindViewById6);
            O3(this, viewFindViewById6, horizontalScrollView.canScrollHorizontally(1));
        }
        ViewGroup viewGroup9 = this.f347984x;
        if (viewGroup9 == null) {
            kotlin.jvm.internal.o.o("toolbarContainer");
            throw null;
        }
        WeImageView weImageView = (WeImageView) viewGroup9.findViewById(R.id.taj);
        ViewGroup viewGroup10 = this.f347984x;
        if (viewGroup10 == null) {
            kotlin.jvm.internal.o.o("toolbarContainer");
            throw null;
        }
        WeImageView weImageView2 = (WeImageView) viewGroup10.findViewById(R.id.tak);
        ViewGroup viewGroup11 = this.f347984x;
        if (viewGroup11 == null) {
            kotlin.jvm.internal.o.o("toolbarContainer");
            throw null;
        }
        WeImageView weImageView3 = (WeImageView) viewGroup11.findViewById(R.id.tai);
        ViewGroup viewGroup12 = this.f347984x;
        if (viewGroup12 == null) {
            kotlin.jvm.internal.o.o("toolbarContainer");
            throw null;
        }
        WeImageView[] weImageViewArr = {weImageView, weImageView2, weImageView3, (WeImageView) viewGroup12.findViewById(R.id.tal)};
        for (int i16 = 0; i16 < 4; i16++) {
            WeImageView weImageView4 = weImageViewArr[i16];
            if (weImageView4 != null) {
                weImageView4.setEnableColorFilter(false);
            }
        }
        int dimensionPixelOffset = js4.m.a(getContext()).getDimensionPixelOffset(R.dimen.agp);
        ViewGroup viewGroup13 = this.f347984x;
        if (viewGroup13 == null) {
            kotlin.jvm.internal.o.o("toolbarContainer");
            throw null;
        }
        WeakHashMap weakHashMap2 = g4.o1.f235921a;
        g4.v2 v2VarA = g4.e1.a(viewGroup13);
        x3.d dVarA = v2VarA != null ? v2VarA.a(2) : null;
        int iC = (dVarA != null ? dVarA.f419671d - dVarA.f419669b : nk.c(viewGroup13.getContext())) - js4.m.a(viewGroup13.getContext()).getDimensionPixelSize(R.dimen.ajd);
        this.f347983w = dimensionPixelOffset + (iC >= 0 ? iC : 0);
        ViewGroup viewGroup14 = this.f347984x;
        if (viewGroup14 == null) {
            kotlin.jvm.internal.o.o("toolbarContainer");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup14.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).height = this.f347983w;
        viewGroup14.setLayoutParams(layoutParams2);
    }
}
