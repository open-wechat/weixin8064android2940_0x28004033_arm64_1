package s60;

import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialDetailModel;
import com.tencent.mm.storage.i8;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class a extends ft4.b {

    /* renamed from: b, reason: collision with root package name */
    public final AppBrandOpenMaterialDetailModel f352124b;

    /* renamed from: c, reason: collision with root package name */
    public final AppBrandOpenMaterialCollection f352125c;

    /* renamed from: d, reason: collision with root package name */
    public final i8 f352126d;

    /* renamed from: e, reason: collision with root package name */
    public final List f352127e;

    public a(AppBrandOpenMaterialDetailModel detailModel, AppBrandOpenMaterialCollection collection, i8 i8Var, List list) {
        o.g(detailModel, "detailModel");
        o.g(collection, "collection");
        this.f352124b = detailModel;
        this.f352125c = collection;
        this.f352126d = i8Var;
        this.f352127e = list;
    }
}
