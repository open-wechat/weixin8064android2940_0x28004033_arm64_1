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
public class c extends androidx.appcompat.app.i0 {

    /* renamed from: f, reason: collision with root package name */
    public final Context f198360f;

    /* renamed from: g, reason: collision with root package name */
    public FrameLayout f198361g;

    public c(Context context) {
        super(context, R.style.f49672fd);
        this.f198360f = context;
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
        super.setContentView(z(0, view, null));
    }

    public final void w() {
        Context context = this.f198360f;
        int iC = (!nk.f(context) || Build.VERSION.SDK_INT >= 30) ? 0 : nk.c(context);
        if (!x()) {
            FrameLayout frameLayout = this.f198361g;
            if (frameLayout != null) {
                androidx.coordinatorlayout.widget.c cVar = (androidx.coordinatorlayout.widget.c) frameLayout.getLayoutParams();
                cVar.setMargins(0, 0, 0, iC);
                this.f198361g.setLayoutParams(cVar);
                return;
            }
            return;
        }
        FrameLayout frameLayout2 = this.f198361g;
        if (frameLayout2 != null) {
            androidx.coordinatorlayout.widget.c cVar2 = (androidx.coordinatorlayout.widget.c) frameLayout2.getLayoutParams();
            if (getWindow().getWindowManager().getDefaultDisplay().getRotation() == 1) {
                cVar2.setMargins(0, 0, iC, 0);
            } else if (getWindow().getWindowManager().getDefaultDisplay().getRotation() == 3) {
                cVar2.setMargins(iC, 0, 0, 0);
            }
            this.f198361g.setLayoutParams(cVar2);
        }
    }

    public boolean x() {
        return this.f198360f.getResources().getConfiguration().orientation == 2;
    }

    public boolean y() {
        TypedValue typedValue = new TypedValue();
        return getContext().getTheme().resolveAttribute(android.R.attr.windowCloseOnTouchOutside, typedValue, true) && typedValue.data != 0;
    }

    public final View z(int i16, View view, ViewGroup.LayoutParams layoutParams) {
        Window window = getWindow();
        if (x()) {
            window.setGravity(5);
            window.setWindowAnimations(R.style.f50028ot);
        } else {
            window.setGravity(80);
            window.setWindowAnimations(R.style.f49604dp);
        }
        window.getDecorView().setPadding(0, 0, 0, 0);
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (x()) {
            attributes.width = -2;
            attributes.height = -1;
        } else {
            attributes.width = -1;
            attributes.height = -2;
        }
        window.setAttributes(attributes);
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(this.f198360f).inflate(R.layout.bxj, (ViewGroup) null);
        View viewFindViewById = viewGroup.findViewById(R.id.ohv);
        if (i16 != 0 && view == null) {
            view = getLayoutInflater().inflate(i16, viewGroup, false);
        }
        if (x()) {
            this.f198361g = (FrameLayout) viewGroup.findViewById(R.id.jhe);
        } else {
            this.f198361g = (FrameLayout) viewGroup.findViewById(R.id.jhc);
        }
        w();
        this.f198361g.setVisibility(0);
        if (layoutParams == null) {
            this.f198361g.addView(view);
        } else {
            this.f198361g.addView(view, layoutParams);
        }
        if (y()) {
            viewFindViewById.setOnClickListener(new b(this));
        }
        return viewGroup;
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(z(0, view, layoutParams));
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void setContentView(int i16) {
        super.setContentView(z(i16, null, null));
    }
}
