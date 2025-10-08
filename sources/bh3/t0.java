package bh3;

import android.view.View;
import android.widget.ListView;
import com.tencent.mm.plugin.qqmail.ui.CompressPreviewUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class t0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CompressPreviewUI f16121d;

    public t0(CompressPreviewUI compressPreviewUI) {
        this.f16121d = compressPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/qqmail/ui/CompressPreviewUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ListView listView = this.f16121d.f145650o;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(listView);
        Object obj = new Object();
        Collections.reverse(arrayList2);
        ie0.a.d(obj, arrayList2.toArray(), "com/tencent/mm/plugin/qqmail/ui/CompressPreviewUI$3", "onClick", "(Landroid/view/View;)V", "com/tencent/mm/sdk/platformtools/BackwardSupportUtil$SmoothScrollFactory_EXEC_", "scrollToTop", "(Landroid/widget/ListView;)V");
        com.tencent.mm.sdk.platformtools.m.a((ListView) arrayList2.get(0));
        ie0.a.f(obj, "com/tencent/mm/plugin/qqmail/ui/CompressPreviewUI$3", "onClick", "(Landroid/view/View;)V", "com/tencent/mm/sdk/platformtools/BackwardSupportUtil$SmoothScrollFactory_EXEC_", "scrollToTop", "(Landroid/widget/ListView;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/qqmail/ui/CompressPreviewUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
