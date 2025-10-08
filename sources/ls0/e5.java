package ls0;

import com.tencent.maas.MJMaasCore;
import com.tencent.maas.model.MJTemplateMetadata;

/* loaded from: classes6.dex */
public final class e5 implements MJMaasCore.TemplateServiceProvider {

    /* renamed from: a, reason: collision with root package name */
    public static final e5 f299542a = new e5();

    @Override // com.tencent.maas.MJMaasCore.TemplateServiceProvider
    public final MJTemplateMetadata onRequestTemplateMetadata(String it) {
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "onRequestTemplateMetadata name:".concat(it), null);
        if (g5.f299630q == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MaasManager", "you have not set templateProvider!!!", null);
        }
        MJMaasCore.TemplateServiceProvider templateServiceProvider = g5.f299630q;
        if (templateServiceProvider != null) {
            return templateServiceProvider.onRequestTemplateMetadata(it);
        }
        return null;
    }
}
