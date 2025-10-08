package hz2;

import android.view.View;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchLoginFirstChooseSceneUI;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ KidsWatchLoginFirstChooseSceneUI f265845d;

    public w(KidsWatchLoginFirstChooseSceneUI kidsWatchLoginFirstChooseSceneUI) {
        this.f265845d = kidsWatchLoginFirstChooseSceneUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/kidswatch/ui/login/KidsWatchLoginFirstChooseSceneUI$initView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        KidsWatchLoginFirstChooseSceneUI kidsWatchLoginFirstChooseSceneUI = this.f265845d;
        String str = kidsWatchLoginFirstChooseSceneUI.f134657h;
        kotlin.jvm.internal.o.d(str);
        kidsWatchLoginFirstChooseSceneUI.K6(str, kidsWatchLoginFirstChooseSceneUI.f134659m, kidsWatchLoginFirstChooseSceneUI.f134656g);
        ie0.a.h(this, "com/tencent/mm/plugin/kidswatch/ui/login/KidsWatchLoginFirstChooseSceneUI$initView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
