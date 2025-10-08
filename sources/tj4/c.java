package tj4;

import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;

/* loaded from: classes6.dex */
public class c {

    /* renamed from: d, reason: collision with root package name */
    public long f365062d;

    /* renamed from: e, reason: collision with root package name */
    public long f365063e;

    /* renamed from: a, reason: collision with root package name */
    public int f365059a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f365060b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f365061c = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f365064f = 0;

    public void a() {
        g0.INSTANCE.c(15871, 0, Integer.valueOf(this.f365059a), Integer.valueOf(this.f365060b), Integer.valueOf(this.f365061c), Long.valueOf(this.f365063e - this.f365062d), Integer.valueOf(this.f365064f), w4.y(a3.f181960a) ? "wifi" : w4.r(a3.f181960a) ? "5g" : w4.q(a3.f181960a) ? "4g" : w4.p(a3.f181960a) ? "3g" : w4.o(a3.f181960a) ? "2g" : LiteAppCenter.FRAMEWORK_TYPE_NONE);
    }
}
