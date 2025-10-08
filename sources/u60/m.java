package u60;

import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.chatting.component.gf;
import ra1.a1;

/* loaded from: classes6.dex */
public final class m implements a1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f370209a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f370210b;

    public m(n nVar, String str) {
        this.f370209a = nVar;
        this.f370210b = str;
    }

    @Override // ra1.a1
    public final void a(boolean z16, AppBrandOpenMaterialCollection openMaterialCollection) {
        kotlin.jvm.internal.o.g(openMaterialCollection, "openMaterialCollection");
        m2.j("MicroMsg.OpenMsgService", "onOpenMaterialsGot success:" + z16 + " openMaterialCollection:" + openMaterialCollection, null);
        String str = this.f370210b;
        n nVar = this.f370209a;
        if (!z16 || openMaterialCollection.f81210g.size() <= 0) {
            t60.j jVar = nVar.f370212e;
            if (jVar != null) {
                ((gf) jVar).a(false);
            }
            nVar.f370213f.put(str, Boolean.FALSE);
            return;
        }
        t60.j jVar2 = nVar.f370212e;
        if (jVar2 != null) {
            ((gf) jVar2).a(true);
        }
        nVar.f370213f.put(str, Boolean.TRUE);
    }
}
