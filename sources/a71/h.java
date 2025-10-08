package a71;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.plugin.appbrand.ipc.u;
import com.tencent.mm.plugin.appbrand.jsapi.ui.launcher.API_openWeAppSearch$OpenSearchResponse;
import com.tencent.mm.plugin.appbrand.y;

/* loaded from: classes6.dex */
public final class h implements u {

    /* renamed from: a */
    public final /* synthetic */ y f1469a;

    /* renamed from: b */
    public final /* synthetic */ int f1470b;

    /* renamed from: c */
    public final /* synthetic */ i f1471c;

    public h(y yVar, int i16, i iVar) {
        this.f1469a = yVar;
        this.f1470b = i16;
        this.f1471c = iVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        this.f1469a.a(this.f1470b, this.f1471c.q(null, ((API_openWeAppSearch$OpenSearchResponse) appBrandProxyUIProcessTask$ProcessResult).f78580d ? f51.f.f225946a : f51.f.f225949d, null));
    }
}
