package th1;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import hl.r2;

/* loaded from: classes7.dex */
public class t1 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public ft4.f f364537d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        r2 r2Var = new r2(getRootView());
        r2Var.e().setOnClickListener(new p1(this));
        ft4.f fVarD3 = this.f364537d;
        if (fVarD3 == null) {
            fVarD3 = D3();
            this.f364537d = fVarD3;
        }
        if (fVarD3 != null) {
            fVarD3.l3(getActivity(), q1.f364525d);
        }
        s1 s1Var = new s1(r2Var);
        ft4.f fVarD32 = this.f364537d;
        if (fVarD32 == null) {
            fVarD32 = D3();
            this.f364537d = fVarD32;
        }
        if (fVarD32 != null) {
            fVarD32.r(getActivity(), new r1(s1Var));
        }
    }
}
