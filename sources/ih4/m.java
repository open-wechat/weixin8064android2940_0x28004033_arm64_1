package ih4;

import com.tencent.mm.plugin.appbrand.appcache.w8;
import com.tencent.mm.plugin.appbrand.service.g5;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes5.dex */
public final class m implements g5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f270115a;

    public m(String str) {
        this.f270115a = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.g5
    public final void a(w8 record, String filePath) {
        kotlin.jvm.internal.o.g(record, "record");
        kotlin.jvm.internal.o.g(filePath, "filePath");
        m2.j("MicroMsg.WebCanvasStorageLogic", "checkPreviewVersion(appId:" + this.f270115a + "), onSuccess(path:" + filePath + ')', null);
    }
}
