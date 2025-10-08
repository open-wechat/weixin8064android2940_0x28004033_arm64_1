package com.tencent.mm.mj_publisher.finder.widgets.picker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import java.util.Date;
import wy0.e;
import wy0.f;
import xy0.g;

/* loaded from: classes6.dex */
public class MJCustomDatePicker extends FrameLayout {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f65592t = 0;

    /* renamed from: d, reason: collision with root package name */
    public View f65593d;

    /* renamed from: e, reason: collision with root package name */
    public final g f65594e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f65595f;

    /* renamed from: g, reason: collision with root package name */
    public Date f65596g;

    /* renamed from: h, reason: collision with root package name */
    public Date f65597h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f65598i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f65599m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f65600n;

    /* renamed from: o, reason: collision with root package name */
    public int f65601o;

    /* renamed from: p, reason: collision with root package name */
    public int f65602p;

    /* renamed from: q, reason: collision with root package name */
    public int f65603q;

    /* renamed from: r, reason: collision with root package name */
    public e f65604r;

    /* renamed from: s, reason: collision with root package name */
    public f f65605s;

    public MJCustomDatePicker(Context context) {
        super(new ContextThemeWrapper(context, R.style.f50280ve));
        this.f65593d = null;
        this.f65598i = true;
        this.f65599m = true;
        this.f65600n = true;
        this.f65595f = context;
        this.f65594e = new g(context, false);
    }

    public View getView() {
        if (this.f65593d == null) {
            this.f65593d = this.f65594e.d();
        }
        return this.f65593d;
    }

    public void setMaxDate(Long l16) {
        this.f65597h = new Date(l16.longValue());
    }

    public void setMinDate(Long l16) {
        this.f65596g = new Date(l16.longValue());
    }

    public void setOnTimeSelectListener(f fVar) {
        this.f65605s = fVar;
    }

    public void setTimeSelectChangeListener(e eVar) {
        this.f65604r = eVar;
    }

    public MJCustomDatePicker(Context context, AttributeSet attributeSet) {
        super(new ContextThemeWrapper(context, R.style.f50280ve), attributeSet);
        this.f65593d = null;
        this.f65598i = true;
        this.f65599m = true;
        this.f65600n = true;
        this.f65595f = context;
        this.f65594e = new g(context, false);
    }

    public MJCustomDatePicker(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f65593d = null;
        this.f65598i = true;
        this.f65599m = true;
        this.f65600n = true;
        this.f65595f = context;
        this.f65594e = new g(context, false);
    }
}
