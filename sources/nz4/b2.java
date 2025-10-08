package nz4;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;

/* loaded from: classes6.dex */
public final class b2 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public String f315638d;

    /* renamed from: e, reason: collision with root package name */
    public AppBrandOpenMaterialCollection f315639e;

    /* renamed from: f, reason: collision with root package name */
    public ra1.v0 f315640f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        oh5.h.a(new a2(this));
    }

    public final jy4.e I3() {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            return (jy4.e) fVarD3.getState();
        }
        return null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new z1(this));
        }
    }
}
