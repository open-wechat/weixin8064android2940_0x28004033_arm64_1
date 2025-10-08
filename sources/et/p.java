package et;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import pb3.t0;

/* loaded from: classes7.dex */
public final class p extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f223714d;

    /* renamed from: e, reason: collision with root package name */
    public t0 f223715e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f223714d = oh5.h.a(new o(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.l3(getActivity(), new m(this));
        }
        ft4.f fVarD32 = D3();
        if (fVarD32 != null) {
            fVarD32.r(getActivity(), new n(this));
        }
    }
}
