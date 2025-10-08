package rd1;

import android.content.Context;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.capsulebar.AppBrandCapsuleBarPlaceHolderView;
import com.tencent.mm.plugin.appbrand.page.uc;
import com.tencent.mm.plugin.appbrand.ui.SimplifiedLoadingProgressBar;
import com.tencent.mm.plugin.appbrand.utils.v4;
import com.tencent.mm.plugin.appbrand.widget.AppBrandActionBarCustomImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import g4.h1;
import g4.o1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import qd1.m;

/* loaded from: classes8.dex */
public class b extends FrameLayout implements k0, i0, com.tencent.mm.plugin.appbrand.jsapi.x, com.tencent.mm.plugin.appbrand.jsapi.v {
    public static final /* synthetic */ int H = 0;
    public e A;
    public i B;
    public View.OnLongClickListener C;
    public boolean D;
    public final Set E;
    public final View.OnClickListener F;
    public AppBrandActionBarCustomImageView G;

    /* renamed from: d */
    public final String f344364d;

    /* renamed from: e */
    public final c65.c f344365e;

    /* renamed from: f */
    public final androidx.lifecycle.y f344366f;

    /* renamed from: g */
    public int f344367g;

    /* renamed from: h */
    public final v55.n0 f344368h;

    /* renamed from: i */
    public final v55.n0 f344369i;

    /* renamed from: m */
    public View f344370m;

    /* renamed from: n */
    public View f344371n;

    /* renamed from: o */
    public TextView f344372o;

    /* renamed from: p */
    public boolean f344373p;

    /* renamed from: q */
    public View f344374q;

    /* renamed from: r */
    public com.tencent.mm.plugin.appbrand.widget.y f344375r;

    /* renamed from: s */
    public int f344376s;

    /* renamed from: t */
    public int f344377t;

    /* renamed from: u */
    public double f344378u;

    /* renamed from: v */
    public boolean f344379v;

    /* renamed from: w */
    public boolean f344380w;

    /* renamed from: x */
    public final j f344381x;

    /* renamed from: y */
    public g f344382y;

    /* renamed from: z */
    public AppBrandCapsuleBarPlaceHolderView f344383z;

