package com.tencent.mapsdk.internal;

import android.text.TextUtils;
import com.tencent.tencentmap.mapsdk.maps.model.TileOverlayOptions;
import com.tencent.tencentmap.mapsdk.maps.model.UrlTileProvider;
import java.net.MalformedURLException;
import java.net.URL;

/* loaded from: classes11.dex */
public final class ro extends UrlTileProvider {

    /* renamed from: a */
    static int f32675a = 0;

    /* renamed from: c */
    private static final int f32676c = 256;

    /* renamed from: b */
    TileOverlayOptions f32677b;

    public ro(TileOverlayOptions tileOverlayOptions) {
        super(256, 256);
        this.f32677b = tileOverlayOptions;
        int iA = rm.a();
        f32675a = iA;
        TileOverlayOptions tileOverlayOptions2 = this.f32677b;
        if (tileOverlayOptions2 != null) {
            tileOverlayOptions2.versionInfo(Integer.toString(iA));
        }
    }

    public static String a() {
        return Integer.toString(f32675a);
    }

    private void b() {
        int iA = rm.a();
        f32675a = iA;
        TileOverlayOptions tileOverlayOptions = this.f32677b;
        if (tileOverlayOptions != null) {
            tileOverlayOptions.versionInfo(Integer.toString(iA));
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.UrlTileProvider
    public final URL getTileUrl(int i16, int i17, int i18) {
        String strSketchTileUrl = ((dh) ((dw) cp.a(dw.class)).i()).sketchTileUrl(i16, (int) ((Math.pow(2.0d, i18) - 1.0d) - i17), i18, f32675a);
        try {
            if (TextUtils.isEmpty(strSketchTileUrl)) {
                return null;
            }
            return new URL(strSketchTileUrl);
        } catch (MalformedURLException unused) {
            return null;
        }
    }
}
