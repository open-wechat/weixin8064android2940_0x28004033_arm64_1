package hz2;

import android.view.View;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchHeadComponent;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ KidsWatchHeadComponent f265823d;

    public c(KidsWatchHeadComponent kidsWatchHeadComponent) {
        this.f265823d = kidsWatchHeadComponent;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/kidswatch/ui/login/KidsWatchHeadComponent$prepareViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a closeBtnCallBack = this.f265823d.getCloseBtnCallBack();
        if (closeBtnCallBack != null) {
            closeBtnCallBack.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/kidswatch/ui/login/KidsWatchHeadComponent$prepareViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
