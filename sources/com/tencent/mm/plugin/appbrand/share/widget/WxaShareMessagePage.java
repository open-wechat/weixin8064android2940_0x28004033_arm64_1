package com.tencent.mm.plugin.appbrand.share.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.ui.widget.ThreeDotsLoadingView;
import java.lang.ref.SoftReference;
import java.util.concurrent.ConcurrentHashMap;
import vt0.k0;
import vt0.l0;
import vt0.m0;
import vt0.n0;
import wt0.d0;
import wt0.r;
import wt0.u;
import yb1.j;
import zb1.a;
import zb1.b;
import zc1.z;

/* loaded from: classes14.dex */
public class WxaShareMessagePage extends LinearLayout implements u, x {

    /* renamed from: d, reason: collision with root package name */
    public TextView f83656d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f83657e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f83658f;

    /* renamed from: g, reason: collision with root package name */
    public ThreeDotsLoadingView f83659g;

    /* renamed from: h, reason: collision with root package name */
    public RelativeLayout f83660h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f83661i;

    /* renamed from: m, reason: collision with root package name */
    public MMSwitchBtn f83662m;

    /* renamed from: n, reason: collision with root package name */
    public ImageView f83663n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f83664o;

    /* renamed from: p, reason: collision with root package name */
    public l0 f83665p;

    /* renamed from: q, reason: collision with root package name */
    public m0 f83666q;

    /* renamed from: r, reason: collision with root package name */
    public View f83667r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f83668s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f83669t;

    public WxaShareMessagePage(Context context) {
        super(context);
        e(context);
    }

    @Override // wt0.u
    public void b() {
        this.f83659g.setVisibility(4);
        this.f83659g.f();
        this.f83657e.setImageBitmap(null);
        this.f83658f.setVisibility(0);
        l0 l0Var = this.f83665p;
        if (l0Var != null) {
            l0Var.a(1);
        }
    }

    @Override // wt0.u
    public void d() {
    }

    public final void e(Context context) {
        View viewInflate = View.inflate(context, R.layout.d_u, this);
        this.f83667r = viewInflate.findViewById(R.id.gdr);
        this.f83657e = (ImageView) viewInflate.findViewById(R.id.cl7);
        this.f83658f = (ImageView) viewInflate.findViewById(R.id.dhg);
        this.f83656d = (TextView) viewInflate.findViewById(R.id.odf);
        this.f83669t = (ImageView) viewInflate.findViewById(R.id.f43697oz4);
        this.f83659g = (ThreeDotsLoadingView) viewInflate.findViewById(R.id.imn);
        View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.bnp, (ViewGroup) viewInflate, false);
        this.f83663n = (ImageView) viewInflate2.findViewById(R.id.mt8);
        this.f83664o = (TextView) viewInflate2.findViewById(R.id.mt9);
        this.f83660h = (RelativeLayout) viewInflate.findViewById(R.id.oe9);
        this.f83661i = (ImageView) viewInflate.findViewById(R.id.he_);
        this.f83662m = (MMSwitchBtn) viewInflate.findViewById(R.id.oe8);
        ((ViewGroup) viewInflate.findViewById(R.id.cg7)).addView(viewInflate2);
        setGravity(17);
        this.f83661i.setOnClickListener(new a(this));
        setTag(R.id.a0m, Boolean.FALSE);
        this.f83662m.setSwitchListener(new b(this));
    }

    public ImageView getCoverImageView() {
        return this.f83657e;
    }

    public ImageView getErrorImageView() {
        return this.f83658f;
    }

    public ThreeDotsLoadingView getLoadingView() {
        return this.f83659g;
    }

    public ImageView getVideoIcon() {
        return this.f83669t;
    }

    public int getWidgetHeight() {
        return z.c(180);
    }

    public int getWidgetWidth() {
        return z.c(224);
    }

    @Override // wt0.i0
    public String key() {
        return zc1.l0.a(this);
    }

    @androidx.lifecycle.l0(m.ON_DESTROY)
    public void onActivityDestroyed() {
        this.f83659g.f();
        d0.f417016a.e(this);
    }

    @Override // wt0.u
    public void onBitmapLoaded(Bitmap bitmap) {
        this.f83659g.setVisibility(4);
        this.f83659g.f();
        if (bitmap == null || bitmap.isRecycled()) {
            this.f83657e.setImageBitmap(null);
            this.f83658f.setVisibility(0);
        } else {
            this.f83657e.setImageBitmap(bitmap);
            this.f83658f.setVisibility(4);
        }
        l0 l0Var = this.f83665p;
        if (l0Var != null) {
            l0Var.a(0);
        }
    }

    public void setImageData(Bitmap bitmap) {
        r rVar;
        this.f83657e.setVisibility(0);
        this.f83659g.setVisibility(4);
        this.f83658f.setVisibility(4);
        if (bitmap == null || bitmap.isRecycled()) {
            this.f83657e.setImageBitmap(null);
            return;
        }
        if (this.f83668s) {
            this.f83657e.setImageBitmap(bitmap);
            return;
        }
        j jVar = (j) ((n0) bv4.n0.c(n0.class));
        jVar.getClass();
        String str = String.format("%d-%d-dp", 112, 90);
        SoftReference softReference = (SoftReference) ((ConcurrentHashMap) jVar.f433597e).get(str);
        if (softReference == null || (rVar = (r) softReference.get()) == null) {
            synchronized (jVar) {
                SoftReference softReference2 = (SoftReference) ((ConcurrentHashMap) jVar.f433597e).get(str);
                if (softReference2 == null || (rVar = (r) softReference2.get()) == null) {
                    xb1.b bVar = new xb1.b(is4.a.b(a3.f181960a, 112), is4.a.b(a3.f181960a, 90));
                    ((ConcurrentHashMap) jVar.f433597e).put(str, new SoftReference(bVar));
                    rVar = bVar;
                }
            }
        }
        this.f83657e.setImageBitmap(rVar.c(bitmap));
    }

    public void setImageUrl(String str) {
        this.f83659g.setVisibility(0);
        this.f83659g.e();
        this.f83658f.setVisibility(4);
        this.f83657e.setVisibility(0);
        if (!this.f83668s) {
            d0.f417016a.n(this, str, null, ((j) ((n0) bv4.n0.c(n0.class))).fa(112, 90));
            return;
        }
        d0.f417016a.n(this, str, null, ((j) ((n0) bv4.n0.c(n0.class))).ga(112, 90, k0.DECODE_TYPE_ORIGIN));
    }

    public void setOnLoadImageResult(l0 l0Var) {
        this.f83665p = l0Var;
    }

    public void setTitle(String str) {
        this.f83656d.setText(str);
    }

    public WxaShareMessagePage(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e(context);
    }

    public WxaShareMessagePage(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        e(context);
    }
}
