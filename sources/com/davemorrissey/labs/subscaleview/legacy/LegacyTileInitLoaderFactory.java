package com.davemorrissey.labs.subscaleview.legacy;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.os.AsyncTask;
import com.davemorrissey.labs.subscaleview.decoder.DecoderFactory;
import com.davemorrissey.labs.subscaleview.decoder.ImageDecodeResult;
import com.davemorrissey.labs.subscaleview.decoder.ImageRegionDecoder;
import com.davemorrissey.labs.subscaleview.model.ILoadable;
import com.davemorrissey.labs.subscaleview.model.ITileInitLoaderFactory;
import com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.FileNotFoundException;
import java.lang.ref.WeakReference;

/* loaded from: classes13.dex */
public class LegacyTileInitLoaderFactory implements ITileInitLoaderFactory {
    private static final String TAG = "MicroMsg.LegacyTileInitLoaderFactory";

    public static class LegacyTilesInitTaskWrapper extends AsyncTask<Void, Void, int[]> implements ILoadable {
        private final WeakReference<Context> contextRef;
        private ImageDecodeResult decodeResult;
        private ImageRegionDecoder decoder;
        private final WeakReference<DecoderFactory<? extends ImageRegionDecoder>> decoderFactoryRef;
        private Exception exception;
        private long mStartLoadTime;
        private final Uri source;
        private final WeakReference<SubsamplingScaleImageView> viewRef;

        public LegacyTilesInitTaskWrapper(SubsamplingScaleImageView subsamplingScaleImageView, Context context, DecoderFactory<? extends ImageRegionDecoder> decoderFactory, Uri uri) {
            this.viewRef = new WeakReference<>(subsamplingScaleImageView);
            this.contextRef = new WeakReference<>(context);
            this.decoderFactoryRef = new WeakReference<>(decoderFactory);
            this.source = uri;
        }

        private void onEnd(SubsamplingScaleImageView subsamplingScaleImageView) {
            if (subsamplingScaleImageView == null || this.mStartLoadTime == -1) {
                return;
            }
            subsamplingScaleImageView.addTileInitTime((int) (System.currentTimeMillis() - this.mStartLoadTime));
        }

        private void onExecuteEnd(int[] iArr) {
            SubsamplingScaleImageView subsamplingScaleImageView = this.viewRef.get();
            if (subsamplingScaleImageView == null) {
                m2.e(LegacyTileInitLoaderFactory.TAG, "TileInitTask onPostExecute view is null", null);
                return;
            }
            if (this.decoder != null && iArr != null && iArr.length == 3) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                subsamplingScaleImageView.onTilesInited(this.decoder, iArr[0], iArr[1], iArr[2]);
                subsamplingScaleImageView.addTileInitTime((int) (System.currentTimeMillis() - jCurrentTimeMillis));
            } else {
                if (this.exception == null || subsamplingScaleImageView.getOnImageEventListener() == null) {
                    return;
                }
                subsamplingScaleImageView.getOnImageEventListener().onImageLoadError(this.decodeResult);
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
        public int[] doInBackground(Void... voidArr) throws Throwable {
            this.mStartLoadTime = System.currentTimeMillis();
            try {
                Context context = this.contextRef.get();
                DecoderFactory<? extends ImageRegionDecoder> decoderFactory = this.decoderFactoryRef.get();
                SubsamplingScaleImageView subsamplingScaleImageView = this.viewRef.get();
                if (context != null && decoderFactory != null && subsamplingScaleImageView != null) {
                    ImageRegionDecoder imageRegionDecoderMake = decoderFactory.make();
                    this.decoder = imageRegionDecoderMake;
                    Point pointInit = imageRegionDecoderMake.init(context, this.source);
                    int iWidth = pointInit.x;
                    int iHeight = pointInit.y;
                    int exifOrientation = subsamplingScaleImageView.getExifOrientation(context, this.source);
                    if (subsamplingScaleImageView.getsRegion() != null) {
                        Rect rect = subsamplingScaleImageView.getsRegion();
                        rect.left = Math.max(0, rect.left);
                        rect.top = Math.max(0, rect.top);
                        rect.right = Math.min(iWidth, rect.right);
                        rect.bottom = Math.min(iHeight, rect.bottom);
                        iWidth = rect.width();
                        iHeight = rect.height();
                        subsamplingScaleImageView.setsRegion(rect);
                    }
                    onEnd(subsamplingScaleImageView);
                    return new int[]{iWidth, iHeight, exifOrientation};
                }
            } catch (FileNotFoundException e16) {
                m2.n(LegacyTileInitLoaderFactory.TAG, e16, "Failed to initialise bitmap decoder", new Object[0]);
                this.exception = e16;
                this.decodeResult = new ImageDecodeResult(1, "tile init file not found");
            } catch (Exception e17) {
                m2.n(LegacyTileInitLoaderFactory.TAG, e17, "Failed to initialise bitmap decoder", new Object[0]);
                this.exception = e17;
                this.decodeResult = new ImageDecodeResult(4, "tile init failed");
            }
            onEnd(this.viewRef.get());
            return null;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(int[] iArr) {
            onExecuteEnd(iArr);
        }
    }

    @Override // com.davemorrissey.labs.subscaleview.model.ITileInitLoaderFactory
    public ILoadable newInstance(SubsamplingScaleImageView subsamplingScaleImageView, Context context, DecoderFactory<? extends ImageRegionDecoder> decoderFactory, Uri uri) {
        return new LegacyTilesInitTaskWrapper(subsamplingScaleImageView, context, decoderFactory, uri);
    }
}
