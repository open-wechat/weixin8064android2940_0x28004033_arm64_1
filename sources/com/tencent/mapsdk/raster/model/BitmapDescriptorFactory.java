package com.tencent.mapsdk.raster.model;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mapsdk.rastercore.core.MapContext;
import com.tencent.mapsdk.rastercore.tools.IO;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes11.dex */
public final class BitmapDescriptorFactory {
    public static BitmapDescriptor defaultMarker() {
        return fromAsset("marker.png");
    }

    public static BitmapDescriptor fromAsset(String str) throws IOException {
        try {
            InputStream resourceAsStream = BitmapDescriptorFactory.class.getResourceAsStream("/assets/" + str);
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(resourceAsStream);
            resourceAsStream.close();
            return fromBitmap(bitmapDecodeStream);
        } catch (Exception unused) {
            return null;
        }
    }

    public static BitmapDescriptor fromBitmap(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return new BitmapDescriptor(bitmap);
    }

    public static BitmapDescriptor fromFile(String str) throws IOException {
        try {
            FileInputStream fileInputStream = new FileInputStream(new File(str));
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(fileInputStream);
            fileInputStream.close();
            return fromBitmap(bitmapDecodeStream);
        } catch (Exception unused) {
            return null;
        }
    }

    public static BitmapDescriptor fromPath(String str) {
        try {
            return fromBitmap(BitmapFactory.decodeFile(str));
        } catch (Exception unused) {
            return null;
        }
    }

    public static BitmapDescriptor fromResource(int i16) throws Throwable {
        Throwable th6;
        InputStream inputStreamOpenRawResource;
        try {
            Context context = MapContext.getContext();
            if (context == null) {
                IO.safeClose(null);
                return null;
            }
            inputStreamOpenRawResource = context.getResources().openRawResource(i16);
            try {
                BitmapDescriptor bitmapDescriptorFromBitmap = fromBitmap(BitmapFactory.decodeStream(inputStreamOpenRawResource));
                IO.safeClose(inputStreamOpenRawResource);
                return bitmapDescriptorFromBitmap;
            } catch (Exception unused) {
                IO.safeClose(inputStreamOpenRawResource);
                return null;
            } catch (Throwable th7) {
                th6 = th7;
                IO.safeClose(inputStreamOpenRawResource);
                throw th6;
            }
        } catch (Exception unused2) {
            inputStreamOpenRawResource = null;
        } catch (Throwable th8) {
            th6 = th8;
            inputStreamOpenRawResource = null;
        }
    }

    public static BitmapDescriptor fromView(View view) {
        try {
            Context context = MapContext.getContext();
            if (context != null) {
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(view);
                frameLayout.destroyDrawingCache();
                return fromBitmap(getViewBitmap(frameLayout));
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private static Bitmap getViewBitmap(View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        view.buildDrawingCache();
        return view.getDrawingCache().copy(Bitmap.Config.ARGB_8888, false);
    }
}
