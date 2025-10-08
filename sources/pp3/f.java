package pp3;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.setting.ui.fixtools.FixToolsFileListUI;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FixToolsFileListUI f329656d;

    public f(FixToolsFileListUI fixToolsFileListUI) {
        this.f329656d = fixToolsFileListUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/setting/ui/fixtools/FixToolsFileListUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        oq4.l.j(this.f329656d, "clean", ".ui.CleanUI", new Intent().putExtra("verbose", true), null);
        a.h(this, "com/tencent/mm/plugin/setting/ui/fixtools/FixToolsFileListUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
