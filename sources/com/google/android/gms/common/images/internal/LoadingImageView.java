package com.google.android.gms.common.images.internal;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.google.android.gms.base.R;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.images.ImageManager;
import com.google.android.gms.common.images.ImageRequest;
import com.google.android.gms.common.internal.Asserts;
import com.google.android.gms.common.util.PlatformVersion;

/* loaded from: classes11.dex */
public final class LoadingImageView extends ImageView {
    public static final int ASPECT_RATIO_ADJUST_HEIGHT = 2;
    public static final int ASPECT_RATIO_ADJUST_NONE = 0;
    public static final int ASPECT_RATIO_ADJUST_WIDTH = 1;
    private static ImageManager zzqm;
    private ImageManager.OnImageLoadedListener mOnImageLoadedListener;
    private int mPostProcessingFlags;
    private boolean zzpl;
    private boolean zzpm;
    private Uri zzqn;
    private int zzqo;
    private boolean zzqp;
    private int zzqq;
    private ClipPathProvider zzqr;
    private int zzqs;
    private float zzqt;

    public interface ClipPathProvider {
        Path getClipPath(int i16, int i17);
    }

    public LoadingImageView(Context context) {
        this(context, null, 0);
    }

    private final void zzc(boolean z16) {
        ImageManager.OnImageLoadedListener onImageLoadedListener = this.mOnImageLoadedListener;
        if (onImageLoadedListener != null) {
            onImageLoadedListener.onImageLoaded(this.zzqn, null, z16);
        }
    }

    public final void clearAspectRatioAdjust() {
        if (this.zzqs != 0) {
            this.zzqs = 0;
            requestLayout();
        }
    }

    public final void clearImage() {
        loadUri(null);
        this.zzqp = true;
    }

    public final int getLoadedNoDataPlaceholderResId() {
        return this.zzqo;
    }

    public final Uri getLoadedUri() {
        return this.zzqn;
    }

    public final void loadUri(Uri uri) {
        loadUri(uri, 0, true, false);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        ClipPathProvider clipPathProvider = this.zzqr;
        if (clipPathProvider != null) {
            canvas.clipPath(clipPathProvider.getClipPath(getWidth(), getHeight()));
        }
        super.onDraw(canvas);
        int i16 = this.zzqq;
        if (i16 != 0) {
            canvas.drawColor(i16);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i16, int i17) {
        int measuredHeight;
        int measuredWidth;
        super.onMeasure(i16, i17);
        int i18 = this.zzqs;
        if (i18 == 1) {
            measuredHeight = getMeasuredHeight();
            measuredWidth = (int) (measuredHeight * this.zzqt);
        } else {
            if (i18 != 2) {
                return;
            }
            measuredWidth = getMeasuredWidth();
            measuredHeight = (int) (measuredWidth / this.zzqt);
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
    }

    public final void setCircleCropEnabled(boolean z16) {
        this.mPostProcessingFlags = z16 ? this.mPostProcessingFlags | 1 : this.mPostProcessingFlags & (-2);
    }

    public final void setClipPathProvider(ClipPathProvider clipPathProvider) {
        this.zzqr = clipPathProvider;
        if (PlatformVersion.isAtLeastJellyBean()) {
            return;
        }
        setLayerType(1, null);
    }

    public final void setCrossFadeAlwaysEnabled(boolean z16) {
        this.zzpm = z16;
    }

    public final void setCrossFadeEnabled(boolean z16) {
        this.zzpl = z16;
    }

    public final void setImageAspectRatioAdjust(int i16, float f16) {
        Asserts.checkState(i16 == 0 || i16 == 1 || i16 == 2);
        Asserts.checkState(f16 > 0.0f);
        this.zzqs = i16;
        this.zzqt = f16;
        requestLayout();
    }

    public final void setLoadedNoDataPlaceholderResId(int i16) {
        this.zzqo = i16;
    }

    public final void setLoadedUri(Uri uri) {
        this.zzqn = uri;
    }

    public final void setOnImageLoadedListener(ImageManager.OnImageLoadedListener onImageLoadedListener) {
        this.mOnImageLoadedListener = onImageLoadedListener;
    }

    public final void setTintColor(int i16) {
        this.zzqq = i16;
        setColorFilter(i16 != 0 ? ColorFilters.COLOR_FILTER_BW : null);
        invalidate();
    }

    public final void setTintColorId(int i16) {
        Resources resources;
        setTintColor((i16 <= 0 || (resources = getResources()) == null) ? 0 : resources.getColor(i16));
    }

    public LoadingImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void loadUri(Uri uri, int i16) {
        loadUri(uri, i16, true, false);
    }

    public LoadingImageView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.zzqo = 0;
        this.zzpl = true;
        this.zzpm = false;
        this.zzqp = false;
        this.zzqq = 0;
        this.mPostProcessingFlags = 0;
        this.zzqs = 0;
        this.zzqt = 1.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.LoadingImageView);
        this.zzqs = typedArrayObtainStyledAttributes.getInt(R.styleable.LoadingImageView_imageAspectRatioAdjust, 0);
        this.zzqt = typedArrayObtainStyledAttributes.getFloat(R.styleable.LoadingImageView_imageAspectRatio, 1.0f);
        setCircleCropEnabled(typedArrayObtainStyledAttributes.getBoolean(R.styleable.LoadingImageView_circleCrop, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void loadUri(Uri uri, int i16, boolean z16) {
        loadUri(uri, i16, z16, false);
    }

    public final void loadUri(Uri uri, int i16, boolean z16, boolean z17) {
        boolean zEquals;
        boolean z18 = true;
        Uri uri2 = this.zzqn;
        if (uri != null) {
            zEquals = uri.equals(uri2);
        } else {
            zEquals = uri2 == null;
        }
        if (zEquals) {
            if (this.zzqn != null) {
                zzc(true);
                return;
            } else if (this.zzqo == i16) {
                zzc(false);
                return;
            }
        }
        if (zzqm == null) {
            zzqm = ImageManager.create(getContext(), getContext().getApplicationContext().getPackageName().equals(GooglePlayServicesUtilLight.GOOGLE_PLAY_GAMES_PACKAGE));
        }
        if (!this.zzpm && !this.zzqp) {
            z18 = false;
        }
        this.zzqp = false;
        ImageRequest.ImageViewImageRequest imageViewImageRequest = new ImageRequest.ImageViewImageRequest(this, uri);
        imageViewImageRequest.setNoDataPlaceholder(i16);
        imageViewImageRequest.setCrossFadeEnabled(this.zzpl);
        imageViewImageRequest.setCrossFadeAlwaysEnabled(z18);
        imageViewImageRequest.setLoadingPlaceholderEnabled(z16);
        imageViewImageRequest.setPostProcessingFlags(this.mPostProcessingFlags);
        imageViewImageRequest.setOnImageLoadedListener(this.mOnImageLoadedListener);
        imageViewImageRequest.setUseNewDrawable(z17);
        zzqm.loadImage(imageViewImageRequest);
    }
}
