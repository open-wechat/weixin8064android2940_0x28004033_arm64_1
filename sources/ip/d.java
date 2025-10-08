package ip;

import com.tencent.mm.plugin.appbrand.jsapi.video.AppBrandVideoDownLoadMgr;
import com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.f;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class d implements b {

    /* renamed from: b, reason: collision with root package name */
    public static a f271788b;

    /* renamed from: a, reason: collision with root package name */
    public c f271789a = null;

    @Override // ip.b
    public void a(String str, String str2, boolean z16) {
        m2.j("WXFileDownloaderBridge", "onTaskFinished url=" + str + ", save_path=" + str2, null);
        ((c71.b) this.f271789a).getClass();
        m2.j("MicroMsg.AppBrand.AppBrandVideoDownLoadMgr", "leonlad downloadVideo onTaskSucc save_path = %s, url = %s, is_resume = %s", str2, str, Boolean.valueOf(z16));
        AppBrandVideoDownLoadMgr.f78606d.c(str, true);
        Map map = AppBrandVideoDownLoadMgr.f78605c;
        if (map != null) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
            if (concurrentHashMap.get(str) != null && ((c71.a) concurrentHashMap.get(str)).f19923e != null) {
                ((f) ((c71.a) concurrentHashMap.get(str)).f19923e).a(str, str2);
                return;
            }
        }
        m2.e("MicroMsg.AppBrand.AppBrandVideoDownLoadMgr", "leonlad downloadVideo onTaskSucc callback is null", null);
    }

    @Override // ip.b
    public void b(String str, int i16, boolean z16) {
        m2.j("WXFileDownloaderBridge", "onTaskFailed, url=" + str + ", errCode=" + i16, null);
        ((c71.b) this.f271789a).getClass();
        m2.j("MicroMsg.AppBrand.AppBrandVideoDownLoadMgr", "leonlad downloadVideo onTaskFail err_code = %s, url = %s,is_resume = %s", Integer.valueOf(i16), str, Boolean.valueOf(z16));
        AppBrandVideoDownLoadMgr.f78606d.c(str, false);
        Map map = AppBrandVideoDownLoadMgr.f78605c;
        if (map != null) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
            if (concurrentHashMap.get(str) != null && ((c71.a) concurrentHashMap.get(str)).f19923e != null) {
                f fVar = (f) ((c71.a) concurrentHashMap.get(str)).f19923e;
                fVar.getClass();
                m2.j("MicroMsg.JsApiLoadVideoResource", "leonlad downloadVideo onPreLoadFail err_code = %s, url = %s", Integer.valueOf(i16), str);
                fVar.f78705b.C(fVar.f78704a, str, -5, i16);
                return;
            }
        }
        m2.e("MicroMsg.AppBrand.AppBrandVideoDownLoadMgr", "leonlad downloadVideo onTaskFail callback is null", null);
    }

    @Override // ip.b
    public void c(String str, long j16, long j17) {
        m2.j("WXFileDownloaderBridge", "onTaskProgressChanged, url=" + str + ", cur_size:" + j16 + ", total_size:" + j17, null);
        this.f271789a.getClass();
    }
}
