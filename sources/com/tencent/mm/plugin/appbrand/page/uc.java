package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.capsulebar.AppBrandCapsuleBarPlaceHolderView;
import com.tencent.mm.ui.gk;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public class uc extends FrameLayout implements rd1.i {

    /* renamed from: d, reason: collision with root package name */
    public final p5 f82046d;

    /* renamed from: e, reason: collision with root package name */
    public rd1.l f82047e;

    /* renamed from: f, reason: collision with root package name */
    public rd1.b f82048f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f82049g;

    public uc(Context context, p5 p5Var) {
        super(context);
        this.f82049g = false;
        this.f82046d = p5Var;
        h21.f fVarW0 = p5Var.W0();
        if (fVarW0 == null) {
            return;
        }
        int iL = -1;
        if ("custom".equalsIgnoreCase(fVarW0.f258318c)) {
            rd1.l lVar = new rd1.l(getContext());
            this.f82047e = lVar;
            lVar.setActuallyVisible(false);
            rd1.b bVar = (rd1.b) p5Var.X.a(getContext(), rd1.b.class);
            this.f82048f = bVar;
            bVar.setFullscreenMode(false);
            this.f82048f.l(true, rd1.h0.PageConfig);
            try {
                cb1.v vVar = p5Var.getRuntime().f70493y;
                AppBrandCapsuleBarPlaceHolderView capsuleView = this.f82048f.getCapsuleView();
                if (capsuleView != null) {
                    cb1.i iVar = vVar.f21685c;
                    if (iVar == null) {
                        kotlin.jvm.internal.o.o("capsuleBarView");
                        throw null;
                    }
                    capsuleView.setFixedWidth(iVar.getCapsuleContentAreaView().getMeasuredWidth());
                } else {
                    vVar.getClass();
                }
            } catch (NullPointerException unused) {
            }
            b();
            this.f82047e.addView(this.f82048f);
            addView(this.f82047e, -1, -2);
        }
        try {
            iL = zc1.z.l(fVarW0.f258322g);
        } catch (Exception unused2) {
        }
        setBackgroundColor(iL);
    }

    public final void a() {
        if (this.f82048f != null) {
            if (getVisibility() == 0) {
                WeakHashMap weakHashMap = g4.o1.f235921a;
                if (g4.a1.b(this)) {
                    this.f82048f.setLoadingIconVisibility(true);
                    this.f82047e.setActuallyVisible(true);
                    return;
                }
            }
            this.f82048f.setLoadingIconVisibility(false);
            this.f82047e.setActuallyVisible(false);
        }
    }

    public final void b() {
        if (this.f82048f == null) {
            return;
        }
        p5 p5Var = this.f82046d;
        if (TextUtils.isEmpty(p5Var.H.getMainTitle())) {
            this.f82048f.setMainTitle(getContext().getString(R.string.it));
        } else {
            this.f82048f.setMainTitle(p5Var.H.getMainTitle());
        }
        this.f82048f.setNavHidden(p5Var.H.f344379v);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i16) {
        if (i16 == 0) {
            setWillNotDraw(true);
            return;
        }
        int i17 = i16 | (-16777216);
        setWillNotDraw(false);
        super.setBackgroundColor(i17);
        rd1.b bVar = this.f82048f;
        if (bVar != null) {
            bVar.setBackgroundAlpha(1.0d);
            this.f82048f.setBackgroundColor(i17);
            this.f82048f.setForegroundStyle(!gk.g(i17));
        }
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        super.setVisibility(i16);
        a();
    }
}
