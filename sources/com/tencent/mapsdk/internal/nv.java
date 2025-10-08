package com.tencent.mapsdk.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.map.lib.models.GroundOverlayInfo;
import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptor;
import com.tencent.tencentmap.mapsdk.maps.model.GroundOverlayOptions;
import com.tencent.tencentmap.mapsdk.maps.model.LatLngBounds;

/* loaded from: classes11.dex */
public class nv extends GroundOverlayInfo implements ni {

    /* renamed from: a, reason: collision with root package name */
    GroundOverlayOptions f32026a;

    public nv(Context context, GroundOverlayOptions groundOverlayOptions) {
        if (groundOverlayOptions == null) {
            return;
        }
        this.f32026a = groundOverlayOptions;
        BitmapDescriptor bitmap = groundOverlayOptions.getBitmap();
        if (bitmap != null) {
            Bitmap bitmap2 = bitmap.getBitmap(context);
            if (bitmap2 != null) {
                this.mBitmapWidth = bitmap2.getWidth();
                this.mBitmapHeight = bitmap2.getHeight();
            }
            this.mBitmap = bitmap2;
        }
        this.mAlpha = groundOverlayOptions.getAlpha();
        this.mVisibility = groundOverlayOptions.isVisible();
        this.mLevel = groundOverlayOptions.getLevel();
        this.mZIndex = groundOverlayOptions.getZIndex();
        if (groundOverlayOptions.getPosition() != null) {
            a();
        }
        if (groundOverlayOptions.getLatLngBounds() != null) {
            LatLngBounds latLngBounds = groundOverlayOptions.getLatLngBounds();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeParcelable(latLngBounds, 0);
            parcelObtain.setDataPosition(0);
            Parcelable parcelable = parcelObtain.readParcelable(latLngBounds.getClass().getClassLoader());
            parcelObtain.recycle();
            this.mLatLngBounds = (LatLngBounds) parcelable;
        }
    }

    private GroundOverlayOptions b() {
        return this.f32026a;
    }

    public final void a() {
        if (this.f32026a.getPosition() == null) {
            return;
        }
        float fMax = Math.max(0.0f, Math.min(1.0f, this.f32026a.getAnchorU()));
        float fMax2 = Math.max(0.0f, Math.min(1.0f, this.f32026a.getAnchorV()));
        double dPow = Math.pow(2.0d, 20.0f - Math.max(3.0f, Math.min(22.0f, this.f32026a.getZoom())));
        gg ggVar = new gg(2.68435456E8d);
        fu fuVarD = ggVar.d(this.f32026a.getPosition());
        this.mLatLngBounds = LatLngBounds.builder().include(ggVar.b(new fu(fuVarD.f30905a - ((this.mBitmapWidth * fMax) * dPow), fuVarD.f30906b - ((this.mBitmapHeight * fMax2) * dPow)))).include(ggVar.b(new fu(fuVarD.f30905a + (this.mBitmapWidth * (1.0d - fMax) * dPow), fuVarD.f30906b + (this.mBitmapHeight * (1.0d - fMax2) * dPow)))).build();
    }
}
