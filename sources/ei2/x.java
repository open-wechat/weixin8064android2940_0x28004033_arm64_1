package ei2;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import kotlin.jvm.internal.e0;
import ld2.n2;
import ld2.t2;
import oh5.f0;
import qb2.xc;
import qo4.w1;
import wq4.ar2;
import wq4.er2;

/* loaded from: classes9.dex */
public final class x extends UIComponent {

    /* renamed from: d */
    public AppBarLayout f221593d;

    /* renamed from: e */
    public ImageView f221594e;

    /* renamed from: f */
    public ImageView f221595f;

    /* renamed from: g */
    public View f221596g;

    /* renamed from: h */
    public ImageView f221597h;

    /* renamed from: i */
    public TextView f221598i;

    /* renamed from: m */
    public xc f221599m;

    /* renamed from: n */
    public w1 f221600n;

    /* renamed from: o */
    public er2 f221601o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(AppCompatActivity act) {
        super(act);
        kotlin.jvm.internal.o.g(act, "act");
    }

    public static final float B3(x xVar, int i16, float f16) {
        xVar.getClass();
        float f17 = i16;
        if (f17 <= 0.0f) {
            return 1.0f;
        }
        if (f17 >= f16) {
            return 0.0f;
        }
        Float fValueOf = Float.valueOf(f16);
        if (!(fValueOf.floatValue() > 0.0f)) {
            fValueOf = null;
        }
        return (f16 - f17) / (fValueOf != null ? fValueOf.floatValue() : 1.0f);
    }

    public final void C3(ar2 ar2Var) {
        f0 f0Var;
        if (ar2Var != null) {
            t2 t2Var = t2.f297801a;
            ImageView imageView = this.f221594e;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("themeBgView");
                throw null;
            }
            LinkedList background_color = ar2Var.f395037m;
            kotlin.jvm.internal.o.f(background_color, "background_color");
            n2 n2Var = n2.f297723f;
            t2Var.c(imageView, background_color, n2Var);
            ImageView imageView2 = this.f221595f;
            if (imageView2 == null) {
                kotlin.jvm.internal.o.o("themeHeaderBgView");
                throw null;
            }
            t2Var.d(imageView2, ar2Var.f395031d);
            ImageView imageView3 = this.f221597h;
            if (imageView3 == null) {
                kotlin.jvm.internal.o.o("headerBgView");
                throw null;
            }
            LinkedList navbar_bg_color = ar2Var.f395038n;
            kotlin.jvm.internal.o.f(navbar_bg_color, "navbar_bg_color");
            t2Var.c(imageView3, navbar_bg_color, n2Var);
            TextView textView = this.f221598i;
            if (textView == null) {
                kotlin.jvm.internal.o.o("headerTitleTextView");
                throw null;
            }
            LinkedList navbar_text_color = ar2Var.f395039o;
            kotlin.jvm.internal.o.f(navbar_text_color, "navbar_text_color");
            t2.e(t2Var, textView, navbar_text_color, null, null, 6, null);
            TextView textView2 = this.f221598i;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("headerTitleTextView");
                throw null;
            }
            textView2.setText(ar2Var.f395032e);
            TextView textView3 = this.f221598i;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("headerTitleTextView");
                throw null;
            }
            oj.o0(textView3.getPaint(), 0.8f);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            ImageView imageView4 = this.f221594e;
            if (imageView4 != null) {
                imageView4.setBackgroundColor(-16777216);
            } else {
                kotlin.jvm.internal.o.o("themeBgView");
                throw null;
            }
        }
    }

    public final void D3(er2 info) {
        kotlin.jvm.internal.o.g(info, "info");
        this.f221601o = info;
        View viewFindViewById = getContext().findViewById(R.id.r6i);
        if (viewFindViewById == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/ui/special/uic/FinderLiveThemeActionBarUIC", "refreshShareInfo", "(Lcom/tencent/mm/protocal/protobuf/FinderThemeLiveStreamShareInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/nearby/ui/special/uic/FinderLiveThemeActionBarUIC", "refreshShareInfo", "(Lcom/tencent/mm/protocal/protobuf/FinderThemeLiveStreamShareInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void E3(ar2 ar2Var) {
        View viewFindViewById;
        if (ar2Var == null || (viewFindViewById = getContext().findViewById(R.id.nv_)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/ui/special/uic/FinderLiveThemeActionBarUIC", "setTabListBackground", "(Lcom/tencent/mm/protocal/protobuf/FinderThemeLiveStreamAppearance;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewFindViewById.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/nearby/ui/special/uic/FinderLiveThemeActionBarUIC", "setTabListBackground", "(Lcom/tencent/mm/protocal/protobuf/FinderThemeLiveStreamAppearance;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        t2 t2Var = t2.f297801a;
        LinkedList navbar_bg_color = ar2Var.f395038n;
        kotlin.jvm.internal.o.f(navbar_bg_color, "navbar_bg_color");
        t2Var.c(viewFindViewById, navbar_bg_color, n2.f297723f);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        View viewFindViewById = getContext().findViewById(R.id.o5u);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f221594e = (ImageView) viewFindViewById;
        View viewFindViewById2 = getContext().findViewById(R.id.gyo);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f221595f = (ImageView) viewFindViewById2;
        View viewFindViewById3 = getContext().findViewById(R.id.w6);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f221593d = (AppBarLayout) viewFindViewById3;
        View viewFindViewById4 = getContext().findViewById(R.id.ej);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f221596g = viewFindViewById4;
        View viewFindViewById5 = getContext().findViewById(R.id.gy9);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f221597h = (ImageView) viewFindViewById5;
        View viewFindViewById6 = getContext().findViewById(R.id.fnn);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f221598i = (TextView) viewFindViewById6;
        ImageView imageView = this.f221597h;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("headerBgView");
            throw null;
        }
        imageView.setAlpha(0.0f);
        TextView textView = this.f221598i;
        if (textView == null) {
            kotlin.jvm.internal.o.o("headerTitleTextView");
            throw null;
        }
        textView.setAlpha(0.0f);
        ImageView imageView2 = this.f221595f;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("themeHeaderBgView");
            throw null;
        }
        imageView2.setAlpha(0.5f);
        int iH = nk.h(getContext());
        View view = this.f221596g;
        if (view == null) {
            kotlin.jvm.internal.o.o("headerLayout");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = is4.a.b(getContext(), 48) + iH;
        }
        View viewFindViewById7 = getContext().findViewById(R.id.nhk);
        if (viewFindViewById7 != null && (layoutParams = viewFindViewById7.getLayoutParams()) != null) {
            layoutParams.height = iH;
        }
        View viewFindViewById8 = getContext().findViewById(R.id.r6i);
        if (viewFindViewById8 != null) {
            viewFindViewById8.setOnClickListener(new r(this));
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById8, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/ui/special/uic/FinderLiveThemeActionBarUIC", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById8.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById8, "com/tencent/mm/plugin/finder/nearby/ui/special/uic/FinderLiveThemeActionBarUIC", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        e0 e0Var = new e0();
        e0 e0Var2 = new e0();
        AppBarLayout appBarLayout = this.f221593d;
        if (appBarLayout == null) {
            kotlin.jvm.internal.o.o("appBarLayout");
            throw null;
        }
        appBarLayout.a(new s(e0Var, e0Var2, this));
        xc xcVarA = xc.f335132j.a(getContext().getIntent());
        this.f221599m = xcVarA;
        C3(xcVarA != null ? xcVarA.f335136c : null);
        xc xcVar = this.f221599m;
        E3(xcVar != null ? xcVar.f335136c : null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f221600n = null;
    }
}
