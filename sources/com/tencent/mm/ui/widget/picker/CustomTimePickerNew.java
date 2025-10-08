package com.tencent.mm.ui.widget.picker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;

/* loaded from: classes14.dex */
public class CustomTimePickerNew extends FrameLayout {

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f198813s = 0;

    /* renamed from: d, reason: collision with root package name */
    public View f198814d;

    /* renamed from: e, reason: collision with root package name */
    public final xy0.g f198815e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f198816f;

    /* renamed from: g, reason: collision with root package name */
    public int f198817g;

    /* renamed from: h, reason: collision with root package name */
    public int f198818h;

    /* renamed from: i, reason: collision with root package name */
    public int f198819i;

    /* renamed from: m, reason: collision with root package name */
    public int f198820m;

    /* renamed from: n, reason: collision with root package name */
    public int f198821n;

    /* renamed from: o, reason: collision with root package name */
    public int f198822o;

    /* renamed from: p, reason: collision with root package name */
    public int f198823p;

    /* renamed from: q, reason: collision with root package name */
    public int f198824q;

    /* renamed from: r, reason: collision with root package name */
    public wy0.e f198825r;

    public CustomTimePickerNew(Context context) {
        super(new ContextThemeWrapper(context, R.style.f50280ve));
        this.f198814d = null;
        this.f198817g = -1;
        this.f198818h = -1;
        this.f198819i = -1;
        this.f198820m = -1;
        this.f198821n = -1;
        this.f198822o = -1;
        this.f198816f = context;
        this.f198815e = new xy0.g(context);
    }

    public View getView() {
        if (this.f198814d == null) {
            this.f198814d = this.f198815e.d();
        }
        return this.f198814d;
    }

    public void setOnTimeSelectListener(wy0.f fVar) {
    }

    public void setTimeSelectChangeListener(wy0.e eVar) {
        this.f198825r = eVar;
    }

    public CustomTimePickerNew(Context context, AttributeSet attributeSet) {
        super(new ContextThemeWrapper(context, R.style.f50280ve), attributeSet);
        this.f198814d = null;
        this.f198817g = -1;
        this.f198818h = -1;
        this.f198819i = -1;
        this.f198820m = -1;
        this.f198821n = -1;
        this.f198822o = -1;
        this.f198816f = context;
        this.f198815e = new xy0.g(context);
    }

    public CustomTimePickerNew(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f198814d = null;
        this.f198817g = -1;
        this.f198818h = -1;
        this.f198819i = -1;
        this.f198820m = -1;
        this.f198821n = -1;
        this.f198822o = -1;
        this.f198816f = context;
        this.f198815e = new xy0.g(context);
    }
}
