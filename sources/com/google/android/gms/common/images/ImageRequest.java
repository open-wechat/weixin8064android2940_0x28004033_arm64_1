package com.google.android.gms.common.images;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.common.images.ImageManager;
import com.google.android.gms.common.images.internal.CrossFadingDrawable;
import com.google.android.gms.common.images.internal.ImageUtils;
import com.google.android.gms.common.images.internal.LoadingImageView;
import com.google.android.gms.common.images.internal.PostProcessedResourceCache;
import com.google.android.gms.common.internal.Asserts;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.util.PlatformVersion;
import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
public abstract class ImageRequest {
    protected int mNoDataPlaceholderResId;
    protected ImageManager.OnImageLoadedListener mOnImageLoadedListener;
    protected int mPostProcessingFlags;
    final zza zzpk;
    protected int mLoadingPlaceholderResId = 0;
    protected boolean mUseNewDrawable = false;
    private boolean zzpl = true;
    private boolean zzpm = false;
    private boolean zzpn = true;

    public static final class ImageViewImageRequest extends ImageRequest {
        private WeakReference<ImageView> zzpo;

        public ImageViewImageRequest(ImageView imageView, int i16) {
            super(null, i16);
            Asserts.checkNotNull(imageView);
            this.zzpo = new WeakReference<>(imageView);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof ImageViewImageRequest)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            ImageView imageView = this.zzpo.get();
            ImageView imageView2 = ((ImageViewImageRequest) obj).zzpo.get();
            return (imageView2 == null || imageView == null || !Objects.equal(imageView2, imageView)) ? false : true;
        }

        public final int hashCode() {
            return 0;
        }

        @Override // com.google.android.gms.common.images.ImageRequest
        public final void loadImage(Drawable drawable, boolean z16, boolean z17, boolean z18) {
            ImageView imageView = this.zzpo.get();
            if (imageView != null) {
                boolean z19 = (z17 || z18) ? false : true;
                if (z19 && (imageView instanceof LoadingImageView)) {
                    int loadedNoDataPlaceholderResId = ((LoadingImageView) imageView).getLoadedNoDataPlaceholderResId();
                    int i16 = this.mNoDataPlaceholderResId;
                    if (i16 != 0 && loadedNoDataPlaceholderResId == i16) {
                        return;
                    }
                }
                boolean zShouldCrossFade = shouldCrossFade(z16, z17);
                if (this.mUseNewDrawable && drawable != null) {
                    drawable = drawable.getConstantState().newDrawable();
                }
                if (zShouldCrossFade) {
                    drawable = createTransitionDrawable(imageView.getDrawable(), drawable);
                }
                imageView.setImageDrawable(drawable);
                if (imageView instanceof LoadingImageView) {
                    LoadingImageView loadingImageView = (LoadingImageView) imageView;
                    loadingImageView.setLoadedUri(z18 ? this.zzpk.uri : null);
                    loadingImageView.setLoadedNoDataPlaceholderResId(z19 ? this.mNoDataPlaceholderResId : 0);
                }
                if (zShouldCrossFade) {
                    ((CrossFadingDrawable) drawable).startTransition(250);
                }
            }
        }

