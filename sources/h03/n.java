package h03;

import com.tencent.mapsdk.raster.model.Marker;
import com.tencent.mm.plugin.lite.map.LiteAppMapView;
import com.tencent.tencentmap.mapsdk.map.TencentMap;
import io.flutter.plugin.common.MethodChannel;
import java.util.Collection;
import ph5.c1;

/* loaded from: classes11.dex */
public final class n implements TencentMap.OnMarkerClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LiteAppMapView f257257a;

    public n(LiteAppMapView liteAppMapView) {
        this.f257257a = liteAppMapView;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnMarkerClickListener
    public boolean onMarkerClick(Marker marker) {
        LiteAppMapView liteAppMapView = this.f257257a;
        Collection<b> collectionValues = liteAppMapView.H.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        b bVar = null;
        for (b bVar2 : collectionValues) {
            if (kotlin.jvm.internal.o.b(bVar2.f257239d, marker)) {
                bVar = bVar2;
            }
        }
        MethodChannel methodChannel = liteAppMapView.f135475e;
        if (methodChannel == null) {
            return true;
        }
        kotlin.jvm.internal.o.d(bVar);
        methodChannel.invokeMethod("clickMarker", c1.h(new oh5.l("markerId", Integer.valueOf(bVar.f257238c))));
        return true;
    }
}
