package hb1;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.page.web_renderingcache.WebRenderingCacheIPCOperations$WebRenderingCacheRecordParcel;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import oh5.f0;

/* loaded from: classes4.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebRenderingCacheIPCOperations$WebRenderingCacheRecordParcel f260428d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(WebRenderingCacheIPCOperations$WebRenderingCacheRecordParcel webRenderingCacheIPCOperations$WebRenderingCacheRecordParcel) {
        super(0);
        this.f260428d = webRenderingCacheIPCOperations$WebRenderingCacheRecordParcel;
    }

    @Override // di5.a
    public Object invoke() {
        c cVar = (c) h9.Ma(c.class);
        if (cVar != null) {
            b bVarA = this.f260428d.a();
            if (cVar.get(bVarA, new String[0])) {
                boolean z16 = x8.f182599a;
                bVarA.field_accessTime = System.currentTimeMillis();
                cVar.update(bVarA, new String[0]);
                m2.j("MicroMsg.AppBrand.WebRenderingCacheIPCOperations", "access " + bVarA, null);
            } else {
                m2.e("MicroMsg.AppBrand.WebRenderingCacheIPCOperations", "access failed " + bVarA, null);
            }
        }
        return f0.f319900a;
    }
}
