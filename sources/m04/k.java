package m04;

import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.io.IOException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class k implements ra1.a1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f301752a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f301753b;

    public k(Continuation continuation, g gVar) {
        this.f301752a = continuation;
        this.f301753b = gVar;
    }

    @Override // ra1.a1
    public final void a(boolean z16, AppBrandOpenMaterialCollection collection) {
        SnsMethodCalculate.markStartTimeMs("onOpenMaterialsGot", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$doFetch$2$1");
        kotlin.jvm.internal.o.g(collection, "collection");
        Continuation continuation = this.f301752a;
        if (z16) {
            continuation.resumeWith(Result.m311constructorimpl(collection));
            SnsMethodCalculate.markEndTimeMs("onOpenMaterialsGot", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$doFetch$2$1");
            return;
        }
        Result.Companion companion = Result.INSTANCE;
        continuation.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new IOException("fetchOpenMaterials for " + this.f301753b.a() + " failure"))));
        SnsMethodCalculate.markEndTimeMs("onOpenMaterialsGot", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$doFetch$2$1");
    }
}
