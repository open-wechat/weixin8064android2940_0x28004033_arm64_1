package pp3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.setting.ui.fixtools.FixToolsFileListUI;
import com.tencent.mm.ui.widget.dialog.r3;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f329660d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f329661e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FixToolsFileListUI f329662f;

    public j(r3 r3Var, boolean z16, FixToolsFileListUI fixToolsFileListUI) {
        this.f329660d = r3Var;
        this.f329661e = z16;
        this.f329662f = fixToolsFileListUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f329660d.dismiss();
        if (this.f329661e) {
            FixToolsFileListUI fixToolsFileListUI = this.f329662f;
            View viewFindViewById = fixToolsFileListUI.findViewById(R.id.ngx);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/fixtools/FixToolsFileListUI$startScan$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(viewFindViewById, "com/tencent/mm/plugin/setting/ui/fixtools/FixToolsFileListUI$startScan$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById2 = fixToolsFileListUI.findViewById(R.id.d2d);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/fixtools/FixToolsFileListUI$startScan$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(viewFindViewById2, "com/tencent/mm/plugin/setting/ui/fixtools/FixToolsFileListUI$startScan$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
