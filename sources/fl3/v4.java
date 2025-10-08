package fl3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerPatchDemoUI;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import java.io.File;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class v4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerPatchDemoUI f231501d;

    public v4(RepairerPatchDemoUI repairerPatchDemoUI) {
        this.f231501d = repairerPatchDemoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerPatchDemoUI$onCreate$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((du.i0) ((eu.o0) bv4.n0.c(eu.o0.class))).getClass();
        co.a.makeText((Context) this.f231501d, (CharSequence) ((SharePatchFileUtil.deleteDir(new File(ly2.e.j())) && SharePatchFileUtil.deleteDir(new File("/data/data/com.tencent.mm/MicroMsg/WebNetFile/"))) ? "\u5220\u9664\u6210\u529f" : "\u5220\u9664\u5931\u8d25"), 1).show();
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerPatchDemoUI$onCreate$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
