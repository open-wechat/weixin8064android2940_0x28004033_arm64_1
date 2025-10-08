package cb1;

import android.view.View;
import com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenHeaderTipsListener;
import com.tencent.mm.plugin.appbrand.page.capsulebar.AppBrandeEmbedSingleCloseCapsuleBar;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandeEmbedSingleCloseCapsuleBar f21517d;

    public d0(AppBrandeEmbedSingleCloseCapsuleBar appBrandeEmbedSingleCloseCapsuleBar) {
        this.f21517d = appBrandeEmbedSingleCloseCapsuleBar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/page/capsulebar/AppBrandeEmbedSingleCloseCapsuleBar$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppBrandeEmbedSingleCloseCapsuleBar appBrandeEmbedSingleCloseCapsuleBar = this.f21517d;
        View view2 = appBrandeEmbedSingleCloseCapsuleBar.f81452o;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/page/capsulebar/AppBrandeEmbedSingleCloseCapsuleBar$initView$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/appbrand/page/capsulebar/AppBrandeEmbedSingleCloseCapsuleBar$initView$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        WeAppHalfScreenHeaderTipsListener weAppHalfScreenHeaderTipsListener = appBrandeEmbedSingleCloseCapsuleBar.f81455r;
        if (weAppHalfScreenHeaderTipsListener != null) {
            weAppHalfScreenHeaderTipsListener.a();
        }
        di5.a aVar = appBrandeEmbedSingleCloseCapsuleBar.f81456s;
        if (aVar != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/page/capsulebar/AppBrandeEmbedSingleCloseCapsuleBar$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
