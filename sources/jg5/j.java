package jg5;

import com.tencent.tencentmap.mapsdk.map.CancelableCallback;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;

/* loaded from: classes11.dex */
public class j implements TencentMap.CancelableCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CancelableCallback f279868a;

    public j(r rVar, CancelableCallback cancelableCallback) {
        this.f279868a = cancelableCallback;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap.CancelableCallback
    public void onCancel() {
        this.f279868a.onCancel();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap.CancelableCallback
    public void onFinish() {
        CancelableCallback cancelableCallback = this.f279868a;
        if (cancelableCallback != null) {
            cancelableCallback.onFinish();
        }
    }
}
