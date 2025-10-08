package h03;

import com.tencent.mm.plugin.lite.map.LiteAppMapView;
import com.tencent.tencentmap.mapsdk.map.TencentMap;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes11.dex */
public final class i implements TencentMap.OnErrorListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LiteAppMapView f257252a;

    public i(LiteAppMapView liteAppMapView) {
        this.f257252a = liteAppMapView;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnErrorListener
    public void collectErrorInfo(String str) {
        MethodChannel methodChannel = this.f257252a.f135475e;
        if (methodChannel != null) {
            methodChannel.invokeMethod("error", null);
        }
    }
}
