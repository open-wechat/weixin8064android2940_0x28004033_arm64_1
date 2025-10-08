package pp3;

import android.view.View;
import com.tencent.mm.plugin.setting.ui.fixtools.FixToolsUpLogUploadingUI;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FixToolsUpLogUploadingUI f329672d;

    public n(FixToolsUpLogUploadingUI fixToolsUpLogUploadingUI) {
        this.f329672d = fixToolsUpLogUploadingUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/setting/ui/fixtools/FixToolsUpLogUploadingUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FixToolsUpLogUploadingUI fixToolsUpLogUploadingUI = this.f329672d;
        if (fixToolsUpLogUploadingUI.f150699f) {
            fixToolsUpLogUploadingUI.setResult(-1);
        }
        fixToolsUpLogUploadingUI.N6(1);
        a.h(this, "com/tencent/mm/plugin/setting/ui/fixtools/FixToolsUpLogUploadingUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
