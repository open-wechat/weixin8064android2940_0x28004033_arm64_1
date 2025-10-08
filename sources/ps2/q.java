package ps2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes9.dex */
public final class q extends ob3.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.o0(getActivity(), new p(this));
        }
    }
}
