package ke1;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.utils.d4;
import com.tencent.mm.plugin.appbrand.utils.p2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public abstract class v extends FrameLayout {

    /* renamed from: d */
    public com.tencent.mm.plugin.appbrand.jsapi.picker.f f288810d;

    /* renamed from: e */
    public FrameLayout f288811e;

    /* renamed from: f */
    public TextView f288812f;

    /* renamed from: g */
    public View f288813g;

    /* renamed from: h */
    public View f288814h;

    /* renamed from: i */
    public View f288815i;

    /* renamed from: m */
    public t f288816m;

    /* renamed from: n */
    public boolean f288817n;

    /* renamed from: o */
    public View f288818o;

    /* renamed from: p */
    public View f288819p;

    /* renamed from: q */
    public boolean f288820q;

    /* renamed from: r */
    public boolean f288821r;

    /* renamed from: s */
    public int f288822s;

    /* renamed from: t */
    public Runnable f288823t;

    /* renamed from: u */
    public u f288824u;

    /* renamed from: v */
    public p2 f288825v;

    public v(Context context) throws Resources.NotFoundException {
        super(context);
        this.f288825v = null;
        this.f288822s = getResources().getConfiguration().uiMode;
        setClickable(true);
        setLongClickable(true);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.fw, (ViewGroup) this, false);
        this.f288818o = viewInflate;
        this.f288811e = (FrameLayout) viewInflate.findViewById(R.id.z3);
        this.f288819p = this.f288818o.findViewById(R.id.z1);
        View viewFindViewById = this.f288818o.findViewById(R.id.kvt);
        this.f288814h = viewFindViewById;
        this.f288815i = viewFindViewById.findViewById(R.id.p14);
        b();
        this.f288814h.findViewById(R.id.azh).setOnClickListener(new o(this));
        this.f288814h.findViewById(R.id.azg).setOnClickListener(new p(this));
        this.f288814h.setOnClickListener(new q(this));
        View viewFindViewById2 = this.f288818o.findViewById(R.id.z3);
        viewFindViewById2.setOnClickListener(new r(this));
        Context context2 = viewFindViewById2.getContext();
        Object obj = u3.j.f369215a;
        viewFindViewById2.setBackgroundColor(u3.f.a(context2, R.color.f));
        addView(this.f288818o, layoutParams);
        TextView textView = (TextView) findViewById(R.id.z0);
        this.f288812f = textView;
        textView.setClickable(true);
        this.f288813g = findViewById(R.id.yz);
        addOnLayoutChangeListener(new n(this));
    }

    public final void a() {
        int dimensionPixelSize = e() ? 0 : getContext().getResources().getDimensionPixelSize(R.dimen.cz);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f288819p.getLayoutParams();
        layoutParams.height = dimensionPixelSize;
        this.f288819p.setLayoutParams(layoutParams);
    }

    public final void b() throws Resources.NotFoundException {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        int dimensionPixelSize3;
        if (e()) {
            dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.cn);
            dimensionPixelSize2 = getContext().getResources().getDimensionPixelSize(R.dimen.cn);
            dimensionPixelSize3 = getContext().getResources().getDimensionPixelSize(R.dimen.a7e);
        } else {
            dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.db);
            dimensionPixelSize2 = getContext().getResources().getDimensionPixelSize(R.dimen.d7);
            dimensionPixelSize3 = getContext().getResources().getDimensionPixelSize(R.dimen.a7f);
        }
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f288815i.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = dimensionPixelSize;
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = dimensionPixelSize2;
        this.f288815i.setLayoutParams(layoutParams);
        this.f288814h.setLayoutParams(new LinearLayout.LayoutParams(-1, dimensionPixelSize3));
    }

    public final void c(boolean z16, Object obj) {
        t tVar;
        if (this.f288817n || (tVar = this.f288816m) == null) {
            return;
        }
        this.f288817n = true;
        tVar.a(z16, obj);
        this.f288817n = false;
    }

    public void d(boolean z16) throws Resources.NotFoundException {
        if (this.f288820q) {
            clearAnimation();
            this.f288820q = false;
        }
        if (this.f288821r || getVisibility() != 0) {
            return;
        }
        c(false, null);
        com.tencent.mm.plugin.appbrand.jsapi.picker.f fVar = this.f288810d;
        if (fVar != null) {
            fVar.onHide(this);
            if (!z16) {
                f();
                return;
            }
            this.f288821r = true;
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.co);
            this.f288818o.startAnimation(animationLoadAnimation);
            startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.a0));
            animationLoadAnimation.setAnimationListener(new m(this));
        }
    }

    public final boolean e() {
        d4 d4Var = d4.f85172f;
        if (this.f288825v == null) {
            m2.s("MicroMsg.AppBrand.AppBrandPickerBottomPanelBase", "requireOrientationGetter, orientationGetter is null, use AndroidOrientationGetter as fallback", null);
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.d(context);
            this.f288825v = new com.tencent.mm.plugin.appbrand.utils.o(context);
        }
        return d4Var == this.f288825v.a();
    }

    public final void f() {
        setBackgroundResource(R.color.a9e);
        clearAnimation();
        super.setVisibility(8);
        requestLayout();
        this.f288821r = false;
    }

    public final void g(int i16, int i17) {
        super.onMeasure(i16, i17);
    }

    public com.tencent.mm.plugin.appbrand.jsapi.picker.f getPicker() {
        return this.f288810d;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i16 = configuration.uiMode;
        if (i16 != this.f288822s && this.f288823t == null) {
            this.f288823t = new s(this);
        }
        this.f288822s = i16;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f288816m = null;
        this.f288824u = null;
        removeAllViews();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        if (isShown()) {
            return;
        }
        super.onMeasure(i16, View.MeasureSpec.makeMeasureSpec(0, Integer.MIN_VALUE));
    }

    public void setHeader(String str) {
        String string = str;
        if (x8.K0(str)) {
            a();
            View view = this.f288819p;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/picker/AppBrandPickerBottomPanelBase", "showNoTitlePlaceHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/picker/AppBrandPickerBottomPanelBase", "showNoTitlePlaceHolder", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f288812f.setText("");
            View view2 = this.f288813g;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/widget/picker/AppBrandPickerBottomPanelBase", "hideHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/appbrand/widget/picker/AppBrandPickerBottomPanelBase", "hideHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f288812f.setVisibility(8);
            return;
        }
        if ("\u8bbe\u7f6e\u65f6\u95f4".equals(string)) {
            string = getContext().getString(R.string.p5);
        } else if ("\u8bbe\u7f6e\u5730\u533a".equals(string)) {
            string = getContext().getString(R.string.p4);
        } else if ("\u8bbe\u7f6e\u65e5\u671f".equals(string)) {
            string = getContext().getString(R.string.p3);
        } else if (string == null) {
            string = "";
        }
        View view3 = this.f288819p;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/appbrand/widget/picker/AppBrandPickerBottomPanelBase", "showHeader", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/appbrand/widget/picker/AppBrandPickerBottomPanelBase", "showHeader", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f288813g;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/appbrand/widget/picker/AppBrandPickerBottomPanelBase", "showHeader", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/appbrand/widget/picker/AppBrandPickerBottomPanelBase", "showHeader", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f288812f.setVisibility(0);
        this.f288812f.setText(string);
    }

    public void setOnResultListener(t tVar) {
        this.f288816m = tVar;
    }

    public void setOnValueUpdateListener(u uVar) {
        this.f288824u = uVar;
    }

    public void setOrientationGetter(p2 p2Var) {
        p2Var.getName();
        this.f288825v = p2Var;
    }

    public void setPickerImpl(com.tencent.mm.plugin.appbrand.jsapi.picker.f fVar) {
        com.tencent.mm.plugin.appbrand.jsapi.picker.f fVar2;
        com.tencent.mm.plugin.appbrand.jsapi.picker.f fVar3 = this.f288810d;
        if (fVar3 != null) {
            fVar3.onDetach(this);
        }
        this.f288810d = fVar;
        if (fVar != null) {
            fVar.onAttach(this);
        }
        if (this.f288811e == null || (fVar2 = this.f288810d) == null || fVar2.getView() == null) {
            return;
        }
        this.f288811e.removeAllViews();
        this.f288816m = null;
        this.f288824u = null;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.f288811e.addView(this.f288810d.getView(), layoutParams);
    }

    @Override // android.view.View
    public void setVisibility(int i16) throws Resources.NotFoundException {
        if (i16 != 0) {
            d(false);
        } else {
            super.setVisibility(i16);
        }
    }
}