        public ImageViewImageRequest(ImageView imageView, Uri uri) {
            super(uri, 0);
            Asserts.checkNotNull(imageView);
            this.zzpo = new WeakReference<>(imageView);
        }
    }

    public static final class ListenerImageRequest extends ImageRequest {
        private WeakReference<ImageManager.OnImageLoadedListener> zzpp;

        public ListenerImageRequest(ImageManager.OnImageLoadedListener onImageLoadedListener, Uri uri) {
            super(uri, 0);
            Asserts.checkNotNull(onImageLoadedListener);
            this.zzpp = new WeakReference<>(onImageLoadedListener);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof ListenerImageRequest)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            ListenerImageRequest listenerImageRequest = (ListenerImageRequest) obj;
            ImageManager.OnImageLoadedListener onImageLoadedListener = this.zzpp.get();
            ImageManager.OnImageLoadedListener onImageLoadedListener2 = listenerImageRequest.zzpp.get();
            return onImageLoadedListener2 != null && onImageLoadedListener != null && Objects.equal(onImageLoadedListener2, onImageLoadedListener) && Objects.equal(listenerImageRequest.zzpk, this.zzpk);
        }

        public final int hashCode() {
            return Objects.hashCode(this.zzpk);
        }

        @Override // com.google.android.gms.common.images.ImageRequest
        public final void loadImage(Drawable drawable, boolean z16, boolean z17, boolean z18) {
            ImageManager.OnImageLoadedListener onImageLoadedListener;
            if (z17 || (onImageLoadedListener = this.zzpp.get()) == null) {
                return;
            }
            onImageLoadedListener.onImageLoaded(this.zzpk.uri, drawable, z18);
        }
    }

    public static final class PostProcessingFlags {
        public static final int CIRCLE_CROP = 1;
    }

    public static final class TextViewImageRequest extends ImageRequest {
        public static final int POSITION_BOTTOM = 3;
        public static final int POSITION_END = 2;
        public static final int POSITION_START = 0;
        public static final int POSITION_TOP = 1;
        private WeakReference<TextView> zzpq;
        private int zzpr;

        /* JADX WARN: Removed duplicated region for block: B:11:0x0016  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public TextViewImageRequest(android.widget.TextView r3, int r4, int r5) {
            /*
                r2 = this;
                r0 = 0
                r2.<init>(r0, r5)
                r5 = -1
                r2.zzpr = r5
                com.google.android.gms.common.internal.Asserts.checkNotNull(r3)
                if (r4 == 0) goto L16
                r5 = 1
                if (r4 == r5) goto L16
                r0 = 2
                if (r4 == r0) goto L16
                r0 = 3
                if (r4 == r0) goto L16
                goto L17
            L16:
                r5 = 0
            L17:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r1 = 29
                r0.<init>(r1)
                java.lang.String r1 = "Invalid position: "
                r0.append(r1)
                r0.append(r4)
                java.lang.String r0 = r0.toString()
                com.google.android.gms.common.internal.Asserts.checkState(r5, r0)
                java.lang.ref.WeakReference r5 = new java.lang.ref.WeakReference
                r5.<init>(r3)
                r2.zzpq = r5
                r2.zzpr = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.images.ImageRequest.TextViewImageRequest.<init>(android.widget.TextView, int, int):void");
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof TextViewImageRequest)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            TextViewImageRequest textViewImageRequest = (TextViewImageRequest) obj;
            TextView textView = this.zzpq.get();
            TextView textView2 = textViewImageRequest.zzpq.get();
            return textView2 != null && textView != null && Objects.equal(textView2, textView) && Objects.equal(Integer.valueOf(textViewImageRequest.zzpr), Integer.valueOf(this.zzpr));
        }

        public final int hashCode() {
            return Objects.hashCode(Integer.valueOf(this.zzpr));
        }

        @Override // com.google.android.gms.common.images.ImageRequest
        public final void loadImage(Drawable drawable, boolean z16, boolean z17, boolean z18) {
            TextView textView = this.zzpq.get();
            if (textView != null) {
                int i16 = this.zzpr;
                boolean zShouldCrossFade = shouldCrossFade(z16, z17);
                Drawable[] compoundDrawablesRelative = PlatformVersion.isAtLeastJellyBeanMR1() ? textView.getCompoundDrawablesRelative() : textView.getCompoundDrawables();
                Drawable drawable2 = compoundDrawablesRelative[i16];
                if (zShouldCrossFade) {
                    drawable = createTransitionDrawable(drawable2, drawable);
                }
                Drawable drawable3 = i16 == 0 ? drawable : compoundDrawablesRelative[0];
                Drawable drawable4 = i16 == 1 ? drawable : compoundDrawablesRelative[1];
                Drawable drawable5 = i16 == 2 ? drawable : compoundDrawablesRelative[2];
                Drawable drawable6 = i16 == 3 ? drawable : compoundDrawablesRelative[3];
                if (PlatformVersion.isAtLeastJellyBeanMR1()) {
                    textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable3, drawable4, drawable5, drawable6);
                } else {
                    textView.setCompoundDrawablesWithIntrinsicBounds(drawable3, drawable4, drawable5, drawable6);
                }
                if (zShouldCrossFade) {
                    ((CrossFadingDrawable) drawable).startTransition(250);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TextViewImageRequest(TextView textView, int i16, Uri uri) {
            super(uri, 0);
            boolean z16 = false;
            this.zzpr = -1;
            Asserts.checkNotNull(textView);
            if (i16 != 0 && i16 != 1 && i16 != 2 && i16 != 3) {
                z16 = true;
            }
            StringBuilder sb6 = new StringBuilder(29);
            sb6.append("Invalid position: ");
            sb6.append(i16);
            Asserts.checkState(z16, sb6.toString());
            this.zzpq = new WeakReference<>(textView);
            this.zzpr = i16;
        }
    }

    public static final class zza {
        public final Uri uri;

        public zza(Uri uri) {
            this.uri = uri;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof zza)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            return Objects.equal(((zza) obj).uri, this.uri);
        }

        public final int hashCode() {
            return Objects.hashCode(this.uri);
        }
    }

    public ImageRequest(Uri uri, int i16) {
        this.mNoDataPlaceholderResId = 0;
        this.zzpk = new zza(uri);
        this.mNoDataPlaceholderResId = i16;
    }

    private final Drawable zza(Context context, PostProcessedResourceCache postProcessedResourceCache, int i16) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        int i17 = this.mPostProcessingFlags;
        if (i17 <= 0) {
            return resources.getDrawable(i16);
        }
        PostProcessedResourceCache.PostProcessedResource postProcessedResource = new PostProcessedResourceCache.PostProcessedResource(i16, i17);
        Drawable drawableFrameDrawableInCircle = (Drawable) postProcessedResourceCache.get(postProcessedResource);
        if (drawableFrameDrawableInCircle == null) {
            Drawable drawable = resources.getDrawable(i16);
            drawableFrameDrawableInCircle = (this.mPostProcessingFlags & 1) != 0 ? frameDrawableInCircle(resources, drawable) : drawable;
            postProcessedResourceCache.put(postProcessedResource, drawableFrameDrawableInCircle);
        }
        return drawableFrameDrawableInCircle;
    }

    public CrossFadingDrawable createTransitionDrawable(Drawable drawable, Drawable drawable2) {
        if (drawable == null) {
            drawable = null;
        } else if (drawable instanceof CrossFadingDrawable) {
            drawable = ((CrossFadingDrawable) drawable).getEndDrawable();
        }
        return new CrossFadingDrawable(drawable, drawable2);
    }

    public Drawable frameDrawableInCircle(Resources resources, Drawable drawable) {
        return ImageUtils.frameDrawableInCircle(resources, drawable);
    }

    public abstract void loadImage(Drawable drawable, boolean z16, boolean z17, boolean z18);

    public void setCrossFadeAlwaysEnabled(boolean z16) {
        this.zzpm = z16;
        if (z16) {
            setCrossFadeEnabled(true);
        }
    }

    public void setCrossFadeEnabled(boolean z16) {
        this.zzpl = z16;
    }

    public void setLoadingPlaceholder(int i16) {
        this.mLoadingPlaceholderResId = i16;
    }

    public void setLoadingPlaceholderEnabled(boolean z16) {
        this.zzpn = z16;
    }

    public void setNoDataPlaceholder(int i16) {
        this.mNoDataPlaceholderResId = i16;
    }

    public void setOnImageLoadedListener(ImageManager.OnImageLoadedListener onImageLoadedListener) {
        this.mOnImageLoadedListener = onImageLoadedListener;
    }

    public void setPostProcessingFlags(int i16) {
        this.mPostProcessingFlags = i16;
    }

    public void setUseNewDrawable(boolean z16) {
        this.mUseNewDrawable = z16;
    }

    public boolean shouldCrossFade(boolean z16, boolean z17) {
        if (!this.zzpl || z17) {
            return false;
        }
        return !z16 || this.zzpm;
    }

    public final void zza(Context context, Bitmap bitmap, boolean z16) {
        Asserts.checkNotNull(bitmap);
        if ((this.mPostProcessingFlags & 1) != 0) {
            bitmap = ImageUtils.frameBitmapInCircle(bitmap);
        }
        BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmap);
        ImageManager.OnImageLoadedListener onImageLoadedListener = this.mOnImageLoadedListener;
        if (onImageLoadedListener != null) {
            onImageLoadedListener.onImageLoaded(this.zzpk.uri, bitmapDrawable, true);
        }
        loadImage(bitmapDrawable, z16, false, true);
    }

    public final void zza(Context context, PostProcessedResourceCache postProcessedResourceCache) {
        if (this.zzpn) {
            int i16 = this.mLoadingPlaceholderResId;
            loadImage(i16 != 0 ? zza(context, postProcessedResourceCache, i16) : null, false, true, false);
        }
    }

    public final void zza(Context context, PostProcessedResourceCache postProcessedResourceCache, boolean z16) {
        int i16 = this.mNoDataPlaceholderResId;
        Drawable drawableZza = i16 != 0 ? zza(context, postProcessedResourceCache, i16) : null;
        ImageManager.OnImageLoadedListener onImageLoadedListener = this.mOnImageLoadedListener;
        if (onImageLoadedListener != null) {
            onImageLoadedListener.onImageLoaded(this.zzpk.uri, drawableZza, false);
        }
        loadImage(drawableZza, z16, false, false);
    }
}
