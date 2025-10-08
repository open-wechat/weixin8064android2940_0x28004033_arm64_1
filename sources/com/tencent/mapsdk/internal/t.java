package com.tencent.mapsdk.internal;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.tencent.map.tools.Callback;
import com.tencent.mapsdk.internal.u.AnonymousClass4;
import com.tencent.tencentmap.mapsdk.maps.BaseMapView;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;
import java.io.IOException;

/* loaded from: classes11.dex */
public final class t {

    /* renamed from: a */
    public final Context f32985a;

    /* renamed from: com.tencent.mapsdk.internal.t$1 */
    public class AnonymousClass1 implements Callback<Void> {

        /* renamed from: a */
        final /* synthetic */ ViewGroup f32986a;

        /* renamed from: b */
        final /* synthetic */ TencentMapOptions f32987b;

        /* renamed from: c */
        final /* synthetic */ Callback f32988c;

        public AnonymousClass1(ViewGroup viewGroup, TencentMapOptions tencentMapOptions, Callback callback) {
            this.f32986a = viewGroup;
            this.f32987b = tencentMapOptions;
            this.f32988c = callback;
        }

        private void a() {
            BaseMapView.MapViewProxy mapViewProxyA = t.this.a(u.a().f33713b, this.f32986a, this.f32987b);
            Callback callback = this.f32988c;
            if (callback != null) {
                callback.callback(mapViewProxyA);
            }
        }

        @Override // com.tencent.map.tools.Callback
        public final /* synthetic */ void callback(Void r46) {
            BaseMapView.MapViewProxy mapViewProxyA = t.this.a(u.a().f33713b, this.f32986a, this.f32987b);
            Callback callback = this.f32988c;
            if (callback != null) {
                callback.callback(mapViewProxyA);
            }
        }
    }

    public t(Context context) {
        this.f32985a = context.getApplicationContext();
    }

    public final BaseMapView.MapViewProxy a(s sVar, ViewGroup viewGroup, TencentMapOptions tencentMapOptions) {
        return sVar.createDelegate(this.f32985a, tencentMapOptions, viewGroup);
    }

    public final BaseMapView.MapViewProxy a(ViewGroup viewGroup, TencentMapOptions tencentMapOptions) throws IOException, ClassNotFoundException, SecurityException {
        u.a().a(this.f32985a, a(tencentMapOptions));
        return a(u.a().f33713b, viewGroup, tencentMapOptions);
    }

    private void a(ViewGroup viewGroup, TencentMapOptions tencentMapOptions, Callback<BaseMapView.MapViewProxy> callback) {
        new Thread(u.a().new AnonymousClass4(this.f32985a, a(tencentMapOptions), new Handler(Looper.getMainLooper()), new AnonymousClass1(viewGroup, tencentMapOptions, callback)), "tms-plugin").start();
    }

    public final String a(TencentMapOptions tencentMapOptions) {
        String mapKey = tencentMapOptions.getMapKey();
        if (hr.a(mapKey)) {
            mapKey = hs.a(this.f32985a, "TencentMapSDK");
        }
        String customUserId = tencentMapOptions.getCustomUserId();
        if (TextUtils.isEmpty(customUserId)) {
            customUserId = "undefined";
        }
        return mapKey + "," + customUserId;
    }
}
