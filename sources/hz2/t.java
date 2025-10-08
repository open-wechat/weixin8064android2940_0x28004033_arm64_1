package hz2;

import android.view.View;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchLoginFirstChooseSceneUI;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ KidsWatchLoginFirstChooseSceneUI f265842d;

    public t(KidsWatchLoginFirstChooseSceneUI kidsWatchLoginFirstChooseSceneUI) {
        this.f265842d = kidsWatchLoginFirstChooseSceneUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/kidswatch/ui/login/KidsWatchLoginFirstChooseSceneUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        KidsWatchLoginFirstChooseSceneUI kidsWatchLoginFirstChooseSceneUI = this.f265842d;
        kidsWatchLoginFirstChooseSceneUI.f134656g = 0;
        kidsWatchLoginFirstChooseSceneUI.M6();
        ie0.a.h(this, "com/tencent/mm/plugin/kidswatch/ui/login/KidsWatchLoginFirstChooseSceneUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
