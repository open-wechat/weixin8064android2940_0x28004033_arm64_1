package com.tencent.mm.ui.widget.dialog;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.nk;

/* loaded from: classes6.dex */
public class x3 extends androidx.appcompat.app.i0 {

    /* renamed from: f, reason: collision with root package name */
    public final Context f198652f;

    /* renamed from: g, reason: collision with root package name */
    public FrameLayout f198653g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f198654h;

    public x3(Context context, int i16) {
        super(context, i16 == 0 ? R.style.f49672fd : i16);
        this.f198654h = true;
        this.f198652f = context;
        v(1);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        w();
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setLayout(-1, -1);
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(y(0, view, null));
    }

    public final void w() {
        if (this.f198653g == null || x()) {
            return;
        }
        Context context = this.f198652f;
        int iC = (!nk.f(context) || Build.VERSION.SDK_INT >= 30) ? 0 : nk.c(context);
        androidx.coordinatorlayout.widget.c cVar = (androidx.coordinatorlayout.widget.c) this.f198653g.getLayoutParams();
        cVar.setMargins(0, 0, 0, iC);
        this.f198653g.setLayoutParams(cVar);
    }

    public final boolean x() {
        return this.f198652f.getResources().getConfiguration().orientation == 2;
    }

    public final View y(int i16, View view, ViewGroup.LayoutParams layoutParams) {
        Window window = getWindow();
        if (x()) {
            window.setGravity(1);
            window.setWindowAnimations(R.style.f49605dq);
        } else {
            window.setGravity(80);
            window.setWindowAnimations(R.style.f49605dq);
        }
        boolean z16 = false;
        window.getDecorView().setPadding(0, 0, 0, 0);
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (x()) {
            attributes.width = -2;
            attributes.height = -2;
        } else {
            attributes.width = -1;
            attributes.height = -2;
        }
        window.setAttributes(attributes);
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(this.f198652f).inflate(R.layout.c7o, (ViewGroup) null);
        View viewFindViewById = viewGroup.findViewById(R.id.ohv);
        if (i16 != 0 && view == null) {
            view = getLayoutInflater().inflate(i16, viewGroup, false);
        }
        if (x()) {
            this.f198653g = (FrameLayout) viewGroup.findViewById(R.id.jhd);
        } else {
            this.f198653g = (FrameLayout) viewGroup.findViewById(R.id.jhc);
            w();
        }
        this.f198653g.setVisibility(0);
        if (layoutParams == null) {
            this.f198653g.addView(view);
        } else {
            this.f198653g.addView(view, layoutParams);
        }
        TypedValue typedValue = new TypedValue();
        if (getContext().getTheme().resolveAttribute(android.R.attr.windowCloseOnTouchOutside, typedValue, true)) {
            z16 = typedValue.data != 0;
        }
        if (z16) {
            viewFindViewById.setOnClickListener(new w3(this));
        }
        return viewGroup;
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(y(0, view, layoutParams));
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void setContentView(int i16) {
        super.setContentView(y(i16, null, null));
    }
}
