package com.tencent.mapsdk.raster.model;

import android.graphics.Bitmap;

/* loaded from: classes11.dex */
public final class BitmapDescriptor implements Cloneable {

    /* renamed from: h, reason: collision with root package name */
    int f33901h;
    Bitmap mBitmap;

    /* renamed from: w, reason: collision with root package name */
    int f33902w;

    public BitmapDescriptor(Bitmap bitmap) {
        this.f33902w = 0;
        this.f33901h = 0;
        if (bitmap != null) {
            this.f33902w = bitmap.getWidth();
            this.f33901h = bitmap.getHeight();
            this.mBitmap = bitmap;
        }
    }

    public Bitmap getBitmap() {
        return this.mBitmap;
    }

    public int getHeight() {
        return this.f33901h;
    }

    public int getWidth() {
        return this.f33902w;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public BitmapDescriptor m41clone() {
        return new BitmapDescriptor(Bitmap.createBitmap(this.mBitmap), this.f33902w, this.f33901h);
    }

    private BitmapDescriptor(Bitmap bitmap, int i16, int i17) {
        this.f33902w = i16;
        this.f33901h = i17;
        this.mBitmap = bitmap;
    }
}
