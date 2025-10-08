package oc1;

import android.view.View;
import com.tencent.mm.plugin.appbrand.ui.collection.AppBrandCollectionDisplayVerticalList;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes6.dex */
public final class d implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandCollectionDisplayVerticalList f317788d;

    public d(AppBrandCollectionDisplayVerticalList appBrandCollectionDisplayVerticalList) {
        this.f317788d = appBrandCollectionDisplayVerticalList;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/collection/AppBrandCollectionDisplayVerticalList$onActivityCreated$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (vs4.c.a()) {
            int i16 = AppBrandCollectionDisplayVerticalList.f84404t;
            AppBrandCollectionDisplayVerticalList appBrandCollectionDisplayVerticalList = this.f317788d;
            if (appBrandCollectionDisplayVerticalList.getContext() != null) {
                e1.M(appBrandCollectionDisplayVerticalList.getContext(), "!TEST!\n\u8f93\u5165\u5c0f\u7a0b\u5e8fusername\u6dfb\u52a0\u5230\u300c\u6211\u7684\u5c0f\u7a0b\u5e8f\u300d", "", "", Integer.MAX_VALUE, new m(appBrandCollectionDisplayVerticalList));
            }
            z16 = true;
        } else {
            z16 = false;
        }
        ie0.a.i(z16, this, "com/tencent/mm/plugin/appbrand/ui/collection/AppBrandCollectionDisplayVerticalList$onActivityCreated$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return z16;
    }
}
