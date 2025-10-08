package com.github.henryye.nativeiv.comm;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.SystemClock;
import com.github.henryye.nativeiv.ImageDecodeConfig;
import com.github.henryye.nativeiv.bitmap.BitmapType;
import com.github.henryye.nativeiv.bitmap.IBitmap;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import v7.c;
import w7.g;

/* loaded from: classes8.dex */
class NativeImage implements IBitmap<NativeBitmapStruct> {
    private static final String TAG = "Ni.NativeImage";
    private a factory;
    private NativeImageJni jni;
    private NativeBitmapStruct mNativeBitmapStruct = null;
    private long lastDecodeUsing = -1;

    public NativeImage(NativeImageJni nativeImageJni, a aVar) {
        this.jni = nativeImageJni;
        this.factory = aVar;
        synchronized (this) {
            synchronized (aVar) {
                aVar.f25703b.put(Integer.valueOf(hashCode()), this);
            }
        }
    }

    @Override // com.github.henryye.nativeiv.bitmap.IBitmap
    public synchronized void decodeInputStream(InputStream inputStream, ImageDecodeConfig imageDecodeConfig, c cVar) {
        if (this.factory == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (inputStream == null) {
            g.f389486a.w(TAG, "hy: non stream, mark as request clear", new Object[0]);
            recycle();
        }
        ByteBuffer byteBufferA = y7.a.a(inputStream, false);
        Bitmap.Config config = imageDecodeConfig.mConfig;
        int i16 = (config == null || config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.ARGB_4444 || config == Bitmap.Config.RGB_565 || config != Bitmap.Config.ALPHA_8) ? 4 : 2;
        try {
            if (byteBufferA == null) {
                g.f389486a.w(TAG, "hy: decode error!", new Object[0]);
                recycle();
                throw new IOException("decode error!");
            }
            CommNativeBitmapStruct commNativeBitmapStructA = this.jni.a(byteBufferA, i16, imageDecodeConfig.mPremultiplyAlpha);
            if (commNativeBitmapStructA != null) {
                this.mNativeBitmapStruct = commNativeBitmapStructA.convertToCommonStruct();
            } else {
                g.a(TAG, "hy: decode failed!!", new Object[0]);
            }
            byteBufferA.clear();
        } finally {
            this.lastDecodeUsing = SystemClock.elapsedRealtime() - jElapsedRealtime;
        }
    }

    public void decodeInputStreamRegion(InputStream inputStream, Rect rect, ImageDecodeConfig imageDecodeConfig, c cVar) throws IOException {
        throw new IOException("Stub!");
    }

    public synchronized v7.a dump() {
        v7.a aVar;
        aVar = new v7.a();
        NativeBitmapStruct nativeBitmapStruct = this.mNativeBitmapStruct;
        if (nativeBitmapStruct != null) {
            aVar.f379558a = nativeBitmapStruct.width;
            aVar.f379559b = nativeBitmapStruct.height;
            aVar.f379560c = true;
            aVar.f379561d = Integer.valueOf(nativeBitmapStruct.glFormat);
            aVar.f379562e = this.lastDecodeUsing;
        }
        return aVar;
    }

    @Override // com.github.henryye.nativeiv.bitmap.IBitmap
    public long getDecodeTime() {
        return this.lastDecodeUsing;
    }

    @Override // com.github.henryye.nativeiv.bitmap.IBitmap
    public BitmapType getType() {
        return BitmapType.Native;
    }

    @Override // com.github.henryye.nativeiv.bitmap.IBitmap
    public synchronized void recycle() {
        NativeBitmapStruct nativeBitmapStruct = this.mNativeBitmapStruct;
        if (nativeBitmapStruct != null) {
            long j16 = nativeBitmapStruct.ptr;
            if (j16 != -1) {
                this.jni.d(j16);
                this.mNativeBitmapStruct = null;
            }
        }
        a aVar = this.factory;
        if (aVar != null) {
            synchronized (aVar) {
                aVar.f25703b.remove(Integer.valueOf(hashCode()));
            }
            this.factory = null;
        }
    }

    public void forceSet(NativeBitmapStruct nativeBitmapStruct) {
        this.mNativeBitmapStruct = nativeBitmapStruct;
    }

    @Override // com.github.henryye.nativeiv.bitmap.IBitmap
    public NativeBitmapStruct provide() {
        return this.mNativeBitmapStruct;
    }
}
