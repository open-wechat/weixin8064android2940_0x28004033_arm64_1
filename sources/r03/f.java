package r03;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import java.util.concurrent.CountDownLatch;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class f implements com.tencent.mm.plugin.lite.api.h {

    /* renamed from: a */
    public final /* synthetic */ h f341295a;

    /* renamed from: b */
    public final /* synthetic */ CountDownLatch f341296b;

    public f(h hVar, CountDownLatch countDownLatch) {
        this.f341295a = hVar;
        this.f341296b = countDownLatch;
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void fail(String appId, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(appId, "appId");
        n nVar = n.f341303a;
        h hVar = this.f341295a;
        nVar.c(hVar.f341287a, false, "errCode:" + i16);
        if (hVar.f341290d <= 0) {
            this.f341296b.countDown();
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void success(WxaLiteAppInfo info, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(info, "info");
        n nVar = n.f341303a;
        h hVar = this.f341295a;
        nVar.c(hVar.f341287a, true, "");
        if (hVar.f341290d <= 0) {
            this.f341296b.countDown();
        }
    }
}
