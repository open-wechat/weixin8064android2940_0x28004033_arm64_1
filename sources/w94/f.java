package w94;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class f extends ob3.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        F3(new b(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        View viewFindViewById = getActivity().findViewById(R.id.ogg);
        Bundle bundleExtra = getActivity().getIntent().getBundleExtra("key_extra_data");
        if (bundleExtra == null || !bundleExtra.getBoolean("_openbusinessview_personal_center", false)) {
            return;
        }
        viewFindViewById.post(new c(viewFindViewById));
    }
}
