package se;

import com.tencent.map.geolocation.sapp.TencentLocation;
import com.tencent.map.geolocation.sapp.TencentLocationListener;

/* loaded from: classes11.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TencentLocationListener f354965d;

    /* renamed from: e */
    public final /* synthetic */ TencentLocation f354966e;

    /* renamed from: f */
    public final /* synthetic */ int f354967f;

    /* renamed from: g */
    public final /* synthetic */ String f354968g;

    public b(c cVar, TencentLocationListener tencentLocationListener, TencentLocation tencentLocation, int i16, String str) {
        this.f354965d = tencentLocationListener;
        this.f354966e = tencentLocation;
        this.f354967f = i16;
        this.f354968g = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f354965d.onLocationChanged(this.f354966e, this.f354967f, this.f354968g);
    }
}
