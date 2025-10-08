package hz2;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchLoginFirstChooseHelpUI;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchLoginFirstChooseSceneUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class v implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ KidsWatchLoginFirstChooseSceneUI f265844d;

    public v(KidsWatchLoginFirstChooseSceneUI kidsWatchLoginFirstChooseSceneUI) {
        this.f265844d = kidsWatchLoginFirstChooseSceneUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/kidswatch/ui/login/KidsWatchLoginFirstChooseSceneUI$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent(this.f265844d, (Class<?>) KidsWatchLoginFirstChooseHelpUI.class);
        KidsWatchLoginFirstChooseSceneUI kidsWatchLoginFirstChooseSceneUI = this.f265844d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(kidsWatchLoginFirstChooseSceneUI, arrayList2.toArray(), "com/tencent/mm/plugin/kidswatch/ui/login/KidsWatchLoginFirstChooseSceneUI$initView$4", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        kidsWatchLoginFirstChooseSceneUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(kidsWatchLoginFirstChooseSceneUI, "com/tencent/mm/plugin/kidswatch/ui/login/KidsWatchLoginFirstChooseSceneUI$initView$4", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/kidswatch/ui/login/KidsWatchLoginFirstChooseSceneUI$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
