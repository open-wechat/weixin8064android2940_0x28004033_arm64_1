package com.tencent.mm.mj_publisher.finder.widgets.picker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import wy0.e;
import wy0.f;
import xy0.g;

/* loaded from: classes6.dex */
public class MJCustomTimePicker extends FrameLayout {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f65606r = 0;

    /* renamed from: d, reason: collision with root package name */
    public View f65607d;

    /* renamed from: e, reason: collision with root package name */
    public final g f65608e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f65609f;

    /* renamed from: g, reason: collision with root package name */
    public int f65610g;

    /* renamed from: h, reason: collision with root package name */
    public int f65611h;

    /* renamed from: i, reason: collision with root package name */
    public int f65612i;

    /* renamed from: m, reason: collision with root package name */
    public int f65613m;

    /* renamed from: n, reason: collision with root package name */
    public int f65614n;

    /* renamed from: o, reason: collision with root package name */
    public int f65615o;

    /* renamed from: p, reason: collision with root package name */
    public e f65616p;

    /* renamed from: q, reason: collision with root package name */
    public f f65617q;

    public MJCustomTimePicker(Context context) {
        super(new ContextThemeWrapper(context, R.style.f50280ve));
        this.f65607d = null;
        this.f65610g = -1;
        this.f65611h = -1;
        this.f65612i = -1;
        this.f65613m = -1;
        this.f65614n = -1;
        this.f65615o = -1;
        this.f65609f = context;
        this.f65608e = new g(context);
    }

    public View getView() {
        if (this.f65607d == null) {
            this.f65607d = this.f65608e.d();
        }
        return this.f65607d;
    }

    public void setOnTimeSelectListener(f fVar) {
        this.f65617q = fVar;
    }

    public void setTimeSelectChangeListener(e eVar) {
        this.f65616p = eVar;
    }

    public MJCustomTimePicker(Context context, AttributeSet attributeSet) {
        super(new ContextThemeWrapper(context, R.style.f50280ve), attributeSet);
        this.f65607d = null;
        this.f65610g = -1;
        this.f65611h = -1;
        this.f65612i = -1;
        this.f65613m = -1;
        this.f65614n = -1;
        this.f65615o = -1;
        this.f65609f = context;
        this.f65608e = new g(context);
    }

    public MJCustomTimePicker(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f65607d = null;
        this.f65610g = -1;
        this.f65611h = -1;
        this.f65612i = -1;
        this.f65613m = -1;
        this.f65614n = -1;
        this.f65615o = -1;
        this.f65609f = context;
        this.f65608e = new g(context);
    }
}
