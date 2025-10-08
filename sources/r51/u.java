package r51;

import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mapsdk.raster.model.Marker;

/* loaded from: classes11.dex */
public class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f342322d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l21.d f342323e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f342324f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Marker f342325g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ImageView f342326h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f342327i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f342328m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f342329n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f342330o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ n1 f342331p;

    public u(n1 n1Var, o2 o2Var, l21.d dVar, String str, Marker marker, ImageView imageView, FrameLayout frameLayout, boolean z16, float f16, float f17) {
        this.f342331p = n1Var;
        this.f342322d = o2Var;
        this.f342323e = dVar;
        this.f342324f = str;
        this.f342325g = marker;
        this.f342326h = imageView;
        this.f342327i = frameLayout;
        this.f342328m = z16;
        this.f342329n = f16;
        this.f342330o = f17;
    }

    @Override // java.lang.Runnable
    public void run() {
        o2 o2Var = this.f342322d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "iconPath is %s", o2Var.f342265e);
        l21.d dVar = this.f342323e;
        if (dVar == null) {
            this.f342331p.S(this.f342324f, this.f342325g, this.f342326h, this.f342327i, this.f342328m);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "iconPath is null or imageLoader is null", null);
        } else {
            String str = o2Var.f342265e;
            ((xc.b) dVar).c(str, null, new t(this, str));
        }
    }
}
