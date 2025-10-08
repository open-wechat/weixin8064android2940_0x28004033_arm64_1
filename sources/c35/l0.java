package c35;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import sz2.l1;

/* loaded from: classes.dex */
public final class l0 extends rb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f19406d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        oh5.h.a(new k0(this));
        oh5.h.a(new j0(this));
        this.f19406d = oh5.h.a(new h0(this, activity));
    }

    @Override // rb3.a
    public qb3.f I3() {
        return (l1) ((oh5.n) this.f19406d).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), i0.f19400d);
        }
    }
}
