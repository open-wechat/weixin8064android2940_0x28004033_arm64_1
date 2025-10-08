package p44;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.ui.FinderSettingsUI;
import com.tencent.mm.plugin.test.ExMainSettings;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ExMainSettings f324396d;

    public f(ExMainSettings exMainSettings) {
        this.f324396d = exMainSettings;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/test/ExMainSettings$initList$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FinderSettingsUI.h;
        Intent intent = new Intent(this.f324396d, (Class<?>) FinderSettingsUI.class);
        ExMainSettings exMainSettings = this.f324396d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(exMainSettings, arrayList2.toArray(), "com/tencent/mm/plugin/test/ExMainSettings$initList$3", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        exMainSettings.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(exMainSettings, "com/tencent/mm/plugin/test/ExMainSettings$initList$3", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/test/ExMainSettings$initList$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
