package ra1;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes6.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i1 f343784d;

    /* renamed from: e */
    public final /* synthetic */ c1 f343785e;

    /* renamed from: f */
    public final /* synthetic */ Context f343786f;

    /* renamed from: g */
    public final /* synthetic */ AppBrandOpenMaterialCollection f343787g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(i1 i1Var, c1 c1Var, Context context, AppBrandOpenMaterialCollection appBrandOpenMaterialCollection) {
        super(0);
        this.f343784d = i1Var;
        this.f343785e = c1Var;
        this.f343786f = context;
        this.f343787g = appBrandOpenMaterialCollection;
    }

    @Override // di5.a
    public Object invoke() {
        return new n0(this.f343784d, this.f343785e, this.f343786f, this.f343787g);
    }
}
