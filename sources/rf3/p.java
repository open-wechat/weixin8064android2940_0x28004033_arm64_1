package rf3;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class p extends UIComponent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        Activity context = getContext();
        if (!(context instanceof MMActivity)) {
            m2.e("MicroMsg.ProfileChooseMsgFileListUIC", "onCreate: context is not MMActivity", null);
            return;
        }
        context.overridePendingTransition(R.anim.f34723e0, 0);
        ((MMActivity) context).updateBackBtn(context.getDrawable(R.drawable.f37534b6));
        View viewFindViewById = context.findViewById(R.id.tl6);
        if (viewFindViewById == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/profile/half_screen/desc_image/ProfileChooseMsgFileListUIC", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/profile/half_screen/desc_image/ProfileChooseMsgFileListUIC", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onFinished() {
        super.onFinished();
        if (!(getContext() instanceof MMActivity)) {
            m2.e("MicroMsg.ProfileChooseMsgFileListUIC", "onCreate: context is not MMActivity", null);
            return;
        }
        try {
            getIntent().putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, 0);
        } catch (Exception e16) {
            m2.n("MicroMsg.IntentUtil", e16, "", new Object[0]);
        }
        try {
            getIntent().putExtra("MMActivity.OverrideExitAnimation", R.anim.f34724e1);
        } catch (Exception e17) {
            m2.n("MicroMsg.IntentUtil", e17, "", new Object[0]);
        }
    }
}
