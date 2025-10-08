package pp3;

import android.view.View;
import com.tencent.mm.plugin.setting.ui.fixtools.FixToolsUplogUI;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class w implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FixToolsUplogUI f329699d;

    public w(FixToolsUplogUI fixToolsUplogUI) {
        this.f329699d = fixToolsUplogUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/setting/ui/fixtools/FixToolsUplogUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FixToolsUplogUI.Q6(this.f329699d, true);
        a.h(this, "com/tencent/mm/plugin/setting/ui/fixtools/FixToolsUplogUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
