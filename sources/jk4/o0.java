package jk4;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.tools.z3;

/* loaded from: classes3.dex */
public final class o0 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f280754d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f280754d = oh5.h.a(new k0(activity));
    }

    public final z3 I3() {
        return (z3) ((oh5.n) this.f280754d).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        G3(l0.f280740d);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        I3().f197543b = new m0(this);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        I3().d();
        I3().f197543b = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        I3().d();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        getRootView().post(new n0(this));
    }
}
