package pp3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.setting.ui.fixtools.FixToolsUpLogUploadingUI;
import com.tencent.mm.ui.widget.dialog.r1;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FixToolsUpLogUploadingUI f329673d;

    public q(FixToolsUpLogUploadingUI fixToolsUpLogUploadingUI) {
        this.f329673d = fixToolsUpLogUploadingUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/setting/ui/fixtools/FixToolsUpLogUploadingUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FixToolsUpLogUploadingUI fixToolsUpLogUploadingUI = this.f329673d;
        r1 r1Var = new r1(fixToolsUpLogUploadingUI);
        r1Var.g(fixToolsUpLogUploadingUI.getResources().getString(R.string.fa_));
        r1Var.m(R.string.f46580zu);
        r1Var.l(new p(this));
        r1Var.j(fixToolsUpLogUploadingUI.getResources().getString(R.string.f46474wx));
        r1Var.i(new o(this));
        r1Var.o();
        a.h(this, "com/tencent/mm/plugin/setting/ui/fixtools/FixToolsUpLogUploadingUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
