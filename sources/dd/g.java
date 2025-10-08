package dd;

import com.github.henryye.nativeiv.BaseImageDecodeService;
import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.magicbrush.MBRuntime;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.m2;
import hd.p;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f210128a = new g();

    public void a(MBRuntime mBRuntime, AppBrandRuntime appBrandRuntime, boolean z16) {
        m2.j("MicroMsg.MBImageHandlerRegistry", "dl: MBImageHandlerRegistry register ", null);
        new WeakReference((z16 && appBrandRuntime != null && (appBrandRuntime.g0() instanceof x)) ? (p) ((x) appBrandRuntime.g0()).H0(p.class) : null);
        BaseImageDecodeService baseImageDecodeService = mBRuntime.f30020d;
        e eVar = new e(appBrandRuntime, null);
        baseImageDecodeService.addImageStreamFetcher(new ed.a(eVar), true);
        baseImageDecodeService.addImageStreamFetcher(new ed.b(eVar), false);
        baseImageDecodeService.addImageStreamFetcher(new ed.c(eVar), false);
        baseImageDecodeService.setKvReportDelegate(new f(14883));
        lg.d dVar = new lg.d();
        dVar.f361930a = 8192;
        dVar.f361931b = 8192;
        baseImageDecodeService.setBitmapDecodeSlave(dVar);
    }
}
