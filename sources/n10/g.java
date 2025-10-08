package n10;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public final class g extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f308111d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f308112e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f308111d = oh5.h.a(new e(this));
        this.f308112e = oh5.h.a(new f(activity));
    }

    public final hl.b I3() {
        return (hl.b) ((oh5.n) this.f308111d).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new d(this));
        }
    }
}
