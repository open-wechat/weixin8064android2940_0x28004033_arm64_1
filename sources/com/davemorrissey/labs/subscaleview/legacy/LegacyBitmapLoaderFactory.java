package com.davemorrissey.labs.subscaleview.legacy;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.net.Uri;
import android.os.AsyncTask;
import com.davemorrissey.labs.subscaleview.decoder.DecoderFactory;
import com.davemorrissey.labs.subscaleview.decoder.ImageDecodeResult;
import com.davemorrissey.labs.subscaleview.decoder.ImageRegionDecoder;
import com.davemorrissey.labs.subscaleview.model.IBitmapLoaderFactory;
import com.davemorrissey.labs.subscaleview.model.ILoadable;
import com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import ie0.a;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class LegacyBitmapLoaderFactory implements IBitmapLoaderFactory {
    private static final String TAG = "MicroMsg.LegacyBitmapLoaderFactory";

    public static class BitmapLoaderWrapper extends AsyncTask<Void, Void, Integer> implements ILoadable {
        private byte _hellAccFlag_;
        private Bitmap bitmap;
        private final WeakReference<Context> contextRef;
        private ImageDecodeResult decodeResult;
        private final WeakReference<DecoderFactory<? extends ImageRegionDecoder>> decoderFactoryRef;
        private Exception exception;
        private Rect mRect;
        private long mStartLoadTime = -1;
        private final boolean preview;
        private final Uri source;
        private final WeakReference<SubsamplingScaleImageView> viewRef;

        public BitmapLoaderWrapper(SubsamplingScaleImageView subsamplingScaleImageView, Context context, DecoderFactory<? extends ImageRegionDecoder> decoderFactory, Uri uri, boolean z16) throws IOException {
            this.viewRef = new WeakReference<>(subsamplingScaleImageView);
            this.contextRef = new WeakReference<>(context);
            this.decoderFactoryRef = new WeakReference<>(decoderFactory);
            this.source = uri;
            this.preview = z16;
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            try {
                InputStream inputStreamE = w6.E(new z7(uri), null);
                try {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(options);
                    arrayList.add(null);
                    arrayList.add(inputStreamE);
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    a.d(obj, arrayList.toArray(), "com/davemorrissey/labs/subscaleview/legacy/LegacyBitmapLoaderFactory$BitmapLoaderWrapper", "<init>", "(Lcom/davemorrissey/labs/subscaleview/view/SubsamplingScaleImageView;Landroid/content/Context;Lcom/davemorrissey/labs/subscaleview/decoder/DecoderFactory;Landroid/net/Uri;Z)V", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
                    a.e(obj, BitmapFactory.decodeStream((InputStream) arrayList.get(0), (Rect) arrayList.get(1), (BitmapFactory.Options) arrayList.get(2)), "com/davemorrissey/labs/subscaleview/legacy/LegacyBitmapLoaderFactory$BitmapLoaderWrapper", "<init>", "(Lcom/davemorrissey/labs/subscaleview/view/SubsamplingScaleImageView;Landroid/content/Context;Lcom/davemorrissey/labs/subscaleview/decoder/DecoderFactory;Landroid/net/Uri;Z)V", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
                    if (inputStreamE != null) {
                        inputStreamE.close();
                    }
                } finally {
                }
            } catch (IOException e16) {
                m2.n(LegacyBitmapLoaderFactory.TAG, e16, "Unable to read file: %s", uri.toString());
            }
            this.mRect = new Rect(0, 0, options.outWidth, options.outHeight);
        }

        private void onEnd(SubsamplingScaleImageView subsamplingScaleImageView) {
            if (subsamplingScaleImageView == null || !this.preview || this.mStartLoadTime == -1) {
                return;
            }
            m2.j(LegacyBitmapLoaderFactory.TAG, "preview decode onEnd %d", Long.valueOf(System.currentTimeMillis()));
            subsamplingScaleImageView.addPreviewLoadedTime((int) (System.currentTimeMillis() - this.mStartLoadTime));
        }

        private void onExecuteEnd(Integer num) {
            SubsamplingScaleImageView subsamplingScaleImageView = this.viewRef.get();
            if (subsamplingScaleImageView != null) {
                Bitmap bitmap = this.bitmap;
                if (bitmap != null && num != null) {
                    if (this.preview) {
                        subsamplingScaleImageView.onPreviewLoaded(bitmap, num);
                        return;
                    } else {
                        subsamplingScaleImageView.onImageLoaded(bitmap, num.intValue(), false);
                        return;
                    }
                }
                if (this.exception == null || subsamplingScaleImageView.getOnImageEventListener() == null) {
                    return;
                }
                if (this.preview) {
                    subsamplingScaleImageView.getOnImageEventListener().onPreviewLoadError(this.decodeResult);
                } else {
                    subsamplingScaleImageView.getOnImageEventListener().onImageLoadError(this.decodeResult);
                }
            }
        }

        @Override // com.davemorrissey.labs.subscaleview.model.ILoadable
        public void cancel() {
        }

        @Override // com.davemorrissey.labs.subscaleview.model.ILoadable
        public void startLoad() {
            executeOnExecutor(this.viewRef.get().provideExecutor(), new Void[0]);
        }

        @Override // android.os.AsyncTask
        public Integer doInBackground(Void... voidArr) {
            m2.j(LegacyBitmapLoaderFactory.TAG, "preview decode start", null);
            if (this.preview) {
                this.mStartLoadTime = System.currentTimeMillis();
            }
            try {
                Context context = this.contextRef.get();
                DecoderFactory<? extends ImageRegionDecoder> decoderFactory = this.decoderFactoryRef.get();
                SubsamplingScaleImageView subsamplingScaleImageView = this.viewRef.get();
                if (context != null && decoderFactory != null && subsamplingScaleImageView != null) {
                    subsamplingScaleImageView.debug("BitmapLoadTask.doInBackground", new Object[0]);
                    ImageRegionDecoder imageRegionDecoderMake = decoderFactory.make();
                    imageRegionDecoderMake.init(context, this.source);
                    this.bitmap = imageRegionDecoderMake.decodeRegion(this.mRect, 1);
                    Integer numValueOf = Integer.valueOf(subsamplingScaleImageView.getExifOrientation(context, this.source));
                    imageRegionDecoderMake.recycle();
                    onEnd(subsamplingScaleImageView);
                    return numValueOf;
                }
            } catch (FileNotFoundException e16) {
                m2.n(LegacyBitmapLoaderFactory.TAG, e16, "Failed to initialise bitmap decoder", new Object[0]);
                this.exception = e16;
                this.decodeResult = new ImageDecodeResult(1, "tile init file not found");
            } catch (Exception e17) {
                m2.n(LegacyBitmapLoaderFactory.TAG, e17, "Failed to load bitmap", new Object[0]);
                this.exception = e17;
                this.decodeResult = new ImageDecodeResult(2, "bitmap decode failed");
            } catch (OutOfMemoryError e18) {
                m2.n(LegacyBitmapLoaderFactory.TAG, e18, "Failed to load bitmap - OutOfMemoryError", new Object[0]);
                this.exception = new RuntimeException(e18);
                this.decodeResult = new ImageDecodeResult(3, "bitmap decode OutOfMemoryError");
                SubsamplingScaleImageView.setPreferredBitmapConfig(Bitmap.Config.RGB_565);
            }
            onEnd(this.viewRef.get());
            return null;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Integer num) {
            m2.j(LegacyBitmapLoaderFactory.TAG, "preview decode onPostExecute %d", Long.valueOf(System.currentTimeMillis()));
            onExecuteEnd(num);
        }
    }

    @Override // com.davemorrissey.labs.subscaleview.model.IBitmapLoaderFactory
    public ILoadable newInstance(SubsamplingScaleImageView subsamplingScaleImageView, Context context, DecoderFactory<? extends ImageRegionDecoder> decoderFactory, Uri uri, boolean z16) {
        return new BitmapLoaderWrapper(subsamplingScaleImageView, context, decoderFactory, uri, z16);
    }
}
