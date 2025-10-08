package sa1;

import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import kotlin.jvm.internal.q;
import oh5.f0;
import ra1.a1;

/* loaded from: classes6.dex */
public final class k extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f354226d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MaterialModel f354227e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(a1 a1Var, MaterialModel materialModel) {
        super(0);
        this.f354226d = a1Var;
        this.f354227e = materialModel;
    }

    @Override // di5.a
    public Object invoke() {
        a1 a1Var = this.f354226d;
        if (a1Var != null) {
            a1Var.a(false, AppBrandOpenMaterialCollection.a(this.f354227e));
        }
        return f0.f319900a;
    }
}
