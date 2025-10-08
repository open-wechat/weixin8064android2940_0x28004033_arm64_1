package r51;

import com.tencent.mapsdk.raster.model.LatLng;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.ClusterItem;

/* loaded from: classes11.dex */
public class l1 implements ClusterItem {

    /* renamed from: a, reason: collision with root package name */
    public final String f342152a;

    /* renamed from: b, reason: collision with root package name */
    public final LatLng f342153b;

    /* renamed from: c, reason: collision with root package name */
    public int f342154c;

    public l1(String str, LatLng latLng) {
        this.f342152a = str;
        this.f342153b = latLng;
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.clustering.ClusterItem
    public LatLng getPosition() {
        return this.f342153b;
    }
}
