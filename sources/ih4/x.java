package ih4;

import com.tencent.mm.plugin.appbrand.service.f5;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes5.dex */
public final class x implements f5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f270128a;

    public x(String str) {
        this.f270128a = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.f5
    public final void a(int i16, String str) {
        m2.e("MicroMsg.WebCanvasStorageLogic", "triggerPreDownload(appId:" + this.f270128a + "), onError(errCode:" + i16 + ", errMsg:" + str + ')', null);
    }
}
