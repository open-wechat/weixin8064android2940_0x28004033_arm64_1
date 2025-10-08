package com.tencent.mm.plugin.appbrand.widget.picker;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.picker.f;
import java.text.ParseException;
import java.util.Date;
import java.util.Locale;
import ke1.v;
import xy0.g;

/* loaded from: classes14.dex */
public class AppBrandDatePickerV2 implements f {

    /* renamed from: d, reason: collision with root package name */
    public View f86525d = null;

    /* renamed from: e, reason: collision with root package name */
    public final g f86526e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f86527f;

    /* renamed from: g, reason: collision with root package name */
    public Date f86528g;

    /* renamed from: h, reason: collision with root package name */
    public Date f86529h;

    /* renamed from: i, reason: collision with root package name */
    public int f86530i;

    /* renamed from: m, reason: collision with root package name */
    public int f86531m;

    /* renamed from: n, reason: collision with root package name */
    public int f86532n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f86533o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f86534p;

    public AppBrandDatePickerV2(Context context) {
        this.f86527f = context;
        this.f86526e = new g(context);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public Object currentValue() throws ParseException {
        this.f86526e.f();
        return this.f86533o ? String.format(Locale.US, "%04d-%02d-%02d", Integer.valueOf(this.f86530i), Integer.valueOf(this.f86531m), Integer.valueOf(this.f86532n)) : this.f86534p ? String.format(Locale.US, "%04d-%02d", Integer.valueOf(this.f86530i), Integer.valueOf(this.f86531m)) : String.format(Locale.US, "%04d", Integer.valueOf(this.f86530i));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public View getView() {
        if (this.f86525d == null) {
            this.f86525d = this.f86526e.d();
        }
        return this.f86525d;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public void onAttach(v vVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public void onDetach(v vVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public void onHide(v vVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public void onShow(v vVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public void stopSmoothScrollingAndCalibrateSelectedData() {
        this.f86526e.i();
    }
}
