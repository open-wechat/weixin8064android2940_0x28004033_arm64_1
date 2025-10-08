package th1;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class e1 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final String f364451d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f364451d = "RoamReport28098UIC";
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.l3(getActivity(), new d1(this));
        }
    }
}
