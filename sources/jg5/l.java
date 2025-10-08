package jg5;

import com.tencent.tencentmap.mapsdk.map.CancelableCallback;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;

/* loaded from: classes11.dex */
public class l implements TencentMap.CancelableCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CancelableCallback f279870a;

    public l(r rVar, CancelableCallback cancelableCallback) {
        this.f279870a = cancelableCallback;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap.CancelableCallback
    public void onCancel() {
        CancelableCallback cancelableCallback = this.f279870a;
        if (cancelableCallback != null) {
            cancelableCallback.onCancel();
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap.CancelableCallback
    public void onFinish() {
        CancelableCallback cancelableCallback = this.f279870a;
        if (cancelableCallback != null) {
            cancelableCallback.onFinish();
        }
    }
}
