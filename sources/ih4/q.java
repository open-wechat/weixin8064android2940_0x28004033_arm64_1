package ih4;

import com.tencent.mm.plugin.appbrand.service.f5;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class q implements f5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f270120a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Continuation f270121b;

    public q(String str, Continuation continuation) {
        this.f270120a = str;
        this.f270121b = continuation;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.f5
    public final void a(int i16, String str) {
        m2.e("MicroMsg.WebCanvasStorageLogic", "triggerPreDownload(appId:" + this.f270120a + "), onError(errCode:" + i16 + ", errMsg:" + str + ')', null);
        Result.Companion companion = Result.INSTANCE;
        this.f270121b.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
    }
}
