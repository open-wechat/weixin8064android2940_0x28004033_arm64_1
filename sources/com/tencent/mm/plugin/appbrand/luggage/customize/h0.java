package com.tencent.mm.plugin.appbrand.luggage.customize;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.plugin.gif.MMAnimateView;
import nt0.i2;

/* loaded from: classes8.dex */
public class h0 extends FrameLayout implements xd1.a {

    /* renamed from: d */
    public ImageView f80625d;

    /* renamed from: e */
    public MMAnimateView f80626e;

    /* renamed from: f */
    public boolean f80627f;

    /* renamed from: g */
    public o61.c f80628g;

    /* renamed from: h */
    public i2 f80629h;

    /* JADX WARN: Illegal instructions before constructor call */
    public h0(i0 i0Var, Context context) {
        Context contextA = com.tencent.mm.plugin.appbrand.jsapi.coverview.d.a(context);
        super(contextA, null, 0);
        this.f80628g = null;
        MMAnimateView mMAnimateView = new MMAnimateView(contextA, null);
        this.f80626e = mMAnimateView;
        addView(mMAnimateView, new ViewGroup.LayoutParams(-1, -1));
        this.f80626e.setVisibility(8);
        this.f80626e.setBoundaryCheckInvalid(true);
        ImageView imageView = new ImageView(contextA);
        this.f80625d = imageView;
        addView(imageView, new ViewGroup.LayoutParams(-1, -1));
        this.f80625d.setVisibility(8);
    }

    @Override // c41.j
    public boolean a() {
        return this.f80627f;
    }

    @Override // xd1.a
    public i2 getKeyValueSet() {
        return this.f80629h;
    }

    @Override // o61.b
    public o61.c getReferrerPolicy() {
        return this.f80628g;
    }

    @Override // xd1.a
    public View getView() {
        return this;
    }

    @Override // xd1.d
    public void setImageBitmap(Bitmap bitmap) {
        this.f80626e.setVisibility(8);
        this.f80625d.setVisibility(0);
        this.f80625d.setImageBitmap(bitmap);
    }

    @Override // xd1.c
    public void setImageByteArray(byte[] bArr) {
        this.f80626e.setVisibility(0);
        this.f80625d.setVisibility(8);
        this.f80626e.u(bArr, "");
    }

    public void setImageFilePath(String str) {
        this.f80626e.setVisibility(0);
        this.f80625d.setVisibility(8);
        this.f80626e.setImageFilePath(str);
    }

    public void setInterceptEvent(boolean z16) {
        this.f80627f = z16;
    }

    @Override // xd1.a
    public void setKeyValueSet(i2 i2Var) {
        this.f80629h = i2Var;
    }

    @Override // o61.b
    public void setReferrerPolicy(o61.c cVar) {
        this.f80628g = cVar;
    }

    @Override // xd1.d
    public void setScaleType(ImageView.ScaleType scaleType) {
        this.f80625d.setScaleType(scaleType);
        this.f80626e.setScaleType(scaleType);
    }
}
