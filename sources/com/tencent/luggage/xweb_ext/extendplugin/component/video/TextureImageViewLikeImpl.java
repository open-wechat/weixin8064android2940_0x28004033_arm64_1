package com.tencent.luggage.xweb_ext.extendplugin.component.video;

import af.p;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class TextureImageViewLikeImpl extends ConstraintLayout implements p {

    /* renamed from: v, reason: collision with root package name */
    public final FrameLayout f29252v;

    /* renamed from: w, reason: collision with root package name */
    public final TextureView f29253w;

    /* renamed from: x, reason: collision with root package name */
    public final ImageView f29254x;

    public TextureImageViewLikeImpl(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // af.p
    public Bitmap getBitmap() {
        return this.f29253w.getBitmap();
    }

    @Override // af.p
    public SurfaceTexture getSurfaceTexture() {
        return this.f29253w.getSurfaceTexture();
    }

    public TextureView.SurfaceTextureListener getSurfaceTextureListener() {
        return this.f29253w.getSurfaceTextureListener();
    }

    @Override // af.p
    public void setImageBitmap(Bitmap bitmap) {
        ImageView imageView = this.f29254x;
        if (bitmap == null) {
            imageView.setVisibility(4);
        } else {
            imageView.setImageBitmap(bitmap);
            imageView.setVisibility(0);
        }
    }

    @Override // af.p
    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        this.f29253w.setSurfaceTextureListener(surfaceTextureListener);
    }

    public void setTextureViewHeightWeight(float f16) {
        m2.j("MicroMsg.AppBrand.TextureImageViewLikeImpl", "setTextureViewHeightWeight, heightWeight: " + f16, null);
        FrameLayout frameLayout = this.f29252v;
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) frameLayout.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).height = 0;
        layoutParams.O = f16;
        ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
        frameLayout.setLayoutParams(layoutParams);
    }

    public void setTextureViewWidthWeight(float f16) {
        m2.j("MicroMsg.AppBrand.TextureImageViewLikeImpl", "setTextureViewWidthWeight, widthWeight: " + f16, null);
        FrameLayout frameLayout = this.f29252v;
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) frameLayout.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = 0;
        layoutParams.N = f16;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = -1;
        frameLayout.setLayoutParams(layoutParams);
    }

    public TextureImageViewLikeImpl(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        setId(R.id.f39935z9);
        setBackgroundColor(-16777216);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f29252v = frameLayout;
        addView(frameLayout, -1, -1);
        frameLayout.setId(R.id.f39934z8);
        TextureView textureView = new TextureView(context);
        this.f29253w = textureView;
        frameLayout.addView(textureView, -1, -1);
        ImageView imageView = new ImageView(context);
        this.f29254x = imageView;
        frameLayout.addView(imageView, -1, -1);
        imageView.setVisibility(4);
        c cVar = new c();
        cVar.c(this);
        cVar.e(R.id.f39934z8, 3, R.id.f39935z9, 3, 0);
        cVar.e(R.id.f39934z8, 4, R.id.f39935z9, 4, 0);
        cVar.e(R.id.f39934z8, 1, R.id.f39935z9, 1, 0);
        cVar.e(R.id.f39934z8, 2, R.id.f39935z9, 2, 0);
        cVar.a(this);
        setConstraintSet(null);
    }
}
