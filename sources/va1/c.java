package va1;

import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import java.util.List;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f380527d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar) {
        super(0);
        this.f380527d = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        List list;
        AppBrandOpenMaterialCollection appBrandOpenMaterialCollection = this.f380527d.f380532c;
        return Long.valueOf((appBrandOpenMaterialCollection == null || (list = appBrandOpenMaterialCollection.f81210g) == null) ? 0L : list.size());
    }
}
