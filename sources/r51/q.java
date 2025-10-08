package r51;

import android.graphics.Bitmap;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mapsdk.raster.model.Marker;

/* loaded from: classes11.dex */
public class q implements l21.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f342290a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f342291b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ImageView f342292c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f342293d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Marker f342294e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f342295f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f342296g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ n1 f342297h;

    public q(n1 n1Var, float f16, float f17, ImageView imageView, String str, Marker marker, FrameLayout frameLayout, boolean z16) {
        this.f342297h = n1Var;
        this.f342290a = f16;
        this.f342291b = f17;
        this.f342292c = imageView;
        this.f342293d = str;
        this.f342294e = marker;
        this.f342295f = frameLayout;
        this.f342296g = z16;
    }

    @Override // l21.b
    public void a(Bitmap bitmap) {
        if (bitmap == null) {
            this.f342297h.S(this.f342293d, this.f342294e, this.f342292c, this.f342295f, this.f342296g);
            return;
        }
        n1 n1Var = this.f342297h;
        n1Var.t(this.f342290a, this.f342291b, bitmap, this.f342292c);
        n1Var.W(this.f342293d, this.f342294e, this.f342295f);
    }
}
