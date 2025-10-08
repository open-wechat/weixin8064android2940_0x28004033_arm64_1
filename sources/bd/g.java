package bd;

import android.content.Context;
import android.os.SystemClock;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.magicbrush.b0;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsruntime.f0;
import com.tencent.mm.plugin.appbrand.jsruntime.l0;
import com.tencent.mm.plugin.appbrand.jsruntime.t;
import com.tencent.mm.sdk.platformtools.x8;
import ki5.v;
import kotlin.jvm.internal.o;
import zc1.z;

/* loaded from: classes8.dex */
public abstract class g {

    /* renamed from: a */
    public final Context f14188a;

    /* renamed from: b */
    public final t f14189b;

    /* renamed from: c */
    public volatile MagicBrush f14190c;

    /* renamed from: d */
    public final com.tencent.magicbrush.a f14191d;

    /* renamed from: e */
    public final d f14192e;

    public g(Context androidContext, t jsRuntime) {
        o.g(androidContext, "androidContext");
        o.g(jsRuntime, "jsRuntime");
        this.f14188a = androidContext;
        this.f14189b = jsRuntime;
        this.f14191d = new com.tencent.magicbrush.a();
        this.f14192e = new d(new e(this));
    }

    public final MagicBrush a() {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        c(this.f14191d);
        MagicBrush magicBrushH = this.f14191d.h();
        o.d(magicBrushH);
        synchronized (this) {
            if (!(this.f14190c == null)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            this.f14190c = magicBrushH;
        }
        d(magicBrushH, SystemClock.elapsedRealtime() - jElapsedRealtime);
        return magicBrushH;
    }

    public void b(AppBrandRuntime runtime) {
        o.g(runtime, "runtime");
        dd.g.f210128a.a(this.f14190c, runtime, true);
    }

    public void c(com.tencent.magicbrush.a builder) {
        o.g(builder, "builder");
        builder.f30034a = this.f14188a;
        float f16 = z.f();
        v[] vVarArr = b0.G;
        builder.f30037d.b(builder, vVarArr[0], Float.valueOf(f16));
        t tVar = this.f14189b;
        builder.f30036c = new f((l0) tVar.r0(l0.class));
        f0 f0Var = (f0) tVar.r0(f0.class);
        if (f0Var == null) {
            throw new IllegalStateException("JsRuntime don't support JsThread addon".toString());
        }
        builder.f30035b = new a(f0Var);
        fg.f0 imageHandler = builder.f30041h;
        o.g(imageHandler, "$this$imageHandler");
        imageHandler.f228805a = true;
        imageHandler.f228807c = new dd.f(14883);
        imageHandler.f228808d = null;
        String strD = vj0.b.D();
        o.f(strD, "DATAROOT_SDCARD_PATH(...)");
        builder.f30050q.b(builder, vVarArr[8], strD);
    }

    public void d(MagicBrush magicbrush, long j16) {
        o.g(magicbrush, "magicbrush");
    }
}
