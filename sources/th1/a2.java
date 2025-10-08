package th1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class a2 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public LinearLayout f364412d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f364413e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f364414f;

    /* renamed from: g, reason: collision with root package name */
    public Button f364415g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new x1(this));
        }
    }
}
