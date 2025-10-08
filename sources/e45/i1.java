package e45;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public final class i1 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f218533d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f218534e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f218533d = oh5.h.a(new g1(this));
        this.f218534e = oh5.h.a(new h1(activity));
    }

    public final hl.b I3() {
        return (hl.b) ((oh5.n) this.f218533d).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new f1(this));
        }
    }
}
