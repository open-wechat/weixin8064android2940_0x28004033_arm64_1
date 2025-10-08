package com.tencent.mapsdk.rastercore;

import android.content.Context;
import com.tencent.mm.vfs.w6;
import com.tencent.tencentmap.mapsdk.map.IMapView;
import com.tencent.tencentmap.mapsdk.map.TencentMapOptions;
import jg5.a;
import jg5.d;
import jg5.s;
import vj0.b;

/* loaded from: classes11.dex */
public class MapProvider {
    private TencentMapOptions mTencentMapOptions;

    public static String getMapSdkPath() {
        String str;
        StringBuilder sb6 = new StringBuilder();
        synchronized (b.class) {
            str = b.e0() + "/MicroMsg/";
        }
        sb6.append(str);
        sb6.append("mapsdk");
        String string = sb6.toString();
        if (!w6.k(string)) {
            w6.v(string);
        }
        return string;
    }

    public IMapView getMapView(Context context, TencentMapOptions tencentMapOptions) {
        this.mTencentMapOptions = tencentMapOptions;
        int mapType = tencentMapOptions != null ? tencentMapOptions.getMapType() : 0;
        if (mapType == 0) {
            LogHelper.e("maptype", "glmapview");
            return new d(context, this.mTencentMapOptions);
        }
        if (mapType == 1) {
            s sVar = new s(context, this.mTencentMapOptions);
            LogHelper.e("maptype", "maprenderlayer");
            return sVar;
        }
        if (mapType != 2) {
            return new d(context, this.mTencentMapOptions);
        }
        a aVar = new a(context, this.mTencentMapOptions);
        LogHelper.e("maptype", "texturemapview");
        return aVar;
    }
}
