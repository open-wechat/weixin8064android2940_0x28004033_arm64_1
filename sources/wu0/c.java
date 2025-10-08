package wu0;

import android.content.Context;
import com.tencent.mm.modelimage.loader.impr.h;
import java.util.concurrent.Executor;
import rd5.t0;
import xu0.j;
import xu0.l;
import xu0.m;
import xu0.o;
import xu0.p;

/* loaded from: classes14.dex */
public class c {

    /* renamed from: c, reason: collision with root package name */
    public final Context f417253c;

    /* renamed from: n, reason: collision with root package name */
    public Executor f417264n;

    /* renamed from: a, reason: collision with root package name */
    public final int f417251a = d.f417265o;

    /* renamed from: b, reason: collision with root package name */
    public final int f417252b = 5;

    /* renamed from: d, reason: collision with root package name */
    public g f417254d = null;

    /* renamed from: e, reason: collision with root package name */
    public o f417255e = null;

    /* renamed from: f, reason: collision with root package name */
    public xu0.b f417256f = null;

    /* renamed from: g, reason: collision with root package name */
    public xu0.c f417257g = null;

    /* renamed from: h, reason: collision with root package name */
    public xu0.g f417258h = null;

    /* renamed from: i, reason: collision with root package name */
    public l f417259i = null;

    /* renamed from: j, reason: collision with root package name */
    public m f417260j = null;

    /* renamed from: k, reason: collision with root package name */
    public xu0.f f417261k = null;

    /* renamed from: l, reason: collision with root package name */
    public p f417262l = null;

    /* renamed from: m, reason: collision with root package name */
    public j f417263m = null;

    public c(Context context) {
        this.f417253c = context.getApplicationContext();
    }

    public d a() {
        if (this.f417254d == null) {
            this.f417254d = new f().a();
        }
        if (this.f417255e == null) {
            this.f417255e = new com.tencent.mm.modelimage.loader.impr.g();
        }
        if (this.f417256f == null) {
            this.f417256f = new com.tencent.mm.modelimage.loader.impr.a();
        }
        if (this.f417257g == null) {
            this.f417257g = new com.tencent.mm.modelimage.loader.impr.c();
        }
        if (this.f417258h == null) {
            this.f417258h = new com.tencent.mm.modelimage.loader.impr.e();
        }
        if (this.f417259i == null) {
            this.f417259i = new com.tencent.mm.modelimage.loader.impr.j();
        }
        if (this.f417263m == null) {
            this.f417263m = b.a(this.f417251a, this.f417252b);
        }
        if (this.f417264n == null) {
            this.f417264n = ((t0) t0.f344539d).o("image_loader_ImageTempFile");
        }
        if (this.f417260j == null) {
            this.f417260j = new com.tencent.mm.modelimage.loader.impr.f();
        }
        if (this.f417261k == null) {
            this.f417261k = new com.tencent.mm.modelimage.loader.impr.d();
        }
        if (this.f417262l == null) {
            this.f417262l = new h();
        }
        return new d(this);
    }
}
