package oc1;

import android.content.Intent;
import android.view.MenuItem;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ui.collection.AppBrandCollectionDisplayVerticalList;
import com.tencent.mm.plugin.appbrand.ui.collection.AppBrandCollectionSortUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public final class c implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandCollectionDisplayVerticalList f317787d;

    public c(AppBrandCollectionDisplayVerticalList appBrandCollectionDisplayVerticalList) {
        this.f317787d = appBrandCollectionDisplayVerticalList;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        AppBrandCollectionDisplayVerticalList appBrandCollectionDisplayVerticalList = this.f317787d;
        if (appBrandCollectionDisplayVerticalList.getActivity() == null) {
            return true;
        }
        int i16 = AppBrandCollectionSortUI.f84414e;
        FragmentActivity activity = appBrandCollectionDisplayVerticalList.getActivity();
        kotlin.jvm.internal.o.d(activity);
        b0 b0Var = appBrandCollectionDisplayVerticalList.f84406i;
        kotlin.jvm.internal.o.d(b0Var);
        int iIntValue = ((Number) ((oh5.n) appBrandCollectionDisplayVerticalList.f84410p).getValue()).intValue();
        String operateReportSceneId = (String) ((oh5.n) appBrandCollectionDisplayVerticalList.f84411q).getValue();
        ArrayList dataList = b0Var.f317785d;
        kotlin.jvm.internal.o.g(dataList, "dataList");
        kotlin.jvm.internal.o.g(operateReportSceneId, "operateReportSceneId");
        Intent intent = new Intent(activity, (Class<?>) AppBrandCollectionSortUI.class);
        intent.putExtra("KEY_SORT_DATA_LIST", dataList);
        intent.putExtra("KEY_OPERATE_REPORT_SCENE", iIntValue);
        intent.putExtra("KEY_OPERATE_REPORT_SCENE_ID", operateReportSceneId);
        intent.addFlags(0);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/collection/AppBrandCollectionSortUI$Companion", "startSortList", "(Landroid/content/Context;Ljava/util/ArrayList;ILjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/plugin/appbrand/ui/collection/AppBrandCollectionSortUI$Companion", "startSortList", "(Landroid/content/Context;Ljava/util/ArrayList;ILjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.overridePendingTransition(R.anim.f34568k, R.anim.f34573p);
        appBrandCollectionDisplayVerticalList.f84407m = true;
        return true;
    }
}
