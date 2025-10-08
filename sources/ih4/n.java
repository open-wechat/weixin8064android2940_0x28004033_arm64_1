package ih4;

import com.tencent.mm.plugin.appbrand.service.f5;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes5.dex */
public final class n implements f5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f270116a;

    public n(String str) {
        this.f270116a = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.f5
    public final void a(int i16, String str) {
        m2.e("MicroMsg.WebCanvasStorageLogic", "checkPreviewVersion(appId:" + this.f270116a + "), onError(errCode:" + i16 + ", errMsg:" + str + ')', null);
    }
}
