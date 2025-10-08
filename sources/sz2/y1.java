package sz2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class y1 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f360009d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f360009d = oh5.h.a(new x1(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new w1(this));
        }
    }
}
