package fl3;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class f6 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f231362d;

    /* renamed from: e, reason: collision with root package name */
    public pb3.t0 f231363e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f231362d = oh5.h.a(new e6(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.l3(getActivity(), new c6(this));
        }
        ft4.f fVarD32 = D3();
        if (fVarD32 != null) {
            fVarD32.r(getActivity(), new d6(this));
        }
    }
}
