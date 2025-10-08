package ob3;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.y9;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public class l extends a {

    /* renamed from: d */
    public boolean f317681d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        p55.j bounceView;
        y9 controller;
        super.onCreateAfter(bundle);
        if (this.f317681d) {
            AppCompatActivity activity = getActivity();
            MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
            if (mMActivity != null && (controller = mMActivity.getController()) != null) {
                controller.K();
            }
            AppCompatActivity activity2 = getActivity();
            MMActivity mMActivity2 = activity2 instanceof MMActivity ? (MMActivity) activity2 : null;
            if (mMActivity2 == null || (bounceView = mMActivity2.getBounceView()) == null) {
                return;
            }
            bounceView.setBounceEnabled(false);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        super.onCreateBefore(bundle);
        this.f317681d = getIntent().getBooleanExtra("Contact_IsHalfScreen", false);
    }
}
