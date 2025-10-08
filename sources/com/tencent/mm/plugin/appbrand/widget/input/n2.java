package com.tencent.mm.plugin.appbrand.widget.input;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.ba;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public final class n2 extends LinearLayout implements t4 {

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f86289o = 0;

    /* renamed from: d, reason: collision with root package name */
    public View f86290d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f86291e;

    /* renamed from: f, reason: collision with root package name */
    public m2 f86292f;

    /* renamed from: g, reason: collision with root package name */
    public AppBrandNumberKeyboardView f86293g;

    /* renamed from: h, reason: collision with root package name */
    public EditText f86294h;

    /* renamed from: i, reason: collision with root package name */
    public View f86295i;

    /* renamed from: m, reason: collision with root package name */
    public x81.b f86296m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f86297n;

    public n2(Context context) {
        ViewGroup viewGroup;
        super(context);
        this.f86291e = false;
        this.f86296m = null;
        this.f86297n = false;
        super.setId(R.id.f39898y6);
        setOrientation(1);
        setBackgroundColor(-1);
        if (this.f86297n) {
            x81.b bVar = this.f86296m;
            this.f86295i = bVar;
            if (bVar != null && (viewGroup = (ViewGroup) bVar.getParent()) != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandNumberKeyboardPanel", "toolbar is already exsited in a layout,the class of the parent is %s  the id is : %d", viewGroup.getClass().toString(), Integer.valueOf(viewGroup.getId()));
                viewGroup.removeView(this.f86295i);
            }
            addView(this.f86295i);
        }
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, is4.a.b(getContext(), 30));
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.f44235i9, (ViewGroup) null);
        this.f86290d = viewInflate;
        qd1.m.a(viewInflate, Button.class, Integer.valueOf(R.string.gp8), false, null, null, null, null, null, null, null, null, null);
        this.f86290d.setOnClickListener(new l2(this));
        addView(this.f86290d, layoutParams);
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-1, is4.a.b(getContext(), 240));
        AppBrandNumberKeyboardView appBrandNumberKeyboardView = new AppBrandNumberKeyboardView(getContext());
        this.f86293g = appBrandNumberKeyboardView;
        addView(appBrandNumberKeyboardView, layoutParams2);
    }

    public static n2 v(View view, x81.b bVar) {
        n2 n2Var = (n2) view.getRootView().findViewById(R.id.f39898y6);
        g1 g1VarD = g1.d(view);
        if (g1VarD == null) {
            return null;
        }
        if (n2Var == null) {
            n2Var = new n2(view.getContext());
        }
        g1VarD.a(n2Var, false);
        if (n2Var.f86296m != bVar) {
            n2Var.f86296m = bVar;
        }
        return n2Var;
    }

    public EditText getAttachedEditText() {
        return this.f86294h;
    }

    @Override // android.view.View
    public int getMinimumHeight() {
        x81.b bVar;
        ba customViewContainer;
        if (getVisibility() == 0 && this.f86297n && (bVar = this.f86296m) != null && (customViewContainer = bVar.getCustomViewContainer()) != null) {
            ViewGroup viewGroup = customViewContainer.f81391a;
            if ((viewGroup instanceof ViewGroup) && viewGroup.getChildCount() > 0 && viewGroup.getChildAt(0).getLayoutParams() != null) {
                return Math.max(viewGroup.getChildAt(0).getLayoutParams().height, 0);
            }
        }
        return 0;
    }

    public int getPanelHeight() {
        return is4.a.b(getContext(), 270);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeAllViews();
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t4
    public boolean q() {
        WeakHashMap weakHashMap = g4.o1.f235921a;
        return g4.a1.c(this);
    }

    public void setComponentView(boolean z16) {
        this.f86297n = z16;
    }

    @Override // android.view.View
    public void setId(int i16) {
    }

    public <_Input extends EditText & ee1.b> void setInputEditText(_Input _input) {
        this.f86294h = _input;
        this.f86293g.e(_input);
    }

    public <_InputEventReceiver extends ee1.b> void setInputEventReceiver(_InputEventReceiver _inputeventreceiver) {
        this.f86293g.e(_inputeventreceiver);
    }

    public void setOnDoneListener(m2 m2Var) {
        this.f86292f = m2Var;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        m2 m2Var;
        if (getVisibility() == i16 && (getVisibility() == 0 || getVisibility() == 8)) {
            return;
        }
        if (i16 == 0) {
            super.setVisibility(i16);
            return;
        }
        super.setVisibility(8);
        if (this.f86291e || (m2Var = this.f86292f) == null) {
            return;
        }
        this.f86291e = true;
        m2Var.onDone();
        this.f86291e = false;
    }

    public void setXMode(int i16) {
        this.f86293g.setXMode(i16);
    }

    public void u(View view) {
        ViewGroup viewGroup;
        if (view == null || (viewGroup = (ViewGroup) view.getParent()) == null) {
            return;
        }
        viewGroup.removeView(view);
    }

    public void w() {
        View view;
        View view2;
        if (this.f86297n && this.f86295i == null) {
            x81.b bVar = this.f86296m;
            this.f86295i = bVar;
            u(bVar);
            addView(this.f86295i, 0);
        }
        if (this.f86297n && (view2 = this.f86295i) != this.f86296m) {
            u(view2);
            x81.b bVar2 = this.f86296m;
            this.f86295i = bVar2;
            u(bVar2);
            addView(this.f86295i, 0);
        }
        if (this.f86297n && this.f86295i.getParent() != this) {
            u(this.f86295i);
            addView(this.f86295i, 0);
        }
        if (this.f86297n || (view = this.f86295i) == null || view.getParent() != this) {
            return;
        }
        removeView(this.f86295i);
    }
}
