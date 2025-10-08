package pp3;

import android.view.View;
import com.tencent.mm.plugin.setting.ui.fixtools.FixToolsUplogUI;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FixToolsUplogUI f329700d;

    public x(FixToolsUplogUI fixToolsUplogUI) {
        this.f329700d = fixToolsUplogUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/setting/ui/fixtools/FixToolsUplogUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FixToolsUplogUI.Q6(this.f329700d, false);
        a.h(this, "com/tencent/mm/plugin/setting/ui/fixtools/FixToolsUplogUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
