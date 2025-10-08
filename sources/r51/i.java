package r51;

import com.tencent.tencentmap.mapsdk.map.CameraUpdate;
import com.tencent.tencentmap.mapsdk.map.TencentMap;

/* loaded from: classes11.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TencentMap f342122d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f342123e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f342124f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f342125g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ double f342126h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ double f342127i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ n1 f342128m;

    public i(n1 n1Var, TencentMap tencentMap, float f16, float f17, float f18, double d16, double d17) {
        this.f342128m = n1Var;
        this.f342122d = tencentMap;
        this.f342123e = f16;
        this.f342124f = f17;
        this.f342125g = f18;
        this.f342126h = d16;
        this.f342127i = d17;
    }

    @Override // java.lang.Runnable
    public void run() {
        CameraUpdate cameraUpdateH = this.f342128m.H(this.f342122d, this.f342123e, this.f342124f, this.f342125g, this.f342126h, this.f342127i);
        n1 n1Var = this.f342128m;
        n1Var.H = false;
        this.f342122d.animateCamera(cameraUpdateH, n1.A0, n1Var.P);
    }
}
