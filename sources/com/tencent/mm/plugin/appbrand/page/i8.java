package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public class i8 extends h8 {
    public LinearLayout A;
    public TextView B;
    public View C;
    public ImageView D;
    public ImageView E;
    public ImageView F;
    public Runnable G;
    public long H;

    /* renamed from: u */
    public j8 f81651u;

    /* renamed from: v */
    public k8 f81652v;

    /* renamed from: w */
    public boolean f81653w;

    /* renamed from: x */
    public String f81654x;

    /* renamed from: y */
    public String f81655y;

    /* renamed from: z */
    public final za f81656z;

    public i8(Context context, za zaVar) {
        super(context);
        this.f81653w = false;
        this.H = 0L;
        this.f81656z = zaVar;
        super.setContentView(zaVar.getWrapperView());
    }

    @Override // com.tencent.mm.plugin.appbrand.page.h8
    public void c() {
        if (this.A == null) {
            LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(getContext()).inflate(R.layout.ge, (ViewGroup) this, false);
            this.A = linearLayout;
            super.setBackgroundView(linearLayout);
            this.B = (TextView) findViewById(R.id.zh);
            this.C = findViewById(R.id.zd);
            this.D = (ImageView) findViewById(R.id.ze);
            this.E = (ImageView) findViewById(R.id.zf);
            this.F = (ImageView) findViewById(R.id.zg);
            WeakHashMap weakHashMap = g4.o1.f235921a;
            if (g4.a1.b(this)) {
                post(this.G);
            }
            if (!TextUtils.isEmpty(this.f81655y)) {
                setPullDownText(this.f81655y);
            }
            if (TextUtils.isEmpty(this.f81654x)) {
                return;
            }
            setBackgroundTextStyle(this.f81654x);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.h8
    public void e(int i16) {
        k8 k8Var = this.f81652v;
        if (k8Var != null) {
            k8Var.i(i16);
        }
        if (this.f81653w) {
            removeCallbacks(this.G);
            if (i16 > this.A.getHeight()) {
                i16 = this.A.getHeight();
            }
            this.A.setTranslationY(i16 - r0.getHeight());
        }
    }

    public void g(boolean z16) {
        this.f81653w = z16;
        if (z16 && this.A == null) {
            c();
        }
        setNeedStay(z16);
        View view = this.C;
        if (view != null) {
            int i16 = z16 ? 0 : 4;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/page/AppBrandPullDownWebView", "enablePullDownRefresh", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/page/AppBrandPullDownWebView", "enablePullDownRefresh", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.h8
    public int getStayHeight() {
        return this.A.getHeight();
    }

    public final AnimationDrawable h(int i16, float[] fArr) {
        AnimationDrawable animationDrawable = new AnimationDrawable();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPullDownWebView", "AnimationDrawable hash:" + animationDrawable.hashCode(), null);
        animationDrawable.setOneShot(false);
        animationDrawable.addFrame(i(i16, fArr[0]), 0);
        animationDrawable.addFrame(i(i16, fArr[1]), 300);
        animationDrawable.addFrame(i(i16, fArr[2]), 300);
        animationDrawable.addFrame(i(i16, fArr[3]), 300);
        return animationDrawable;
    }

    public final Drawable i(int i16, float f16) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setIntrinsicHeight(32);
        shapeDrawable.setIntrinsicWidth(32);
        shapeDrawable.getPaint().setColor(i16);
        shapeDrawable.getPaint().setAlpha((int) (f16 * 255.0f));
        return shapeDrawable;
    }

    public final void j() {
        ImageView imageView = this.D;
        if (imageView == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandPullDownWebView", "setupDarkLoading but mLoading0 is null, try protect", null);
            return;
        }
        imageView.setImageDrawable(h(-16777216, new float[]{0.1f, 0.4f, 0.2f, 0.1f}));
        this.E.setImageDrawable(h(-16777216, new float[]{0.1f, 0.1f, 0.4f, 0.2f}));
        this.F.setImageDrawable(h(-16777216, new float[]{0.1f, 0.2f, 0.1f, 0.4f}));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.A != null) {
            if (this.G == null) {
                this.G = new Runnable() { // from class: com.tencent.mm.plugin.appbrand.page.i8$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f81657d.A.setTranslationY(-r0.getHeight());
                    }
                };
            }
            removeCallbacks(this.G);
            post(this.G);
        }
    }

    public void setBackgroundTextStyle(String str) {
        this.f81654x = str;
        if (this.A == null) {
            return;
        }
        if ("light".equals(str)) {
            ImageView imageView = this.D;
            if (imageView == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandPullDownWebView", "setupLightLoading but mLoading0 is null, try protect", null);
            } else {
                imageView.setImageDrawable(h(-1, new float[]{0.2f, 0.6f, 0.4f, 0.2f}));
                this.E.setImageDrawable(h(-1, new float[]{0.2f, 0.2f, 0.6f, 0.4f}));
                this.F.setImageDrawable(h(-1, new float[]{0.2f, 0.4f, 0.2f, 0.6f}));
            }
            this.B.setTextColor(-1);
            this.B.setAlpha(0.4f);
            return;
        }
        if ("dark".equals(str)) {
            j();
            this.B.setTextColor(-16777216);
            this.B.setAlpha(0.2f);
        } else {
            if ("ignore".equals(str)) {
                return;
            }
            j();
            this.B.setTextColor(-16777216);
            this.B.setAlpha(0.2f);
        }
    }

    public void setHeadViewHeight(int i16) {
        if (i16 <= this.A.getHeight()) {
            return;
        }
        this.A.getLayoutParams().height = i16;
        this.A.requestLayout();
    }

    public void setOnPullDownListener(j8 j8Var) {
        this.f81651u = j8Var;
    }

    public void setOnPullDownOffsetListener(k8 k8Var) {
        this.f81652v = k8Var;
    }

    public void setPullDownText(String str) {
        this.f81655y = str;
        if (this.A == null || this.B == null) {
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            this.B.setVisibility(8);
        } else {
            this.B.setVisibility(0);
            this.B.setText(str);
        }
    }
}
