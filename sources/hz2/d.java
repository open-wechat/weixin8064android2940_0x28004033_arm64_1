package hz2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchHeadComponent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ KidsWatchHeadComponent f265824d;

    public d(KidsWatchHeadComponent kidsWatchHeadComponent) {
        this.f265824d = kidsWatchHeadComponent;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/kidswatch/ui/login/KidsWatchHeadComponent$prepareViews$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("KidsWatchHeadComponent", "click help icon", null);
        jz2.a aVar = jz2.a.f284892a;
        Context context = this.f265824d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        aVar.b(context, "wxaaff6b96fc2cd3c6", "pages/help/help.html", x31.d.CTRL_INDEX, "1");
        ie0.a.h(this, "com/tencent/mm/plugin/kidswatch/ui/login/KidsWatchHeadComponent$prepareViews$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
