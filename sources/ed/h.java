package ed;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public abstract class h implements x7.c {
    public h(d dVar) {
        String simpleName = dVar.getClass().getSimpleName();
        dd.e eVar = (dd.e) dVar;
        m2.j("MicroMsg.BaseImageStreamFetcherWxa", "hy: construct fetcher with config %s env %s", simpleName, eVar.f210127a.get() != null ? ((AppBrandRuntime) eVar.f210127a.get()).f70470m : "");
    }
}