    public b(Context context) {
        super(context);
        String str = "MicroMsg.AppBrandActionBar#" + hashCode();
        this.f344364d = str;
        c65.c cVar = new c65.c();
        this.f344365e = cVar;
        v4 v4Var = new v4(hashCode(), cVar);
        this.f344366f = v4Var;
        this.f344368h = new v55.n0(new v55.m0() { // from class: rd1.b$$a
            @Override // v55.m0
            public final Object a() {
                int i16 = b.H;
                final b bVar = this.f344384a;
                ViewStub viewStub = (ViewStub) bVar.findViewById(R.id.em8);
                if (viewStub == null) {
                    return null;
                }
                final ImageView imageView = (ImageView) viewStub.inflate();
                imageView.setId(R.id.gy);
                m.a(imageView, Button.class, Integer.valueOf(R.string.cd), false, null, null, null, null, null, null, null, null, null);
                imageView.setOnClickListener(new View.OnClickListener() { // from class: rd1.b$$g
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i17 = b.H;
                        b bVar2 = bVar;
                        bVar2.getClass();
                        ArrayList arrayList = new ArrayList();
                        ImageView imageView2 = imageView;
                        arrayList.add(imageView2);
                        arrayList.add(view);
                        Object[] array = arrayList.toArray();
                        arrayList.clear();
                        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandActionBar", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", bVar2, array);
                        e eVar = bVar2.A;
                        if (eVar != null && !eVar.b(view)) {
                            HashSet hashSet = bVar2.f344381x.f344411b;
                            if (!hashSet.isEmpty()) {
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    ((View.OnClickListener) it.next()).onClick(imageView2);
                                }
                            }
                        }
                        ie0.a.h(bVar2, "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandActionBar", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    }
                });
                imageView.setOnLongClickListener(new View.OnLongClickListener() { // from class: rd1.b$$h
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        int i17 = b.H;
                        b bVar2 = bVar;
                        bVar2.getClass();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(view);
                        Object[] array = arrayList.toArray();
                        arrayList.clear();
                        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandActionBar", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", bVar2, array);
                        View.OnLongClickListener onLongClickListener = bVar2.C;
                        if (onLongClickListener == null) {
                            ie0.a.i(false, bVar2, "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandActionBar", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
                            return false;
                        }
                        boolean zOnLongClick = onLongClickListener.onLongClick(view);
                        ie0.a.i(zOnLongClick, bVar2, "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandActionBar", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
                        return zOnLongClick;
                    }
                });
                return imageView;
            }
        });
        this.f344369i = new v55.n0(new v55.m0() { // from class: rd1.b$$b
            @Override // v55.m0
            public final Object a() {
                int i16 = b.H;
                final b bVar = this.f344385a;
                ViewStub viewStub = (ViewStub) bVar.findViewById(R.id.dwr);
                if (viewStub == null) {
                    return null;
                }
                ImageView imageView = (ImageView) viewStub.inflate();
                imageView.setId(R.id.gt);
                m.a(imageView, Button.class, Integer.valueOf(R.string.cd), false, null, null, null, null, null, null, null, null, null);
                imageView.setOnClickListener(new View.OnClickListener() { // from class: rd1.b$$e
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i17 = b.H;
                        b bVar2 = bVar;
                        bVar2.getClass();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(view);
                        Object[] array = arrayList.toArray();
                        arrayList.clear();
                        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandActionBar", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", bVar2, array);
                        e eVar = bVar2.A;
                        if (eVar != null) {
                            eVar.a(view);
                        }
                        ie0.a.h(bVar2, "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandActionBar", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    }
                });
                imageView.setOnLongClickListener(new View.OnLongClickListener() { // from class: rd1.b$$f
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        int i17 = b.H;
                        b bVar2 = bVar;
                        bVar2.getClass();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(view);
                        Object[] array = arrayList.toArray();
                        arrayList.clear();
                        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandActionBar", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", bVar2, array);
                        View.OnLongClickListener onLongClickListener = bVar2.C;
                        if (onLongClickListener == null) {
                            ie0.a.i(false, bVar2, "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandActionBar", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
                            return false;
                        }
                        boolean zOnLongClick = onLongClickListener.onLongClick(view);
                        ie0.a.i(zOnLongClick, bVar2, "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandActionBar", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
                        return zOnLongClick;
                    }
                });
                return imageView;
            }
        });
        this.f344381x = new j();
        this.A = new h(this, null);
        this.D = false;
        this.E = new LinkedHashSet();
        this.F = new c(this);
        m2.j(str, "<init>, context: " + context, null);
        this.f344379v = true;
        this.f344380w = false;
        setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        LayoutInflater.from(getContext()).inflate(R.layout.e2, (ViewGroup) this, true);
        this.f344367g = getContext().getResources().getDimensionPixelSize(R.dimen.lv);
        this.f344376s = -1;
        Context context2 = getContext();
        Object obj = u3.j.f369215a;
        this.f344377t = u3.f.a(context2, R.color.bk);
        this.f344378u = 1.0d;
        this.f344370m = findViewById(R.id.gx);
        TextView textView = (TextView) findViewById(R.id.hc);
        this.f344372o = textView;
        textView.setClickable(false);
        this.f344383z = (AppBrandCapsuleBarPlaceHolderView) findViewById(R.id.gl);
        this.f344371n = findViewById(R.id.em9);
        com.tencent.mm.plugin.appbrand.utils.d.f85163e.r8().uiObserve(v4Var, new f(this));
    }

    private void setBackgroundColorInternal(int i16) {
        if (this.f344380w) {
            super.setBackgroundColor(0);
        } else {
            super.setBackgroundColor(i16);
        }
    }

    public final void a() {
        Objects.requireNonNull(this.f344374q);
        Objects.requireNonNull(this.f344375r);
        com.tencent.mm.plugin.appbrand.widget.y yVar = this.f344375r;
        yVar.f86854h = this.f344376s;
        yVar.invalidateSelf();
        View view = this.f344374q;
        if (view instanceof ProgressBar) {
            ((ProgressBar) view).setIndeterminateDrawable(this.f344375r);
            ((ProgressBar) this.f344374q).setIndeterminate(true);
        } else if (!(view instanceof SimplifiedLoadingProgressBar)) {
            view.setBackground(this.f344375r);
        } else {
            nh5.a.g(null, this.f344375r instanceof Animatable2);
            this.f344374q.setForeground(this.f344375r);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.x
    public void b() {
        com.tencent.mm.plugin.appbrand.widget.y yVar;
        View view = this.f344374q;
        if (!(view != null && view.getVisibility() == 0) || (yVar = this.f344375r) == null) {
            return;
        }
        yVar.start();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.v
    public void c() {
        com.tencent.mm.plugin.appbrand.widget.y yVar = this.f344375r;
        if (yVar != null) {
            yVar.stop();
        }
    }

    @Override // rd1.i0
    public boolean e(boolean z16, h0 h0Var) {
        g gVar = this.f344382y;
        return gVar != null ? gVar.e(z16, h0Var) : z16;
    }

    public void g() {
        m2.j(this.f344364d, "destroy", null);
        com.tencent.mm.plugin.appbrand.widget.y yVar = this.f344375r;
        if (yVar != null) {
            yVar.stop();
        }
        removeAllViews();
        this.A = null;
        this.f344365e.dead();
    }

    @Override // rd1.k0
    public View getActionView() {
        return this;
    }

    public final double getBackgroundAlpha() {
        return this.f344378u;
    }

    @Override // rd1.k0
    /* renamed from: getBackgroundColor */
    public final int getF344425d() {
        if (this.f344380w) {
            return 0;
        }
        return this.f344377t;
    }

    public int getForegroundColor() {
        return this.f344376s;
    }

    public CharSequence getMainTitle() {
        return this.f344372o.getText();
    }

    public e getNavResetStyleListener() {
        return this.A;
    }

    public final void h(boolean z16, CharSequence charSequence) {
        Object[] objArr = {Boolean.valueOf(z16), charSequence};
        String str = this.f344364d;
        m2.j(str, "operateDoubleClickEmitter, isAccessibilityEnable: %b, title: %s", objArr);
        if (z16) {
            if (this.D) {
                m2.j(str, "resetDoubleClickEmitter", null);
                this.f344372o.setOnClickListener(null);
                this.f344372o.setClickable(false);
                this.D = false;
                return;
            }
            return;
        }
        if (this.E.isEmpty() || this.D) {
            return;
        }
        m2.j(str, "setupDoubleClickEmitter", null);
        this.f344372o.setOnClickListener(this.F);
        this.D = true;
    }

    public void i() {
        if (this.A != null) {
            j();
            this.A.d(this, this.f344368h, this.f344369i, this.f344370m);
        }
        this.f344372o.setTextColor(this.f344376s);
        if (this.f344374q != null && this.f344375r != null) {
            a();
        }
        int i16 = this.f344376s;
        j0 j0Var = j0.WHITE;
        if ((i16 == -1 ? j0Var : j0.BLACK) == j0Var) {
            g gVar = this.f344382y;
            if (gVar != null) {
                gVar.k(-1);
                return;
            }
            return;
        }
        g gVar2 = this.f344382y;
        if (gVar2 != null) {
            gVar2.k(-16777216);
        }
    }

    public final void j() {
        int i16 = (this.f344380w || this.f344379v) ? 8 : 0;
        View view = this.f344370m;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandActionBar", "resetNavVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandActionBar", "resetNavVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void l(boolean z16, h0 h0Var) {
        boolean zE = e(z16, h0Var);
        int i16 = zE ? 0 : 4;
        this.f344383z.setVisibility(i16);
        if (this.f344383z.getLayoutParams() != null) {
            this.f344383z.getLayoutParams().width = zE ? -2 : 0;
            this.f344383z.requestLayout();
        }
        g gVar = this.f344382y;
        if (gVar != null) {
            gVar.n(this.f344383z.getVisibility());
        }
        AppBrandActionBarCustomImageView appBrandActionBarCustomImageView = this.G;
        if (appBrandActionBarCustomImageView != null) {
            appBrandActionBarCustomImageView.setVisibility(i16);
        }
    }

    public void m(boolean z16) {
        int i16 = z16 ? 0 : 8;
        View view = this.f344370m;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandActionBar", "showNavArea", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandActionBar", "showNavArea", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        requestLayout();
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i16, int i17, int i18, int i19) {
        int iMax = 0;
        if (R.id.hc == view.getId()) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            View view2 = this.f344370m;
            if (view2 != null && view2.getVisibility() == 0) {
                iMax = Math.max(0, this.f344370m.getMeasuredWidth());
            }
            View view3 = this.f344371n;
            if (view3 != null && view3.getVisibility() == 0) {
                iMax = Math.max(iMax, this.f344371n.getMeasuredWidth());
            }
            marginLayoutParams.rightMargin = iMax;
            marginLayoutParams.leftMargin = iMax;
        } else if (R.id.gu == view.getId()) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            int paddingStart = view.getPaddingStart() + 0;
            View view4 = this.f344370m;
            if (view4 != null && view4.getVisibility() == 0) {
                paddingStart += this.f344370m.getMeasuredWidth();
            }
            marginLayoutParams2.leftMargin = paddingStart;
            marginLayoutParams2.setMarginStart(paddingStart);
            int paddingEnd = view.getPaddingEnd() + 0;
            if (this.f344372o != null && View.MeasureSpec.getMode(i16) != 0) {
                paddingEnd = paddingEnd + (View.MeasureSpec.getSize(i16) / 2) + (this.f344372o.getMeasuredWidth() / 2);
            }
            marginLayoutParams2.rightMargin = paddingEnd;
            marginLayoutParams2.setMarginEnd(paddingEnd);
        }
        super.measureChildWithMargins(view, i16, i17, i18, i19);
    }

    @Override // android.view.View
    public void onCancelPendingInputEvents() {
        super.onCancelPendingInputEvents();
        this.f344370m.cancelPendingInputEvents();
        ImageView[] imageViewArr = {(ImageView) this.f344368h.d(), (ImageView) this.f344369i.d()};
        for (int i16 = 0; i16 < 2; i16++) {
            ImageView imageView = imageViewArr[i16];
            if (imageView != null) {
                imageView.cancelPendingInputEvents();
                imageView.setPressed(false);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, View.MeasureSpec.makeMeasureSpec(Math.max(0, this.f344367g), 1073741824));
    }

    public void setActionBarHeight(int i16) {
        if (this.f344367g != i16) {
            this.f344367g = i16;
            invalidate();
        }
    }

    @Override // rd1.k0
    public void setBackButtonClickListener(View.OnClickListener onClickListener) {
        j jVar = this.f344381x;
        if (onClickListener == null) {
            jVar.getClass();
        } else {
            jVar.f344411b.add(onClickListener);
        }
    }

    public final void setBackgroundAlpha(double d16) {
        this.f344378u = d16;
        if (this.f344380w) {
            return;
        }
        Drawable background = super.getBackground();
        if (background == null) {
            setBackgroundColorInternal(this.f344377t);
            background = super.getBackground();
        }
        background.setAlpha((int) (d16 * 255.0d));
    }

    @Override // android.view.View, rd1.k0
    public final void setBackgroundColor(int i16) {
        this.f344377t = i16;
        setBackgroundColorInternal(i16);
        setBackgroundAlpha(this.f344378u);
    }

    public final void setCapsuleBarInteractionDelegate(g gVar) {
        this.f344382y = gVar;
        if (gVar != null) {
            final j jVar = this.f344381x;
            Objects.requireNonNull(jVar);
            gVar.f(new View.OnClickListener() { // from class: rd1.b$$c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HashSet hashSet = jVar.f344412c;
                    if (hashSet.isEmpty()) {
                        return;
                    }
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        ((View.OnClickListener) it.next()).onClick(view);
                    }
                }
            });
            g gVar2 = this.f344382y;
            Objects.requireNonNull(jVar);
            gVar2.d(new View.OnClickListener() { // from class: rd1.b$$d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HashSet hashSet = jVar.f344410a;
                    if (hashSet.isEmpty()) {
                        return;
                    }
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        ((View.OnClickListener) it.next()).onClick(view);
                    }
                }
            });
        }
    }

    @Override // rd1.k0
    public void setCloseButtonClickListener(View.OnClickListener onClickListener) {
        j jVar = this.f344381x;
        if (onClickListener == null) {
            jVar.getClass();
        } else {
            jVar.f344410a.add(onClickListener);
        }
    }

    @Override // rd1.k0
    public void setForegroundColor(int i16) {
        this.f344376s = i16;
        i();
    }

    @Override // rd1.k0
    public void setForegroundStyle(String str) {
        this.f344376s = j0.a(str).f344416d;
        i();
    }

    public void setFullscreenMode(boolean z16) {
        e eVar;
        boolean z17 = this.f344380w != z16;
        this.f344380w = z16;
        j();
        if (z17 && (eVar = this.A) != null) {
            eVar.d(this, this.f344368h, this.f344369i, this.f344370m);
        }
        this.f344372o.setVisibility(this.f344380w ? 4 : 0);
        if (this.f344380w) {
            View view = this.f344374q;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandActionBar", "resetTitleVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandActionBar", "resetTitleVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            setLoadingIconVisibility(this.f344373p);
        }
        requestLayout();
        setBackgroundColor(this.f344377t);
        setLoadingIconVisibility(this.f344373p);
    }

    @Override // rd1.k0
    public void setLoadingIconVisibility(boolean z16) {
        ViewStub viewStub;
        this.f344373p = z16;
        i iVar = this.B;
        if (iVar != null) {
            ((uc) iVar).f82049g = z16;
            return;
        }
        if (this.f344380w) {
            View view = this.f344374q;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandActionBar", "setLoadingIconVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandActionBar", "setLoadingIconVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            com.tencent.mm.plugin.appbrand.widget.y yVar = this.f344375r;
            if (yVar != null) {
                yVar.stop();
                return;
            }
            return;
        }
        if (this.f344374q == null) {
            if (!z16 || (viewStub = (ViewStub) findViewById(R.id.gv)) == null) {
                return;
            }
            viewStub.setLayoutResource(R.layout.e6);
            this.f344374q = viewStub.inflate();
        }
        View view2 = this.f344374q;
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i16));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandActionBar", "setLoadingIconVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandActionBar", "setLoadingIconVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (!z16) {
            this.f344375r.stop();
            return;
        }
        if (this.f344375r == null) {
            this.f344375r = this.f344374q instanceof SimplifiedLoadingProgressBar ? new com.tencent.mm.plugin.appbrand.widget.t(getContext()) : new com.tencent.mm.plugin.appbrand.widget.y(getContext());
        }
        a();
        this.f344375r.b();
        this.f344375r.start();
    }

    @Override // rd1.k0
    public void setMainTitle(CharSequence charSequence) {
        Object tag;
        float f16;
        boolean zIsLayoutRequested = isLayoutRequested();
        this.f344372o.setText(charSequence);
        TextView textView = this.f344372o;
        boolean z16 = !this.f344380w;
        WeakHashMap weakHashMap = o1.f235921a;
        Boolean boolValueOf = Boolean.valueOf(z16);
        int i16 = Build.VERSION.SDK_INT;
        if (i16 >= 28) {
            h1.g(textView, boolValueOf.booleanValue());
        } else {
            if (i16 >= 28) {
                tag = Boolean.valueOf(h1.c(textView));
            } else {
                tag = textView.getTag(R.id.nwh);
                if (!Boolean.class.isInstance(tag)) {
                    tag = null;
                }
            }
            Boolean bool = (Boolean) tag;
            if (true ^ ((bool != null && bool.booleanValue()) == (boolValueOf != null && boolValueOf.booleanValue()))) {
                o1.d(textView);
                textView.setTag(R.id.nwh, boolValueOf);
                o1.h(textView, 0);
            }
        }
        float f17 = is4.a.f(this.f344372o.getContext(), R.dimen.b);
        TextView textView2 = this.f344372o;
        float fQ = is4.a.q(textView2.getContext());
        if (fQ == 0.8f) {
            f16 = 0.91f;
        } else if (fQ == 1.0f) {
            f16 = 1.0f;
        } else if (fQ == 1.1f || fQ == 1.12f) {
            f16 = 1.11f;
        } else if (fQ == 1.125f || fQ == 1.4f || fQ == 1.55f || fQ == 1.65f) {
            f16 = 1.18f;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (vs4.c.a() || v9.f182560b) {
                throw new IllegalStateException(String.format("unhandled scale[%f]", Float.valueOf(fQ)));
            }
            m2.s("MicroMsg.AppBrandActionBarCommon", "getActionBarTextSizeScale: unhandled scale[%f]", Float.valueOf(fQ));
            f16 = 1.0f;
        }
        textView2.setTextSize(0, f17 * f16);
        h(com.tencent.mm.plugin.appbrand.utils.d.f85163e.isEnable(), charSequence);
        if (zIsLayoutRequested) {
            requestLayout();
        }
    }

    public void setNavButtonLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.C = onLongClickListener;
    }

    public void setNavContainerMinimumWidth(int i16) {
        View view = this.f344370m;
        if (view != null) {
            view.setMinimumWidth(i16);
        }
    }

    @Override // rd1.k0
    public void setNavHidden(boolean z16) {
        this.f344379v = z16;
        j();
        i();
    }

    public void setNavLoadingIconVisibilityResetListener(i iVar) {
        this.B = iVar;
    }

    public void setNavResetStyleListener(e eVar) {
        this.A = eVar;
    }

    public void setOptionButtonClickListener(View.OnClickListener onClickListener) {
        j jVar = this.f344381x;
        if (onClickListener == null) {
            jVar.getClass();
        } else {
            jVar.f344412c.add(onClickListener);
        }
    }

    public AppBrandCapsuleBarPlaceHolderView getCapsuleView() {
        return this.f344383z;
    }

    public void setForegroundStyle(boolean z16) {
        this.f344376s = z16 ? -16777216 : -1;
        i();
    }
}
