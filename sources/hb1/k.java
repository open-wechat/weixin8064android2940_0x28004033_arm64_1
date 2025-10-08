package hb1;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.page.web_renderingcache.WebRenderingCacheIPCOperations$WebRenderingCacheRecordParcel;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import oh5.f0;

/* loaded from: classes4.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebRenderingCacheIPCOperations$WebRenderingCacheRecordParcel f260429d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(WebRenderingCacheIPCOperations$WebRenderingCacheRecordParcel webRenderingCacheIPCOperations$WebRenderingCacheRecordParcel) {
        super(0);
        this.f260429d = webRenderingCacheIPCOperations$WebRenderingCacheRecordParcel;
    }

    @Override // di5.a
    public Object invoke() {
        c cVar = (c) h9.Ma(c.class);
        if (cVar != null) {
            WebRenderingCacheIPCOperations$WebRenderingCacheRecordParcel webRenderingCacheIPCOperations$WebRenderingCacheRecordParcel = this.f260429d;
            b bVarA = webRenderingCacheIPCOperations$WebRenderingCacheRecordParcel.a();
            boolean z16 = cVar.get(bVarA, new String[0]);
            bVarA.field_cacheFilePath = webRenderingCacheIPCOperations$WebRenderingCacheRecordParcel.f82127h;
            boolean z17 = x8.f182599a;
            bVarA.field_accessTime = System.currentTimeMillis();
            if (z16) {
                cVar.update(bVarA, new String[0]);
                m2.j("MicroMsg.AppBrand.WebRenderingCacheIPCOperations", "update record[" + bVarA + "] with path[" + webRenderingCacheIPCOperations$WebRenderingCacheRecordParcel.f82127h + ']', null);
            } else {
                cVar.insert(bVarA);
                m2.j("MicroMsg.AppBrand.WebRenderingCacheIPCOperations", "insert record[" + bVarA + "] with path[" + webRenderingCacheIPCOperations$WebRenderingCacheRecordParcel.f82127h + ']', null);
            }
        }
        return f0.f319900a;
    }
}
