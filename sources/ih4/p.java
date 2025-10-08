package ih4;

import com.tencent.mm.plugin.appbrand.appcache.w8;
import com.tencent.mm.plugin.appbrand.service.g5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class p implements g5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f270118a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Continuation f270119b;

    public p(String str, Continuation continuation) {
        this.f270118a = str;
        this.f270119b = continuation;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.g5
    public final void a(w8 record, String filePath) {
        kotlin.jvm.internal.o.g(record, "record");
        kotlin.jvm.internal.o.g(filePath, "filePath");
        StringBuilder sb6 = new StringBuilder("fetchBizPrefetchPkg(appId:");
        String str = this.f270118a;
        sb6.append(str);
        sb6.append("), onSuccess(path:");
        sb6.append(filePath);
        sb6.append(')');
        m2.j("MicroMsg.WebCanvasStorageLogic", sb6.toString(), null);
        boolean zK = w6.k(filePath);
        Continuation continuation = this.f270119b;
        if (!zK) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
            return;
        }
        m2.j("MicroMsg.WebCanvasStorageLogic", "fetchBizPrefetchPkg download success. appId=" + str, null);
        Result.Companion companion2 = Result.INSTANCE;
        continuation.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
    }
}
